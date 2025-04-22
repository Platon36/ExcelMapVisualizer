package ru.vistar.demo.customers.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.vistar.demo.customers.domain.Map;
import ru.vistar.demo.customers.domain.User;
import ru.vistar.demo.customers.dto.MapRequestDTO;
import ru.vistar.demo.customers.dto.MapResponseDTO;
import ru.vistar.demo.customers.service.mapper.MapMapper;
import ru.vistar.demo.customers.repository.MapRepository;
import ru.vistar.demo.customers.repository.UserRepository;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/maps")
public class MapController {

    private final MapRepository mapRepository;
    private final UserRepository userRepository;

    public MapController(MapRepository mapRepository, UserRepository userRepository) {
        this.mapRepository = mapRepository;
        this.userRepository = userRepository;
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
}
