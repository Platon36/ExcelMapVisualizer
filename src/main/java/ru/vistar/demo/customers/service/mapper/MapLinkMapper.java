package ru.vistar.demo.customers.service.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import ru.vistar.demo.customers.domain.MapLink;
import ru.vistar.demo.customers.service.dto.MapLinkDTO;

/**
 * Mapper for the entity {@link MapLink} and its DTO {@link MapLinkDTO}.
 */
@Mapper(componentModel = "spring", uses = {MapMapper.class})
public interface MapLinkMapper extends EntityMapper<MapLinkDTO, MapLink> {

    @Override
    @Mapping(source = "map.id", target = "mapId")
    MapLinkDTO toDto(MapLink entity);

    @Override
    @Mapping(source = "mapId", target = "map", ignore = true)
    MapLink toEntity(MapLinkDTO dto);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "map", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "modifiedDate", ignore = true) 
    void partialUpdate(@MappingTarget MapLink entity, MapLinkDTO dto);
}