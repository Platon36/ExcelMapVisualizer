package ru.vistar.demo.customers.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import ru.vistar.demo.customers.domain.Map;
import ru.vistar.demo.customers.domain.Marker;
import ru.vistar.demo.customers.repository.MapRepository;
import ru.vistar.demo.customers.repository.MarkerRepository;
import ru.vistar.demo.customers.service.dto.MarkerRequestDTO;
import ru.vistar.demo.customers.service.dto.MarkerResponseDTO;
import ru.vistar.demo.customers.service.mapper.MarkerMapper;

@RestController
@RequestMapping("/api/markers")
public class MarkerController {
    private final MarkerRepository markerRepository;
    private final MapRepository mapRepository;

    public MarkerController(MarkerRepository markerRepository, MapRepository mapRepository) {
        this.markerRepository = markerRepository;
        this.mapRepository = mapRepository;
    }

    @PostMapping
    public ResponseEntity<MarkerResponseDTO> createMarker(@Valid @RequestBody MarkerRequestDTO requestDTO) {
        Optional<Map> mapOptional = mapRepository.findById(requestDTO.getMapId());
        if (mapOptional.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Marker marker = MarkerMapper.toEntity(requestDTO, mapOptional.orElseThrow());
        marker = markerRepository.save(marker);
        return ResponseEntity.ok(MarkerMapper.toDTO(marker));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MarkerResponseDTO> getMarkerById(@PathVariable Long id) {
        return markerRepository.findById(id)
                .map(marker -> ResponseEntity.ok(MarkerMapper.toDTO(marker)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<MarkerResponseDTO>> getAllMarkers() {
        List<MarkerResponseDTO> markers = markerRepository.findAll()
                .stream()
                .map(MarkerMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(markers);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<MarkerResponseDTO>> getMarkersByType(@PathVariable String type) {
        List<MarkerResponseDTO> markers = markerRepository.findByType(type)
                .stream()
                .map(MarkerMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(markers);
    }

    @GetMapping("/price")
    public ResponseEntity<List<MarkerResponseDTO>> getMarkersByPriceRange(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {
        List<MarkerResponseDTO> markers = markerRepository.findByPriceBetween(minPrice, maxPrice)
                .stream()
                .map(MarkerMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(markers);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MarkerResponseDTO> updateMarker(
            @PathVariable Long id,
            @Valid @RequestBody MarkerRequestDTO requestDTO) {
        Optional<Marker> existingMarker = markerRepository.findById(id);

        Optional<Map> mapOptional = mapRepository.findById(requestDTO.getMapId());
        if (mapOptional.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Marker marker = existingMarker.orElseThrow();
        marker.setMap(mapOptional.orElseThrow());
        marker.setLatitude(requestDTO.getLatitude());
        marker.setLongitude(requestDTO.getLongitude());
        marker.setType(requestDTO.getType());
        marker.setPrice(requestDTO.getPrice());
        marker.setAttributes(requestDTO.getAttributes());
        marker.setIconId(requestDTO.getIconId());

        marker = markerRepository.save(marker);
        return ResponseEntity.ok(MarkerMapper.toDTO(marker));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MarkerResponseDTO> partialUpdateMarker(
            @PathVariable Long id,
            @Valid @RequestBody MarkerRequestDTO updateDTO) {
        
        Optional<Marker> markerOptional = markerRepository.findById(id);
        Marker marker = markerOptional.orElseThrow();
        
        // Обновляем только те поля, которые пришли в запросе
        if (updateDTO.getLatitude() != null) {
            marker.setLatitude(updateDTO.getLatitude());
        }
        if (updateDTO.getLongitude() != null) {
            marker.setLongitude(updateDTO.getLongitude());
        }
        if (updateDTO.getType() != null) {
            marker.setType(updateDTO.getType());
        }
        if (updateDTO.getPrice() != null) {
            marker.setPrice(updateDTO.getPrice());
        }
        if (updateDTO.getAttributes() != null) {
            marker.setAttributes(updateDTO.getAttributes());
        }
        if (updateDTO.getIconId() != null) {
            marker.setIconId(updateDTO.getIconId());
        }
        
        marker = markerRepository.save(marker);
        
        return ResponseEntity.ok(MarkerMapper.toDTO(marker));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMarker(@PathVariable Long id) {
        if (!markerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        markerRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}