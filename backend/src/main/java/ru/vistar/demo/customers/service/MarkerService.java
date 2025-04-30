package ru.vistar.demo.customers.service;


import java.util.List;
import java.util.Optional;

import ru.vistar.demo.customers.service.dto.MarkerDTO;

/**
 * Service Interface for managing {@link ru.vistar.demo.customers.domain.Marker}.
 */
public interface MarkerService {

    /**
     * Save a marker.
     *
     * @param markerDTO the entity to save.
     * @return the persisted entity.
     */
    MarkerDTO save(MarkerDTO markerDTO);

    /**
    * Update a marker.
     *
     * @param markerDTO the entity to update.
     * @return the persisted entity.
     */
    MarkerDTO update(MarkerDTO markerDTO);

    /**
     * Partially update a marker.
     *
     * @param markerId the id of entity to update partially.
     * @param markerDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MarkerDTO> partialUpdate(Long markerId, MarkerDTO markerDTO);

    /**
     * Get the "id" marker.
     *
     * @param id the id of the entity.
     * @param
     * @return the entity.
     */
    Optional<MarkerDTO> findOne(Long id);

    /**
     * Delete the "id" marker.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);

    List<MarkerDTO> findAll();
    List<MarkerDTO> findByType(String type);
    List<MarkerDTO> findByPriceBetween(Double minPrice, Double maxPrice);
    List<MarkerDTO> findByMapId(Long mapId);
    List<MarkerDTO> findByMapIdAndType(Long mapId, String type);
    List<MarkerDTO> findByMapIdAndPriceBetween(Long mapId, Double minPrice, Double maxPrice);

}
