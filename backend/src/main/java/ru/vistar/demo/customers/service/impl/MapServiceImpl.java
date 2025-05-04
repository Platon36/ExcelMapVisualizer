package ru.vistar.demo.customers.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ru.vistar.demo.customers.domain.Map;
import ru.vistar.demo.customers.domain.Marker;
import ru.vistar.demo.customers.domain.User;
import ru.vistar.demo.customers.repository.MapRepository;
import ru.vistar.demo.customers.repository.MarkerRepository;
import ru.vistar.demo.customers.repository.UserRepository;
import ru.vistar.demo.customers.service.MapService;
import ru.vistar.demo.customers.service.dto.MapDTO;
import ru.vistar.demo.customers.service.dto.MarkerDTO;
import ru.vistar.demo.customers.service.mapper.MapMapper;
import ru.vistar.demo.customers.service.mapper.MarkerMapper;

/**
 * Service Implementation for managing {@link ru.vistar.demo.customers.domain.Map}.
 */
@Service
@Transactional
public class MapServiceImpl implements MapService {

    private final Logger log = LoggerFactory.getLogger(MapServiceImpl.class);

    private final MapRepository mapRepository;
    private final UserRepository userRepository;
    private final MarkerRepository markerRepository;
    private final MapMapper mapMapper;
    private final MarkerMapper markerMapper;

    public MapServiceImpl(MapRepository mapRepository, UserRepository userRepository, MapMapper mapMapper, ru.vistar.demo.customers.service.mapper.MarkerMapper markerMapper, ru.vistar.demo.customers.repository.MarkerRepository markerRepository) {
        this.mapRepository = mapRepository;
        this.userRepository = userRepository;
        this.mapMapper = mapMapper;
        this.markerMapper = markerMapper;
        this.markerRepository = markerRepository;
    }

    @Override
    public MapDTO save(MapDTO mapDTO) {
        log.debug("Request to save Map : {}", mapDTO);
        User user = userRepository.findById(mapDTO.getUserId())
            .orElseThrow(() -> new IllegalArgumentException("User not found for ID: " + mapDTO.getUserId()));

        Map map = mapMapper.toEntity(mapDTO);
        map.setUser(user);
        map = mapRepository.save(map);
        return mapMapper.toDto(map);
    }

    @Override
    public MapDTO update(MapDTO mapDTO) {
        log.debug("Request to update Map : {}", mapDTO);

        User user = userRepository.findById(mapDTO.getUserId())
            .orElseThrow(() -> new IllegalArgumentException("User not found for ID: " + mapDTO.getUserId()));
        
        Map map = mapMapper.toEntity(mapDTO);
        map.setUser(user);
        map = mapRepository.save(map);
        return mapMapper.toDto(map);
    }

    @Override
    public Optional<MapDTO> partialUpdate(Long mapId, MapDTO mapDTO) {
        log.debug("Request to partially update Map : {}", mapDTO);

        return mapRepository
            .findById(mapId)
            .map(existingMap -> {
                if (mapDTO.getTitle() != null) {
                    existingMap.setTitle(mapDTO.getTitle());
                }
                if (mapDTO.getIsPublic() != null) {
                    existingMap.setPublic(mapDTO.getIsPublic());
                }
                if (mapDTO.getModifiedDate() != null) {
                    existingMap.setModifiedDate(mapDTO.getModifiedDate());
                }

                return existingMap;
            })
            .map(mapRepository::save)
            .map(mapMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MapDTO> findOne(Long id) {
        log.debug("Request to get Map : {}", id);
        return mapRepository.findById(id).map(mapMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Map : {}", id);
        mapRepository.findById(id)
        .ifPresentOrElse(
            mapLink -> mapRepository.deleteById(id),
            () -> { throw new IllegalArgumentException("Map not found with id: " + id); }
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<MapDTO> findAll() {
        log.debug("Request to get all Maps");
        return mapRepository.findAll().stream()
            .map(mapMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(Long mapId) {
        return mapRepository.existsById(mapId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<MarkerDTO> findMarkersByMapId(Long mapId) {
        log.debug("Request to get markers for Map: {}", mapId);
        return markerRepository.findByMap_MapId(mapId).stream()
            .map(markerMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MarkerDTO> findMarkersByMapIdAndType(Long mapId, String type) {
        log.debug("Request to get markers by type {} for Map: {}", type, mapId);
        return markerRepository.findByMap_MapIdAndType(mapId, type).stream()
            .map(markerMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MarkerDTO> findMarkersByMapIdAndPriceRange(Long mapId, Double minPrice, Double maxPrice) {
        log.debug("Request to get markers by price range {}-{} for Map: {}", minPrice, maxPrice, mapId);
        return markerRepository.findByMap_MapIdAndPriceBetween(mapId, minPrice, maxPrice).stream()
            .map(markerMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public MarkerDTO addMarkerToMap(Long mapId, MarkerDTO markerDTO) {
        log.debug("Request to add Marker to Map {} : {}", mapId, markerDTO);
        
        Map map = mapRepository.findById(mapId)
            .orElseThrow(() -> new IllegalArgumentException("Map not found for ID: " + mapId));

        Marker marker = markerMapper.toEntity(markerDTO);

        marker.setMap(map);
        marker = markerRepository.save(marker);
        return markerMapper.toDto(marker);
    }

}
