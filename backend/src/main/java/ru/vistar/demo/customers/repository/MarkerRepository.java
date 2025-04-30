package ru.vistar.demo.customers.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import ru.vistar.demo.customers.domain.Marker;

@Repository
public interface MarkerRepository extends JpaRepository<Marker, Long>, JpaSpecificationExecutor<Marker> {
    List<Marker> findByMap_MapId(Long mapId);
    List<Marker> findByType(String type);
    List<Marker> findByPriceBetween(Double minPrice, Double maxPrice);
    List<Marker> findByMap_MapIdAndType(Long mapId, String type);
    List<Marker> findByMap_MapIdAndPriceBetween(Long mapId, Double minPrice, Double maxPrice);
}