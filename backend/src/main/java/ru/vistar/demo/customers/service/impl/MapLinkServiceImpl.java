package ru.vistar.demo.customers.service.impl;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ru.vistar.demo.customers.domain.Map;
import ru.vistar.demo.customers.domain.MapLink;
import ru.vistar.demo.customers.repository.MapLinkRepository;
import ru.vistar.demo.customers.repository.MapRepository;
import ru.vistar.demo.customers.service.MapLinkService;
import ru.vistar.demo.customers.service.dto.MapLinkDTO;
import ru.vistar.demo.customers.service.mapper.MapLinkMapper;

/**
 * Service Implementation for managing {@link ru.vistar.demo.customers.domain.MapLink}.
 */
@Service
@Transactional
public class MapLinkServiceImpl implements MapLinkService {
    private static final Logger LOG = LoggerFactory.getLogger(MapLinkServiceImpl.class);

    private final MapLinkRepository mapLinkRepository;

    private final MapLinkMapper mapLinkMapper;
    private final MapRepository mapRepository;

    public MapLinkServiceImpl(
            MapLinkRepository mapLinkRepository, MapLinkMapper mapLinkMapper, ru.vistar.demo.customers.repository.MapRepository mapRepository) {
        this.mapLinkRepository = mapLinkRepository;
        this.mapLinkMapper = mapLinkMapper;
        this.mapRepository = mapRepository;
    }

    @Override
    public MapLinkDTO save(MapLinkDTO mapLinkDTO) {
        LOG.debug("Request to save MapLink : {}", mapLinkDTO);
        Map map = mapRepository.findById(mapLinkDTO.getMapId())
            .orElseThrow(() -> new IllegalArgumentException("Map not found by ID: " + mapLinkDTO.getMapId()));

        MapLink mapLink = mapLinkMapper.toEntity(mapLinkDTO);
        mapLink.setMap(map);
        mapLink = mapLinkRepository.save(mapLink);
        return mapLinkMapper.toDto(mapLink);
    }

    @Override
    public MapLinkDTO update(MapLinkDTO mapLinkDTO) {
        LOG.debug("Request to update MapLink : {}", mapLinkDTO);

        return mapLinkRepository.findById(mapLinkDTO.getId())
            .map(existing -> {
                mapLinkMapper.partialUpdate(existing, mapLinkDTO);
                return mapLinkRepository.save(existing);
            })
            .map(mapLinkMapper::toDto)
            .orElseThrow(() -> new IllegalArgumentException("MapLink not found"));
    }

    @Override
    public Optional<MapLinkDTO> partialUpdate(Long mapLinkId, MapLinkDTO mapLinkDTO) {
        LOG.debug("Request to partially update MapLink : {}", mapLinkDTO);

        return mapLinkRepository
            .findById(mapLinkId)
            .map(existingMapLink -> {
                if (mapLinkDTO.getShortUrl() != null) {
                    existingMapLink.setShortUrl(mapLinkDTO.getShortUrl());
                }
                existingMapLink.setIsPublic(mapLinkDTO.getIsPublic());

                return existingMapLink;
            })
            .map(mapLinkRepository::save)
            .map(mapLinkMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MapLinkDTO> findOne(Long id) {
        LOG.debug("Request to get MapLink : {}", id);
        return mapLinkRepository.findById(id).map(mapLinkMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MapLinkDTO> findOne(String shortUrl) {
        LOG.debug("Request to get MapLink : {}", shortUrl);
        return mapLinkRepository.findByShortUrl(shortUrl).map(mapLinkMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MapLink : {}", id);
        mapLinkRepository.findById(id)
        .ifPresentOrElse(
            mapLink -> mapLinkRepository.deleteById(id),
            () -> { throw new IllegalArgumentException("MapLink not found with id: " + id); }
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<MapLinkDTO> findAllByMapId(Long mapId) {
        LOG.debug("Request to get all MapLinks for Map ID: {}", mapId);
        return mapLinkRepository.findByMapId(mapId)
            .stream()
            .map(mapLinkMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public void deleteAllByMapId(Long mapId) {
        LOG.debug("Request to delete all map links for map ID: {}", mapId);
        mapLinkRepository.deleteByMapId(mapId);
    }
}