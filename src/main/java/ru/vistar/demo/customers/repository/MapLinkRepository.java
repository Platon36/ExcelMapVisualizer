package ru.vistar.demo.customers.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vistar.demo.customers.domain.MapLink;

import java.util.Optional;

public interface MapLinkRepository extends JpaRepository<MapLink, Long> {
    Optional<MapLink> findByShortUrl(String shortUrl);
}

