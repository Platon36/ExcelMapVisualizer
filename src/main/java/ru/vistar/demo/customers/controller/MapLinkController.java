package ru.vistar.demo.customers.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.vistar.demo.customers.domain.MapLink;
import ru.vistar.demo.customers.service.dto.MapLinkDTO;
import ru.vistar.demo.customers.service.mapper.MapLinkMapper;
import ru.vistar.demo.customers.repository.MapLinkRepository;
import ru.vistar.demo.customers.repository.MapRepository;

import jakarta.validation.Valid;
import java.util.Optional;

@RestController
@RequestMapping("/api/map-links")
public class MapLinkController {

    private final MapLinkRepository mapLinkRepository;
    private final MapRepository mapRepository; // Для работы с картами

    public MapLinkController(MapLinkRepository mapLinkRepository, MapRepository mapRepository) {
        this.mapLinkRepository = mapLinkRepository;
        this.mapRepository = mapRepository;
    }

    @PostMapping
    public ResponseEntity<MapLinkDTO> createMapLink(@Valid @RequestBody MapLinkDTO mapLinkDTO) {
        // Проверка, существует ли карта с указанным ID
        Optional<ru.vistar.demo.customers.domain.Map> mapOptional = mapRepository.findById(mapLinkDTO.getMapId());
        if (mapOptional.isEmpty()) {
            return ResponseEntity.badRequest().build(); // Карта не найдена
        }

        // Создание новой ссылки
        MapLink mapLink = MapLinkMapper.toEntity(mapLinkDTO);
        mapLink.setMap(mapOptional.orElseThrow());
        mapLink = mapLinkRepository.save(mapLink);

        return ResponseEntity.ok(MapLinkMapper.toDTO(mapLink));
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<MapLinkDTO> getMapLinkByShortUrl(@PathVariable String shortUrl) {
        return mapLinkRepository.findByShortUrl(shortUrl)
            .map(mapLink -> ResponseEntity.ok(MapLinkMapper.toDTO(mapLink)))
            .orElse(ResponseEntity.notFound().build());
    }
}

