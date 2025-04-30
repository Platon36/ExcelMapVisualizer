package ru.vistar.demo.customers.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import ru.vistar.demo.customers.domain.Map;

@SuppressWarnings("unused")
@Repository
public interface MapRepository extends JpaRepository<Map, Long>, JpaSpecificationExecutor<Map> {
}
