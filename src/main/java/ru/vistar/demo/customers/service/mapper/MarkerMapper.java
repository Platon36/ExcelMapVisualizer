package ru.vistar.demo.customers.service.mapper;

import java.time.LocalDateTime;

import ru.vistar.demo.customers.domain.Map;
import ru.vistar.demo.customers.domain.Marker;
import ru.vistar.demo.customers.service.dto.MarkerRequestDTO;
import ru.vistar.demo.customers.service.dto.MarkerResponseDTO;

public class MarkerMapper {

    public static Marker toEntity(MarkerRequestDTO dto, Map map) {
        Marker marker = new Marker();
        marker.setMap(map);
        marker.setLatitude(dto.getLatitude());
        marker.setLongitude(dto.getLongitude());
        marker.setType(dto.getType());
        marker.setPrice(dto.getPrice());
        marker.setAttributes(dto.getAttributes());
        marker.setIconId(dto.getIconId());
        marker.setCreatedDate(LocalDateTime.now());
        marker.setModifiedDate(LocalDateTime.now());
        return marker;
    }

    public static MarkerResponseDTO toDTO(Marker marker) {
        return new MarkerResponseDTO(
            marker.getId(),
            marker.getMap() != null ? marker.getMap().getMapId() : null,
            marker.getLatitude(),
            marker.getLongitude(),
            marker.getType(),
            marker.getPrice(),
            marker.getAttributes(),
            marker.getIconId(),
            marker.getCreatedDate(),
            marker.getModifiedDate()
        );
    }
}