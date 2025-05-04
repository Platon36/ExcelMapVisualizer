package ru.vistar.demo.customers.web.rest;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import ru.vistar.demo.customers.service.MarkerQueryService;
import ru.vistar.demo.customers.service.MarkerService;
import ru.vistar.demo.customers.service.criteria.MarkerCriteria;
import ru.vistar.demo.customers.service.dto.MarkerDTO;
import tech.jhipster.web.util.PaginationUtil;

/**
 * REST controller for managing {@link ru.vistar.demo.customers.domain.Marker}.
 */
@RestController
@RequestMapping("/api/markers")
public class MarkerResource {
    private static final Logger LOG = LoggerFactory.getLogger(MarkerResource.class);

    public MarkerResource(MarkerService markerService, ru.vistar.demo.customers.service.MarkerQueryService markerQueryService) {
        this.markerService = markerService;
        this.markerQueryService = markerQueryService;
    }

    private final MarkerService markerService;
    private final MarkerQueryService markerQueryService;

    // GET: Получить маркер по ID
    @GetMapping("/{id}")
    public ResponseEntity<MarkerDTO> getMarkerById(@PathVariable Long id) {
        return markerService.findOne(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // POST: Создать новый маркер
    @PostMapping
    public ResponseEntity<MarkerDTO> createMarker(@RequestBody MarkerDTO markerDto) {
        MarkerDTO savedMarker = markerService.save(markerDto);
        return ResponseEntity.ok(savedMarker);
    }

    // PATCH: Частично обновить маркер
    @PatchMapping("/{id}")
    public ResponseEntity<MarkerDTO> partialUpdateMarker(
        @PathVariable Long id,
        @RequestBody MarkerDTO markerDto
    ) {
        return markerService.partialUpdate(id, markerDto)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Удалить маркер
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMarker(@PathVariable Long id) {
        markerService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // GET: Фильтр по типу маркера
    @GetMapping("/type/{type}")
    public ResponseEntity<List<MarkerDTO>> getMarkersByType(@PathVariable String type) {
        List<MarkerDTO> markers = markerService.findByType(type);
        return ResponseEntity.ok(markers);
    }

    // GET: Фильтр по диапазону цен
    @GetMapping("/price-between")
    public ResponseEntity<List<MarkerDTO>> getMarkersByPriceBetween(
        @RequestParam Double min,
        @RequestParam Double max
    ) {
        List<MarkerDTO> markers = markerService.findByPriceBetween(min, max);
        return ResponseEntity.ok(markers);
    }

    // GET: Все маркеры по ID карты
    @GetMapping("/map/{mapId}")
    public ResponseEntity<List<MarkerDTO>> getMarkersByMapId(@PathVariable Long mapId) {
        List<MarkerDTO> markers = markerService.findByMapId(mapId);
        return ResponseEntity.ok(markers);
    }

    // GET: Фильтр по ID карты и типу
    @GetMapping("/map/{mapId}/type")
    public ResponseEntity<List<MarkerDTO>> getMarkersByMapIdAndType(
        @PathVariable Long mapId,
        @RequestParam String type
    ) {
        List<MarkerDTO> markers = markerService.findByMapIdAndType(mapId, type);
        return ResponseEntity.ok(markers);
    }

    // GET: Фильтр по ID карты и диапазону цен
    @GetMapping("/map/{mapId}/price-between")
    public ResponseEntity<List<MarkerDTO>> getMarkersByMapIdAndPriceBetween(
        @PathVariable Long mapId,
        @RequestParam Double min,
        @RequestParam Double max
    ) {
        List<MarkerDTO> markers = markerService.findByMapIdAndPriceBetween(mapId, min, max);
        return ResponseEntity.ok(markers);
    }

    /**
     * {@code GET  /markers} : get all the markers.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of markers in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MarkerDTO>> getAllMarkers(
        MarkerCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get Markers by criteria: {}", criteria);

        Page<MarkerDTO> page = markerQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /markers/count} : count all the markers.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMarkers(MarkerCriteria criteria) {
        LOG.debug("REST request to count Markers by criteria: {}", criteria);
        return ResponseEntity.ok().body(markerQueryService.countByCriteria(criteria));
    }
}
