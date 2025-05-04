package ru.vistar.demo.customers.service;

import java.util.List;
import java.util.Optional;

import ru.vistar.demo.customers.service.dto.MapDTO;
import ru.vistar.demo.customers.service.dto.MarkerDTO;

/**
 * Service Interface for managing {@link ru.vistar.demo.customers.domain.Map}.
 */
public interface MapService {

    /**
     * Save a map.
     *
     * @param mapDTO the entity to save.
     * @return the persisted entity.
     */
    MapDTO save(MapDTO mapDTO);

    /**
     * Update a map.
     *
     * @param mapDTO the entity to update.
     * @return the persisted entity.
     */
    MapDTO update(MapDTO mapDTO);

    /**
     * Partially update a map.
     *
     * @param mapId the id of entity to update partially.
     * @param mapDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MapDTO> partialUpdate(Long mapId, MapDTO mapDTO);

    /**
     * Get the "id" map.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MapDTO> findOne(Long id);

    /**
     * Delete the "id" map.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);

    /**
     * Get all maps.
     *
     * @return the list of map DTOs.
     */
    List<MapDTO> findAll();

    /**
     * Check existence of a map by ID.
     *
     * @param mapId the ID of the map to check.
     * @return {@code true} if the map exists, {@code false} otherwise.
     */
    boolean existsById(Long mapId);

    /**
     * Get markers by map ID.
     *
     * @param mapId the ID of the map.
     * @return the list of marker DTOs for the specified map.
     */
    List<MarkerDTO> findMarkersByMapId(Long mapId);

    /**
     * Get filtered markers by map ID and marker type.
     *
     * @param mapId the ID of the map.
     * @param type the marker type to filter by.
     * @return the list of marker DTOs matching the specified type.
     */
    List<MarkerDTO> findMarkersByMapIdAndType(Long mapId, String type);

    /**
     * Get filtered markers by map ID and price range.
     *
     * @param mapId the ID of the map.
     * @param minPrice the minimum price to filter.
     * @param maxPrice the maximum price to filter.
     * @return the list of marker DTOs within the specified price range.
     */
    List<MarkerDTO> findMarkersByMapIdAndPriceRange(Long mapId, Double minPrice, Double maxPrice);

    /**
     * Add marker to the map.
     *
     * @param mapId the ID of the map.
     * @param markerDTO the DTO of the marker.
     * @return the created marker.
     */
    MarkerDTO addMarkerToMap(Long mapId, MarkerDTO markerDTO);
}
