package ru.vistar.demo.customers.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import ru.vistar.demo.customers.domain.Marker;
import ru.vistar.demo.customers.repository.MarkerRepository;
import ru.vistar.demo.customers.service.MarkerService;
import ru.vistar.demo.customers.service.dto.MarkerDTO;
import ru.vistar.demo.customers.service.mapper.MarkerMapper;

import java.util.List;
import java.util.Optional;

/**
 * Service Implementation for managing {@link Marker}.
 */
@Service
@org.springframework.transaction.annotation.Transactional
public class MarkerServiceImpl implements MarkerService {
    private final MarkerRepository markerRepository;
    private final MarkerMapper markerMapper;

    private static final Logger log = LoggerFactory.getLogger(MapLinkServiceImpl.class);

    public MarkerServiceImpl(MarkerRepository markerRepository, MarkerMapper markerMapper) {
        this.markerRepository = markerRepository;
        this.markerMapper = markerMapper;
    }

    @Override
    public MarkerDTO save(MarkerDTO markerDto) {
        log.debug("Request to save Marker: {}", markerDto);
        Marker marker = markerMapper.toEntity(markerDto);
        marker = markerRepository.save(marker);
        return markerMapper.toDto(marker);
    }

    @Override
    public MarkerDTO update(MarkerDTO markerDto) {
        log.debug("Request to update Marker: {}", markerDto);
        Marker marker = markerMapper.toEntity(markerDto);
        marker = markerRepository.save(marker);
        return markerMapper.toDto(marker);
    }

    @Override
    public Optional<MarkerDTO> partialUpdate(Long id, MarkerDTO markerDto) {
        log.debug("Request to partially update Marker with ID {}: {}", id, markerDto);
        return markerRepository.findById(id)
            .map(existingMarker -> {
                markerMapper.partialUpdate(existingMarker, markerDto);
                return existingMarker;
            })
            .map(markerRepository::save)
            .map(markerMapper::toDto);
    }

    @Override
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public Optional<MarkerDTO> findOne(Long id) {
        log.debug("Request to get Marker by ID: {}", id);
        return markerRepository.findById(id)
            .map(markerMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Marker with ID: {}", id);
        markerRepository.deleteById(id);
    }

    @Override
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<MarkerDTO> findAll() {
        log.debug("Request to get all Markers");
        return markerMapper.toDto(markerRepository.findAll());
    }

    @Override
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<MarkerDTO> findByType(String type) {
        log.debug("Request to get Markers by type: {}", type);
        return markerMapper.toDto(markerRepository.findByType(type));
    }

    @Override
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<MarkerDTO> findByPriceBetween(Double minPrice, Double maxPrice) {
        log.debug("Request to get Markers between {} and {}", minPrice, maxPrice);
        return markerMapper.toDto(markerRepository.findByPriceBetween(minPrice, maxPrice));
    }

    @Override
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<MarkerDTO> findByMapId(Long mapId) {
        log.debug("Request to get Markers by map ID: {}", mapId);
        return markerMapper.toDto(markerRepository.findByMap_MapId(mapId));
    }

    @Override
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<MarkerDTO> findByMapIdAndType(Long mapId, String type) {
        log.debug("Request to get Markers by map ID {} and type {}", mapId, type);
        return markerMapper.toDto(markerRepository.findByMap_MapIdAndType(mapId, type));
    }

    @Override
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<MarkerDTO> findByMapIdAndPriceBetween(Long mapId, Double minPrice, Double maxPrice) {
        log.debug("Request to get Markers by map ID {} and price between {} and {}", mapId, minPrice, maxPrice);
        return markerMapper.toDto(markerRepository.findByMap_MapIdAndPriceBetween(mapId, minPrice, maxPrice));
    }
}
