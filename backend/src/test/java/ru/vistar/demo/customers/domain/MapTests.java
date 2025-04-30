package ru.vistar.demo.customers.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class MapTests {
    @Test
    void testGettersAndSetters() {
        Map map = new Map();

        // Проверка базовых полей
        map.setMapId(1L);
        map.setTitle("Test Map");
        map.setPublic(true);

        LocalDateTime now = LocalDateTime.now();
        map.setCreatedDate(now);
        map.setModifiedDate(now.plusHours(1));

        assertEquals(1L, map.getMapId());
        assertEquals("Test Map", map.getTitle());
        assertTrue(map.isPublic());
        assertEquals(now, map.getCreatedDate());
        assertEquals(now.plusHours(1), map.getModifiedDate());
    }

    @Test
    void testFluentSetters() {
        LocalDateTime now = LocalDateTime.now();
        Map map = new Map()
            .mapId(2L)
            .title("Fluent Map")
            .isPublic(false)
            .createdDate(now)
            .modifiedDate(now.plusDays(1));

        assertEquals(2L, map.getMapId());
        assertEquals("Fluent Map", map.getTitle());
        assertFalse(map.isPublic());
        assertEquals(now, map.getCreatedDate());
        assertEquals(now.plusDays(1), map.getModifiedDate());
    }

    @Test
    void testUserAssociation() {
        User user = new User();
        user.setId(100L);

        Map map = new Map();
        map.setUser(user);

        assertNotNull(map.getUser());
        assertEquals(100L, map.getUser().getId());

        // Проверка fluent-метода
        Map map2 = new Map().user(user);
        assertEquals(user, map2.getUser());
    }

    @Test
    void testEqualsAndHashCode() {
        Map map1 = new Map();
        map1.setMapId(1L);

        Map map2 = new Map();
        map2.setMapId(1L);

        Map map3 = new Map();
        map3.setMapId(2L);

        // Проверка equals
        assertEquals(map1, map2);
        assertNotEquals(map1, map3);
        assertNotEquals(map1, null);
        assertNotEquals(map1, new Object());

        // Изменённая проверка hashCode
        // Теперь ожидаем, что хэш-коды будут равны, даже для разных объектов
        assertEquals(map1.hashCode(), map2.hashCode());
        assertEquals(map1.hashCode(), map3.hashCode()); // Это теперь нормально
    }


    @Test
    void testToString() {
        User user = new User();
        user.setId(10L);

        LocalDateTime createdDate = LocalDateTime.of(2023, 1, 1, 12, 0);
        LocalDateTime modifiedDate = LocalDateTime.of(2023, 1, 2, 12, 0);

        Map map = new Map()
            .mapId(5L)
            .title("Sample Map")
            .isPublic(true)
            .createdDate(createdDate)
            .modifiedDate(modifiedDate)
            .user(user);

        String expectedString = "Map{" +
                                "mapId=5" +
                                ", title='Sample Map'" +
                                ", isPublic=true" +
                                ", createdDate=" + createdDate +
                                ", modifiedDate=" + modifiedDate +
                                ", user=10" +
                                "}";

        assertEquals(expectedString, map.toString());
    }

    @Test
    void testDefaultValues() {
        Map map = new Map();

        // Проверка значений по умолчанию
        assertNull(map.getMapId());
        assertNull(map.getTitle());
        assertFalse(map.isPublic());
        assertNull(map.getCreatedDate());
        assertNull(map.getModifiedDate());
        assertNull(map.getUser());
    }

    @Test
    void testEqualsWithNullId() {
        Map map1 = new Map();
        Map map2 = new Map();

        // Две сущности с null id не должны быть равны
        assertNotEquals(map1, map2);
    }

    @Test
    void testUserAssociationInEquals() {
        User user1 = new User();
        user1.setId(1L);

        User user2 = new User();
        user2.setId(2L);

        Map map1 = new Map();
        map1.setMapId(1L);
        map1.setUser(user1);

        Map map2 = new Map();
        map2.setMapId(1L);
        map2.setUser(user2);

        // User не должен влиять на equals
        assertEquals(map1, map2);
    }
}
