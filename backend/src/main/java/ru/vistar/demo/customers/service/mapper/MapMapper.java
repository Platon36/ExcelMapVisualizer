package ru.vistar.demo.customers.service.mapper;

import org.mapstruct.*;
import ru.vistar.demo.customers.domain.Map;
import ru.vistar.demo.customers.service.dto.MapDTO;

/**
 * Mapper for the entity {@link Map} and its DTO {@link MapDTO}.
 */
@Mapper(componentModel = "spring", uses = MarkerMapper.class)
public interface MapMapper extends EntityMapper<MapDTO, Map> {
    @Override
    @Mapping(source = "public", target = "isPublic")
    @Mapping(source = "user.id", target = "userId")
    MapDTO toDto(Map entity);

    @Override
    @Mapping(target = "public", source = "isPublic")
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "markers", ignore = true)
    Map toEntity(MapDTO dto);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "public", source = "isPublic")
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "markers", ignore = true)
    void partialUpdate(@MappingTarget Map entity, MapDTO dto);
}
