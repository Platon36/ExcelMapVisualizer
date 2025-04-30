//package ru.vistar.demo.customers.service.mapper;
//
//import java.time.LocalDateTime;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.junit.jupiter.api.Assertions.assertNull;
//import org.junit.jupiter.api.Test;
//
//import ru.vistar.demo.customers.domain.Map;
//import ru.vistar.demo.customers.domain.Marker;
//import ru.vistar.demo.customers.service.dto.MarkerRequestDTO;
//import ru.vistar.demo.customers.service.dto.MarkerResponseDTO;
//
//class MarkerMapperTest {
//
//    @Test
//    void toEntity_ShouldMapRequestDtoToEntity() {
//        MarkerRequestDTO dto = new MarkerRequestDTO();
//        dto.setMapId(1L);
//        dto.setLatitude(55.751244);
//        dto.setLongitude(37.618423);
//        dto.setType("restaurant");
//        dto.setPrice(1000.0);
//        dto.setAttributes("{\"capacity\":50}");
//        dto.setIconId("icon1");
//
//        Map map = new Map();
//        map.setMapId(1L);
//
//        Marker marker = MarkerMapper.toEntity(dto, map);
//        Marker marker1 = MarkerMapper.
//
//        assertNotNull(marker);
//        assertEquals(dto.getLatitude(), marker.getLatitude());
//        assertEquals(dto.getLongitude(), marker.getLongitude());
//        assertEquals(dto.getType(), marker.getType());
//        assertEquals(dto.getPrice(), marker.getPrice());
//        assertEquals(dto.getAttributes(), marker.getAttributes());
//        assertEquals(dto.getIconId(), marker.getIconId());
//        assertEquals(map, marker.getMap());
//        assertNotNull(marker.getCreatedDate());
//        assertNotNull(marker.getModifiedDate());
//    }
//
//    @Test
//    void toDTO_ShouldMapEntityToResponseDto() {
//        Marker marker = new Marker();
//        marker.setId(1L);
//        marker.setLatitude(55.751244);
//        marker.setLongitude(37.618423);
//        marker.setType("restaurant");
//        marker.setPrice(1000.0);
//        marker.setAttributes("{\"capacity\":50}");
//        marker.setIconId("icon1");
//        marker.setCreatedDate(LocalDateTime.now());
//        marker.setModifiedDate(LocalDateTime.now());
//
//        Map map = new Map();
//        map.setMapId(2L);
//        marker.setMap(map);
//
//        MarkerResponseDTO dto = MarkerMapper.toDTO(marker);
//
//        assertNotNull(dto);
//        assertEquals(marker.getId(), dto.getId());
//        assertEquals(map.getMapId(), dto.getMapId());
//        assertEquals(marker.getLatitude(), dto.getLatitude());
//        assertEquals(marker.getLongitude(), dto.getLongitude());
//        assertEquals(marker.getType(), dto.getType());
//        assertEquals(marker.getPrice(), dto.getPrice());
//        assertEquals(marker.getAttributes(), dto.getAttributes());
//        assertEquals(marker.getIconId(), dto.getIconId());
//        assertEquals(marker.getCreatedDate(), dto.getCreatedDate());
//        assertEquals(marker.getModifiedDate(), dto.getModifiedDate());
//    }
//
//    @Test
//    void toDTO_WithNullMap() {
//        Marker marker = new Marker();
//        marker.setId(1L);
//        marker.setLatitude(55.751244);
//        marker.setLongitude(37.618423);
//        marker.setCreatedDate(LocalDateTime.now());
//        marker.setModifiedDate(LocalDateTime.now());
//
//        MarkerResponseDTO dto = MarkerMapper.toDTO(marker);
//
//        assertNull(dto.getMapId());
//    }
//}
