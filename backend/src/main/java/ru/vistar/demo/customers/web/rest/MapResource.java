package ru.vistar.demo.customers.web.rest;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import ru.vistar.demo.customers.service.FileUploadService;
import ru.vistar.demo.customers.service.MapLinkService;
import ru.vistar.demo.customers.service.MapService;
import ru.vistar.demo.customers.service.dto.MapDTO;
import ru.vistar.demo.customers.service.dto.MapLinkDTO;
import ru.vistar.demo.customers.service.dto.MarkerDTO;
import ru.vistar.demo.customers.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

@RestController
@RequestMapping("/api/maps")
public class MapResource {

    private final Logger log = LoggerFactory.getLogger(MapResource.class);

    private static final String ENTITY_NAME = "map"; // Имя сущности
    
    @Value("${jhipster.clientApp.name}")
    private String applicationName;


    private final MapService mapService;
    private final MapLinkService mapLinkService;
    private final FileUploadService fileUploadService;

    public MapResource(
        MapService mapService, 
        MapLinkService mapLinkService,
        FileUploadService fileUploadService
    ) {
        this.mapService = mapService;
        this.mapLinkService = mapLinkService;
        this.fileUploadService = fileUploadService;
    }

    
    /**
     * {@code POST  /maps} : Create a new map.
     *
     * @param mapDTO the mapDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mapDTO, or with status {@code 400 (Bad Request)} if the map has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MapDTO> createMap(@Valid @RequestBody MapDTO mapDTO) throws URISyntaxException {
        log.debug("REST request to save Map : {}", mapDTO);

        if (mapDTO.getMapId() != null) {
            throw new BadRequestAlertException("A new map cannot already have an ID", ENTITY_NAME, "idexists");
        }
        mapDTO = mapService.save(mapDTO);
        return ResponseEntity.created(new URI("/api/maps/" + mapDTO.getMapId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, mapDTO.getMapId().toString()))
            .body(mapDTO);
    }


    @PostMapping("/{mapId}/markers")
    public ResponseEntity<MarkerDTO> createMarker(
        @PathVariable Long mapId,
        @Valid @RequestBody MarkerDTO markerDTO
    ) throws URISyntaxException {
        log.debug("REST request to add Marker to Map {} : {}", mapId, markerDTO);
        MarkerDTO created = mapService.addMarkerToMap(mapId, markerDTO);
        return ResponseEntity
            .created(new URI("/api/maps/" + mapId + "/markers/" + created.getId()))
            .body(created);
    }


    /**
     * {@code GET  /maps} : Get all maps.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of map DTOs in body.
     */
    @GetMapping
    public ResponseEntity<List<MapDTO>> getAllMaps() {
        log.debug("REST request to get all Maps");
        return ResponseEntity.ok(mapService.findAll());
    }

    /**
     * {@code GET  /maps/{mapId}/slinks} : Get all short links for specific map.
     *
     * @param mapId the ID of the map to retrieve short links for.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of map link DTOs in body.
     */
    @GetMapping("/{mapId}/links")
    public ResponseEntity<List<MapLinkDTO>> getAllShortLinksForMap(@PathVariable Long mapId) {
        log.debug("REST request to get all short links for Map ID: {}", mapId);
        return ResponseEntity.ok(mapLinkService.findAllByMapId(mapId));
    }

    /**
     * {@code GET  /maps/:id} : get the "id" map.
     *
     * @param id the id of the mapDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mapDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MapDTO> getMapById(@PathVariable Long id) {
        log.debug("REST request to get Map : {}", id);
        Optional<MapDTO> mapDTO = mapService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mapDTO);
    }

    /**
     * {@code DELETE  /maps/:id} : delete the "id" map.
     *
     * @param id the id of the mapDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMap(@PathVariable Long id) {
        log.debug("REST request to delete Map : {}", id);

        mapService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    /**
     * {@code DELETE  /maps/{mapId}/links} : Delete all map links for a map.
     *
     * @param mapId the ID of the map to delete links for.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{mapId}/links")
    public ResponseEntity<Void> deleteAllMapLinksByMapId(@PathVariable Long mapId) {
        log.debug("REST request to delete all map links for Map : {}", mapId);
        
        if (!mapService.existsById(mapId)) {
            throw new BadRequestAlertException("Map not found", ENTITY_NAME, "mapnotfound");
        }
        mapLinkService.deleteAllByMapId(mapId);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(
                applicationName, 
                true, 
                ENTITY_NAME + "-links", 
                "for-map-" + mapId.toString()
            ))
            .build();
    }

    /**
     * {@code PATCH  /maps/{id}} : Partially update a map by ID.
     *
     * @param id the ID of the map to update.
     * @param mapDTO the mapDTO containing partial updates.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and updated mapDTO in body,
     *         or status {@code 400 (Bad Request)} if ID is invalid/missing,
     *         or status {@code 404 (Not Found)} if map not found.
     * @throws URISyntaxException if the Location URI syntax is incorrect (unused here, inherited from parent).
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MapDTO> partialUpdateMap(
        @PathVariable Long id,
        @NotNull @RequestBody MapDTO mapDTO
    ) throws URISyntaxException {
        log.debug("REST request to partially update Map with id {} : {}", id, mapDTO);
        
        if (mapDTO.getMapId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mapDTO.getMapId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        Optional<MapDTO> result = mapService.partialUpdate(id, mapDTO);
        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, id.toString())
        );
    }

    /**
     * {@code GET  /maps/{mapId}/markers} : Get all markers for specific map.
     *
     * @param mapId the ID of the map to retrieve markers for.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of marker DTOs in body.
     */
    @GetMapping("/{mapId}/markers")
    public ResponseEntity<List<MarkerDTO>> getMarkersByMapId(@PathVariable Long mapId) {
        log.debug("REST request to get all markers for Map : {}", mapId);
        return ResponseEntity.ok(mapService.findMarkersByMapId(mapId));
    }

    /**
     * {@code GET  /maps/{mapId}/markers/type/{type}} : Get markers by type for specific map.
     *
     * @param mapId the ID of the map to retrieve markers from.
     * @param type the marker type to filter by.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the filtered list of marker DTOs in body.
     */
    @GetMapping("/{mapId}/markers/type/{type}")
    public ResponseEntity<List<MarkerDTO>> getMarkersByType(
        @PathVariable Long mapId,
        @PathVariable String type
    ) {
        log.debug("REST request to get markers by type {} for Map: {}", type, mapId);
        return ResponseEntity.ok(mapService.findMarkersByMapIdAndType(mapId, type));
    }

    /**
     * {@code GET  /maps/{mapId}/markers/price-range} : Get markers by price range for specific map.
     *
     * @param mapId the ID of the map to retrieve markers from.
     * @param minPrice the minimum price value (inclusive) for filtering.
     * @param maxPrice the maximum price value (inclusive) for filtering.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the filtered list of marker DTOs in body.
     */
    @GetMapping("/{mapId}/markers/price-range")
    public ResponseEntity<List<MarkerDTO>> getMarkersByPriceRange(
        @PathVariable Long mapId,
        @RequestParam Double minPrice,
        @RequestParam Double maxPrice
    ) {
        log.debug("REST request to get markers by price range {}-{} for Map: {}", minPrice, maxPrice, mapId);
        return ResponseEntity.ok(mapService.findMarkersByMapIdAndPriceRange(mapId, minPrice, maxPrice));
    }

    /**
     * {@code POST  /maps/{mapId}/upload} : Upload markers to existing map.
     *
     * @param mapId   ID of the target map.
     * @param file    Uploaded file with markers.
     * @return {@link ResponseEntity} with status {@code 200 (OK)} and updated map DTO.
     */
    @PostMapping("/{mapId}/upload")
    public ResponseEntity<MapDTO> uploadMarkersToMap(
        @PathVariable Long mapId,
        @RequestParam("file") MultipartFile file
    ) {
        log.debug("REST request to upload markers to Map ID: {}", mapId);
        
        if (file.isEmpty()) {
            throw new BadRequestAlertException("File cannot be empty", ENTITY_NAME, "fileEmpty");
        }

        try {
            MapDTO updatedMap = fileUploadService.addMarkersToMap(mapId, file);
            return ResponseEntity.ok()
                .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapId.toString()))
                .body(updatedMap);
        } catch (IllegalArgumentException e) {
            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "mapNotFound");
        } catch (IOException e) {
            log.error("File processing error: {}", e.getMessage());
            return ResponseEntity.internalServerError()
                .headers(HeaderUtil.createFailureAlert(applicationName, true, ENTITY_NAME, "ioError", e.getMessage()))
                .build();
        }
    }
    
    /**
     * {@code POST  /maps/upload} :  Create a new map with markers from uploaded file.
     *
     * @param file the MultipartFile to upload.
     * @param mapDto the map data associated with the file.
     * @param token the Authorization header.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the processed MapDTO,
     * or with status {@code 400 (Bad Request)} if the file is empty or invalid,
     * or with status {@code 500 (Internal Server Error)} if there was an error processing the file.
     */
    @PostMapping("/upload")
    public ResponseEntity<MapDTO> createMapWithMarkers(
        @RequestParam("file") MultipartFile file,
        @ModelAttribute MapDTO mapDto
    ) {
        log.debug("REST request to create new map with markers from file: {}", file.getOriginalFilename());

        if (file.isEmpty()) {
            throw new BadRequestAlertException("Uploaded file is empty", ENTITY_NAME, "fileEmpty");
        }

        if (mapDto.getMapId() != null) {
            throw new BadRequestAlertException("A new map cannot already have an ID", ENTITY_NAME, "idexists");
        }

        try {
            MapDTO createdMap = fileUploadService.addMarkersToNewMap(file, mapDto);
            
            return ResponseEntity
                .created(new URI("/api/maps/" + createdMap.getMapId()))
                .headers(HeaderUtil.createEntityCreationAlert(
                    applicationName, 
                    true, 
                    ENTITY_NAME, 
                    createdMap.getMapId().toString()))
                .body(createdMap);
        } catch (IllegalArgumentException e) {
            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "invalidData");
        } catch (URISyntaxException e) {
            log.error("Error creating location URI: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (IOException e) {
            log.error("File processing failed: {}", e.getMessage());
            return ResponseEntity.internalServerError()
                .headers(HeaderUtil.createFailureAlert(applicationName, true, ENTITY_NAME, "ioError", e.getMessage()))
                .build();
        }
    }
}
