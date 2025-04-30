package ru.vistar.demo.customers.service.mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;

import ru.vistar.demo.customers.domain.Map;
import ru.vistar.demo.customers.domain.Marker;
import ru.vistar.demo.customers.service.dto.MarkerDTO;

@Mapper(componentModel = "spring")
public interface MarkerMapper extends EntityMapper<MarkerDTO, Marker> {

    @Override
    @Mapping(source = "map.mapId", target = "mapId")
    MarkerDTO toDto(Marker marker);

    @Override
    List<MarkerDTO> toDto(List<Marker> entities);

    @Override
    @Mapping(target = "map", source = "mapId", qualifiedByName = "mapIdToMap")
    Marker toEntity(MarkerDTO markerDto);

    @Named("mapIdToMap")
    default Map mapIdToMap(Long mapId) {
        if (mapId == null) return null;
        Map map = new Map();
        map.setMapId(mapId);
        return map;
    }


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Override
    @Mapping(target = "map", source = "mapId", qualifiedByName = "mapIdToMap")
    void partialUpdate(@MappingTarget Marker entity, MarkerDTO dto);
}
