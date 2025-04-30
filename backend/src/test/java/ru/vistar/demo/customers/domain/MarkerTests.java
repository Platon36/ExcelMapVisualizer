package ru.vistar.demo.customers.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class MarkerTest{
    private Map createStubMap(Long id) {
        Map map = new Map();
        map.setMapId(id);
        map.setTitle("Test Map");
        map.setPublic(true);
        map.setCreatedDate(LocalDateTime.now());
        map.setModifiedDate(LocalDateTime.now());
        return map;
    }

    @Test
    void testSettersAndGetters() {
        Marker marker = new Marker();
        Map map = createStubMap(1L);

        marker.setId(1L);
        marker.setLatitude(55.75);
        marker.setLongitude(37.62);
        marker.setType("shop");
        marker.setPrice(99.99);
        marker.setAttributes("{\"color\":\"red\"}");
        marker.setIconId("icon-123");
        marker.setCreatedDate(LocalDateTime.of(2023, 1, 1, 12, 0));
        marker.setModifiedDate(LocalDateTime.of(2024, 1, 1, 12, 0));
        marker.setMap(map);

        assertEquals(1L, marker.getId());
        assertEquals(55.75, marker.getLatitude());
        assertEquals(37.62, marker.getLongitude());
        assertEquals("shop", marker.getType());
        assertEquals(99.99, marker.getPrice());
        assertEquals("{\"color\":\"red\"}", marker.getAttributes());
        assertEquals("icon-123", marker.getIconId());
        assertEquals(LocalDateTime.of(2023, 1, 1, 12, 0), marker.getCreatedDate());
        assertEquals(LocalDateTime.of(2024, 1, 1, 12, 0), marker.getModifiedDate());
        assertEquals(map, marker.getMap());
    }

    @Test
    void testFieldsMethods() {
        Marker marker = new Marker();
        Map map = createStubMap(1L);
        LocalDateTime now = LocalDateTime.now();

        marker.id(2L)
              .latitude(12.34)
              .longitude(56.78)
              .type("shop")
              .price(12.5)
              .attributes("{\"size\":\"medium\"}")
              .iconId("icon_1")
              .createdDate(now)
              .modifiedDate(now)
              .map(map);

        assertEquals(2L, marker.getId());
        assertEquals(12.34, marker.getLatitude());
        assertEquals(56.78, marker.getLongitude());
        assertEquals("shop", marker.getType());
        assertEquals(12.5, marker.getPrice());
        assertEquals("{\"size\":\"medium\"}", marker.getAttributes());
        assertEquals("icon_1", marker.getIconId());
        assertEquals(now, marker.getCreatedDate());
        assertEquals(now, marker.getModifiedDate());
        assertEquals(map, marker.getMap());
    }

    @Test
    void testEqualsAndHashCode() {
        Marker m1 = new Marker().id(1L);
        Marker m2 = new Marker().id(1L);
        Marker m3 = new Marker().id(2L);

        assertNotEquals(m1, null);
        assertNotEquals(m1, new Object());

        assertEquals(m1, m2);
        assertNotEquals(m1, m3);

        assertEquals(m1.hashCode(), m2.hashCode());
        assertEquals(m1.hashCode(), m3.hashCode());
    }

    @Test
    void testEqualsWithDifferentFields() {
        Marker m1 = new Marker()
            .id(1L)
            .latitude(10.0)
            .longitude(20.0)
            .type("type1")
            .price(100.0);
        
        Marker m2 = new Marker()
            .id(1L)
            .latitude(30.0)
            .longitude(40.0)
            .type("type2")
            .price(200.0);
        
        // Должны быть равны, так как сравнивается только ID
        assertEquals(m1, m2);
        assertEquals(m1.hashCode(), m2.hashCode());
    }

    @Test
    void testMapAssociation() {
        Map map1 = createStubMap(1L);
        Map map2 = createStubMap(2L);
        
        Marker marker = new Marker()
            .map(map1);
        
        assertEquals(map1, marker.getMap());
        assertNotEquals(map2, marker.getMap());
        
        marker.setMap(map2);
        assertEquals(map2, marker.getMap());
        assertNotEquals(map1, marker.getMap());
    }

    @Test
    void testToString() {
        Marker marker = new Marker();
        Map map = createStubMap(1L);

        LocalDateTime createdDate = LocalDateTime.of(2025, 1, 31, 12, 05);
        LocalDateTime modifiedDate = LocalDateTime.of(2025, 1, 31, 12, 15);


        marker.id(1L)
              .latitude(10.0)
              .longitude(20.0)
              .type("park")
              .price(100.0)
              .iconId("icon_2")
              .createdDate(createdDate)
              .modifiedDate(modifiedDate)
              .map(map);

        String expectedResult = "Marker{"
                + "id=1"
                + ", latitude=10.0"
                + ", longitude=20.0"
                + ", type='park\'"
                + ", price=100.0"
                + ", attributes='null'"
                + ", iconId='icon_2\'"
                + ", createdDate=" + createdDate
                + ", modifiedDate=" + modifiedDate
                + ", map=" + map
                + '}';

        assertEquals(expectedResult, marker.toString());
    }
}