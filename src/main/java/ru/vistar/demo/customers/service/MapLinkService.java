package ru.vistar.demo.customers.service;

import java.util.List;
import java.util.Optional;

import ru.vistar.demo.customers.service.dto.MapLinkDTO;

/**
 * Service Interface for managing {@link ru.vistar.demo.customers.domain.MapLink}.
 */
public interface MapLinkService {
    /**
     * Save a map-link.
     *
     * @param mapLinkDTO the entity to save.
     * @return the persisted entity.
     */
    MapLinkDTO save(MapLinkDTO mapLinkDTO);


    /**
     * Update a map-link.
     *
     * @param mapLinkDTO the entity to update.
     * @return the persisted entity.
     */
    MapLinkDTO update(MapLinkDTO mapLinkDTO);

    /**
     * Partially update a map-link.
     *
     * @param mapLinkId the id of entity to update partially.
     * @param mapLinkDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MapLinkDTO> partialUpdate(Long mapLinkId, MapLinkDTO mapLinkDTO);

    /**
     * Get the "id" map-link.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MapLinkDTO> findOne(Long id);

    /**
     * Get the "shortUrl" map-link.
     *
     * @param shortUrl the shortUrl of the entity.
     * @return the entity.
     */
    Optional<MapLinkDTO> findOne(String shortUrl);

    /**
     * Delete the "id" map-link.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);

    /**
     * Get all map links by map ID.
     *
     * @param mapId the ID of the map to retrieve links for.
     * @return the list of map link DTOs associated with the specified map.
     */
    List<MapLinkDTO> findAllByMapId(Long mapId);

    /**
     * Delete all map links by map ID.
     *
     * @param mapId the ID of the map to delete links for.
     */
    void deleteAllByMapId(Long mapId);
}