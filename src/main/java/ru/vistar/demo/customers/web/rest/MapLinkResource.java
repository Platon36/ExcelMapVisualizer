package ru.vistar.demo.customers.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Objects;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import ru.vistar.demo.customers.service.MapLinkService;
import ru.vistar.demo.customers.service.dto.MapLinkDTO;
import ru.vistar.demo.customers.web.rest.errors.BadRequestAlertException;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link ru.vistar.demo.customers.domain.MapLink}.
 */
@RestController
@RequestMapping("/api/map-links")
public class MapLinkResource {
     private static final Logger LOG = LoggerFactory.getLogger(MapLinkResource.class);

    private static final String ENTITY_NAME = "mapLink";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final MapLinkService mapLinkService;

    public MapLinkResource(MapLinkService mapLinkService) {
         this.mapLinkService = mapLinkService;
    }

    /**
     * {@code POST  /map-links} : Create a new mapLink.
     *
     * @param mapLinkDTO the mapLinkDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mapLinkDTO, or with status {@code 400 (Bad Request)} if the mapLink has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MapLinkDTO> createMapLink(@Valid @RequestBody MapLinkDTO mapLinkDTO) throws URISyntaxException {
        LOG.debug("REST request to save MapLink : {}", mapLinkDTO);
        if (mapLinkDTO.getId() != null) {
            throw new BadRequestAlertException("A new mapLink cannot already have an ID", ENTITY_NAME, "idexists");
        }
        mapLinkDTO = mapLinkService.save(mapLinkDTO);
        return ResponseEntity.created(new URI("/api/map-links/" + mapLinkDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, mapLinkDTO.getId().toString()))
            .body(mapLinkDTO);
    }

    /**
     * {@code GET  /map-links/id/:id} : get the "id" map-links.
     *
     * @param id the id of the mapLinkDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mapLinkDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/id/{id}")
    public ResponseEntity<MapLinkDTO> getMapLinkById(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MapLink : {}", id);
        Optional<MapLinkDTO> mapLinkDTO = mapLinkService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mapLinkDTO);
    }

    /**
     * {@code GET  /map-links/url/:shortUrl} : get the "shortUrl" map-links.
     *
     * @param shortUrl the shorUrl of the mapLinkDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mapLinkDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/url/{shortUrl}")
    public ResponseEntity<MapLinkDTO> getMapLinkByShortUrl(@PathVariable String shortUrl) {
        LOG.debug("REST request to get MapLink : {}", shortUrl);
        Optional<MapLinkDTO> mapLinkDTO = mapLinkService.findOne(shortUrl);
        return ResponseUtil.wrapOrNotFound(mapLinkDTO);
    }

    /**
     * {@code PUT  /map-links/id/:mapLinkId} : Updates an existing map-link.
     *
     * @param mapLinkId the id of the mapLinkDTO to save.
     * @param mapLinkDTO the mapLinkDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapLinkDTO,
     * or with status {@code 400 (Bad Request)} if the mapLinkDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mapLinkDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/id/{mapLinkId}")
    public ResponseEntity<MapLinkDTO> updateMapLink(
        @PathVariable("mapLinkId") Long mapLinkId,
        @RequestBody MapLinkDTO mapLinkDTO)
    throws URISyntaxException  {

        LOG.debug("REST request to update MapLink : {}, {}", mapLinkId, mapLinkDTO);
        if (mapLinkDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(mapLinkId, mapLinkDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        mapLinkDTO = mapLinkService.update(mapLinkDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapLinkDTO.getId().toString()))
            .body(mapLinkDTO);
    }

    /**
     * {@code PATCH  /map-links/id/:mapLinkId} : Partial updates given fields of an existing mapLInk, field will ignore if it is null
     *
     * @param mapLinkId the id of the mapLinkDTO to save.
     * @param mapLinkDTO the mapLinkDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mapLinkDTO,
     * or with status {@code 400 (Bad Request)} if the mapLinkDTO is not valid,
     * or with status {@code 404 (Not Found)} if the mapLinkDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mapLinkDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/id/{mapLinkId}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MapLinkDTO> partialUpdateMapLink(
        @PathVariable("mapLinkId") Long mapLinkId,
        @NotNull @RequestBody MapLinkDTO mapLinkDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MapLink partially : {}, {}", mapLinkId, mapLinkDTO);
        if (mapLinkDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(mapLinkId, mapLinkDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        Optional<MapLinkDTO> result = mapLinkService.partialUpdate(mapLinkId, mapLinkDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mapLinkDTO.getId().toString())
        );
    }


    /**
     * {@code DELETE  /map-links/:id} : delete the "id" maplinks.
     *
     * @param id the id of the mapLinkDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapLink(@PathVariable Long id) {
        LOG.debug("REST request to delete mapLink : {}", id);
        mapLinkService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
