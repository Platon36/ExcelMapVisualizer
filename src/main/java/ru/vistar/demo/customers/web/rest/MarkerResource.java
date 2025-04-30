package ru.vistar.demo.customers.web.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ru.vistar.demo.customers.service.MarkerService;
import ru.vistar.demo.customers.service.dto.MarkerDTO;

import java.util.List;

/**
 * REST controller for managing {@link ru.vistar.demo.customers.domain.Marker}.
 */
@RestController
@RequestMapping("/api/markers")
public class MarkerResource {

    public MarkerResource(MarkerService markerService) {
        this.markerService = markerService;
    }

    private final MarkerService markerService;

    // GET: Получить все маркеры
    @GetMapping
    public ResponseEntity<List<MarkerDTO>> getAllMarkers() {
        List<MarkerDTO> markers = markerService.findAll();
        return ResponseEntity.ok(markers);
    }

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

}
