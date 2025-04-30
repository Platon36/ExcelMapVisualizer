package ru.vistar.demo.customers.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ru.vistar.demo.customers.domain.MapLink;

public interface MapLinkRepository extends JpaRepository<MapLink, Long> {
    Optional<MapLink> findByShortUrl(String shortUrl);
    List<MapLink> findByMapId(Long mapId);
    void deleteByMapId(Long mapId);
}

