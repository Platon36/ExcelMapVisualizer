package ru.vistar.demo.customers.service.mapper;

import java.time.LocalDateTime;

import ru.vistar.demo.customers.domain.Map;
import ru.vistar.demo.customers.domain.User;
import ru.vistar.demo.customers.service.dto.MapRequestDTO;
import ru.vistar.demo.customers.service.dto.MapResponseDTO;

public class MapMapper {

    // Преобразуем MapRequestDTO в Map (Entity)
    public static Map toEntity(MapRequestDTO dto, User user) {
        Map map = new Map();
        map.setTitle(dto.getTitle());
        map.setPublic(dto.getIsPublic());
        map.setUser(user);
        map.setCreatedDate(LocalDateTime.now());  // Присваиваем текущую дату и время
        map.setModifiedDate(LocalDateTime.now()); // Можно установить модификацию сразу, или оставить на потом
        return map;
    }

    // Преобразуем Map (Entity) в MapResponseDTO
    public static MapResponseDTO toDTO(Map map) {
        return new MapResponseDTO(
            map.getMapId(),
            map.getTitle(),
            map.isPublic(),
            map.getCreatedDate(),
            map.getModifiedDate(),
            map.getUser() != null ? map.getUser().getId() : null // Если user не null, передаем его id
        );
    }
}
