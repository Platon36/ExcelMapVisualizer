package ru.vistar.demo.customers.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import ru.vistar.demo.customers.domain.Map;
import ru.vistar.demo.customers.domain.User;
import ru.vistar.demo.customers.service.dto.MapRequestDTO;
import ru.vistar.demo.customers.service.dto.MapResponseDTO;
import ru.vistar.demo.customers.repository.MapRepository;
import ru.vistar.demo.customers.repository.MarkerRepository;
import ru.vistar.demo.customers.repository.UserRepository;
import ru.vistar.demo.customers.service.dto.MarkerResponseDTO;
import ru.vistar.demo.customers.service.mapper.MapMapper;
import ru.vistar.demo.customers.service.mapper.MarkerMapper;

@RestController
@RequestMapping("/api/maps")
public class MapController {

    private final MapRepository mapRepository;
    private final UserRepository userRepository;
    private final MarkerRepository markerRepository;

    public MapController(MapRepository mapRepository, UserRepository userRepository, ru.vistar.demo.customers.repository.MarkerRepository markerRepository) {
        this.mapRepository = mapRepository;
        this.userRepository = userRepository;
        this.markerRepository = markerRepository;
    }

    @PostMapping
    public ResponseEntity<MapResponseDTO> createMap(@Valid @RequestBody MapRequestDTO requestDTO) {
        Optional<User> userOptional = userRepository.findById(requestDTO.getUserId());
        if (userOptional.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Map map = MapMapper.toEntity(requestDTO, userOptional.orElseThrow());
        map = mapRepository.save(map);
        return ResponseEntity.ok(MapMapper.toDTO(map));
    }

    @GetMapping
    public ResponseEntity<List<MapResponseDTO>> getAllMaps() {
        List<MapResponseDTO> maps = mapRepository.findAll()
                .stream()
                .map(MapMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(maps);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MapResponseDTO> getMapById(@PathVariable Long id) {
        return mapRepository.findById(id)
                .map(map -> ResponseEntity.ok(MapMapper.toDTO(map)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMap(@PathVariable Long id) {
        if (!mapRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        mapRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{mapId}/markers")
    public ResponseEntity<List<MarkerResponseDTO>> getMarkersByMapId(@PathVariable Long mapId) {
        List<MarkerResponseDTO> markers = markerRepository.findByMap_MapId(mapId)
                .stream()
                .map(MarkerMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(markers);
    }

    @GetMapping("/{mapId}/type/{type}")
    public ResponseEntity<List<MarkerResponseDTO>> getMarkersByTypeAndMap(
            @PathVariable Long mapId,
            @PathVariable String type) {
        
        List<MarkerResponseDTO> markers = markerRepository.findByMap_MapIdAndType(mapId, type)
                .stream()
                .map(MarkerMapper::toDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(markers);
    }

    @GetMapping("/{mapId}/price")
    public ResponseEntity<List<MarkerResponseDTO>> getMarkersByPriceRangeAndMap(
            @PathVariable Long mapId,
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {
        
        List<MarkerResponseDTO> markers = markerRepository.findByMap_MapIdAndPriceBetween(mapId, minPrice, maxPrice)
                .stream()
                .map(MarkerMapper::toDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(markers);
    }


}
