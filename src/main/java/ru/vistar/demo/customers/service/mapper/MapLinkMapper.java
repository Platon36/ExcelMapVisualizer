package ru.vistar.demo.customers.service.mapper;
import ru.vistar.demo.customers.domain.MapLink;
import ru.vistar.demo.customers.repository.MapRepository;
import ru.vistar.demo.customers.service.dto.MapLinkDTO;

public class MapLinkMapper {

    public static MapLinkDTO toDTO(MapLink mapLink) {
        if (mapLink == null) {
            return null;
        }

        MapLinkDTO dto = new MapLinkDTO();
        dto.setId(mapLink.getId());
        dto.setMapId(mapLink.getMap().getId()); // Используем id карты
        dto.setShortUrl(mapLink.getShortUrl());
        dto.setCreatedAt(mapLink.getCreatedAt());
        dto.setPublic(mapLink.isPublic());
        dto.setModifiedDate(mapLink.getModifiedDate());

        return dto;
    }

    public static MapLink toEntity(MapLinkDTO dto) {
        if (dto == null) {
            return null;
        }

        MapLink mapLink = new MapLink();
        // Предполагаем, что карта с данным mapId уже существует
        // Лучше использовать специальную логику нахождения
        //mapLink.setMap(MapRepository.findById(dto.getMapId()).orElse(null));

        mapLink.setShortUrl(dto.getShortUrl());
        mapLink.setCreatedAt(dto.getCreatedAt());
        mapLink.setPublic(dto.isPublic());
        mapLink.setModifiedDate(dto.getModifiedDate());

        return mapLink;
    }
}

