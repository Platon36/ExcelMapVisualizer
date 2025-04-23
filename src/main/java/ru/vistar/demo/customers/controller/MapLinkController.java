package ru.vistar.demo.customers.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.vistar.demo.customers.domain.MapLink;
import ru.vistar.demo.customers.service.dto.MapLinkDTO;
import ru.vistar.demo.customers.service.mapper.MapLinkMapper;
import ru.vistar.demo.customers.repository.MapLinkRepository;
import ru.vistar.demo.customers.repository.MapRepository;

import jakarta.validation.Valid;

import java.time.Instant;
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

    // Создание новой MapLink
    @PostMapping
    public ResponseEntity<MapLinkDTO> createMapLink(@Valid @RequestBody MapLinkDTO mapLinkDTO) {
        Optional<ru.vistar.demo.customers.domain.Map> mapOptional = mapRepository.findById(mapLinkDTO.getMapId());
        if (mapOptional.isEmpty()) {
            return ResponseEntity.badRequest().build(); // Карта не найдена
        }

        MapLink mapLink = MapLinkMapper.toEntity(mapLinkDTO);
        mapLink.setMap(mapOptional.orElseThrow());
        mapLink = mapLinkRepository.save(mapLink);

        return ResponseEntity.ok(MapLinkMapper.toDTO(mapLink));
    }

    // Получение MapLink по shortUrl
    @GetMapping("/{shortUrl}")
    public ResponseEntity<MapLinkDTO> getMapLinkByShortUrl(@PathVariable String shortUrl) {
        return mapLinkRepository.findByShortUrl(shortUrl)
            .map(mapLink -> ResponseEntity.ok(MapLinkMapper.toDTO(mapLink)))
            .orElse(ResponseEntity.notFound().build());
    }

    // Обновление существующей MapLink
    @PutMapping("/{id}")
    public ResponseEntity<MapLinkDTO> updateMapLink(@PathVariable Long id, @Valid @RequestBody MapLinkDTO mapLinkDTO) {
        Optional<MapLink> existingMapLinkOpt = mapLinkRepository.findById(id);
        if (existingMapLinkOpt.isEmpty()) {
            return ResponseEntity.notFound().build(); // MapLink не найден
        }

        MapLink existingMapLink = existingMapLinkOpt.get();
        // Обновляем поля
        existingMapLink.setShortUrl(mapLinkDTO.getShortUrl());
        existingMapLink.setPublic(mapLinkDTO.isPublic());
        existingMapLink.setModifiedDate(Instant.now()); // Обновляем modifiedDate вручную

        // Сохраняем обновленный объект
        mapLinkRepository.save(existingMapLink);

        return ResponseEntity.ok(MapLinkMapper.toDTO(existingMapLink));
    }

    // Удаление MapLink
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapLink(@PathVariable Long id) {
        if (!mapLinkRepository.existsById(id)) {
            return ResponseEntity.notFound().build(); // MapLink не найден
        }

        mapLinkRepository.deleteById(id); // Удаляем объект
        return ResponseEntity.noContent().build(); // Возвращаем успешный ответ без тела
    }
}
