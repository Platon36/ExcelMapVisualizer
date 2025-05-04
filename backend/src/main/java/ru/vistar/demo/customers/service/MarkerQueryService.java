package ru.vistar.demo.customers.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.criteria.Expression;
import ru.vistar.demo.customers.domain.Marker;
import ru.vistar.demo.customers.domain.Marker_;
import ru.vistar.demo.customers.repository.MarkerRepository;
import ru.vistar.demo.customers.service.criteria.MarkerCriteria;
import ru.vistar.demo.customers.service.dto.MarkerDTO;
import ru.vistar.demo.customers.service.mapper.MarkerMapper;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Marker} entities in the database.
 * The main input is a {@link MarkerCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 */
@Service
@Transactional(readOnly = true)
public class MarkerQueryService extends QueryService<Marker> {

    private final Logger log = LoggerFactory.getLogger(MarkerQueryService.class);
    private final MarkerRepository markerRepository;
    private final MarkerMapper markerMapper;

    public MarkerQueryService(MarkerRepository markerRepository, MarkerMapper markerMapper) {
        this.markerRepository = markerRepository;
        this.markerMapper = markerMapper;
    }

    @Transactional(readOnly = true)
    public Page<MarkerDTO> findByCriteria(MarkerCriteria criteria, Pageable page) {
        log.debug("Find markers by criteria: {}, page: {}", criteria, page);
        Specification<Marker> specification = createSpecification(criteria);
        return markerRepository.findAll(specification, page).map(markerMapper::toDto);
    }

    @Transactional(readOnly = true)
    public long countByCriteria(MarkerCriteria criteria) {
        log.debug("Count markers by criteria: {}", criteria);
        Specification<Marker> specification = createSpecification(criteria);
        return markerRepository.count(specification);
    }

    protected Specification<Marker> createSpecification(MarkerCriteria criteria) {
        Specification<Marker> specification = Specification.where(null);
        if (criteria != null) {
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Marker_.id));
            }
            if (criteria.getMapId() != null) {
                specification = specification.and(buildSpecification(criteria.getMapId(), root -> root.get(Marker_.map).get("id")));
            }
            if (criteria.getLatitude() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getLatitude(), Marker_.latitude));
            }
            if (criteria.getLongitude() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getLongitude(), Marker_.longitude));
            }
            if (criteria.getType() != null) {
                specification = specification.and(buildStringSpecification(criteria.getType(), Marker_.type));
            }
            if (criteria.getPrice() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPrice(), Marker_.price));
            }
            if (criteria.getAttributes() != null) {
                if (criteria.getAttributes().getEquals() != null) {
                    // Поиск точного совпадения атрибута
                    specification = specification.and(attributeEquals(criteria.getAttributes().getEquals()));
                }
                if (criteria.getAttributes().getContains() != null) {
                    // Поиск подстроки в атрибутах
                    specification = specification.and(attributeContains(criteria.getAttributes().getContains()));
                }
            }
            if (criteria.getIconId() != null) {
                specification = specification.and(buildStringSpecification(criteria.getIconId(), Marker_.iconId));
            }
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), Marker_.createdDate));
            }
            if (criteria.getModifiedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getModifiedDate(), Marker_.modifiedDate));
            }
        }
        return specification;
    }
    private Specification<Marker> attributeEquals(String value) {
        return (root, query, cb) -> {
                return cb.isTrue(
                cb.function(
                    "@>", 
                    Boolean.class, 
                    cb.function(
                        "STRING_TO_ARRAY", 
                        String[].class, 
                        root.get(Marker_.attributes),
                        cb.literal(",") // comma is the delimiter
                    ),
                    cb.function(
                        "ARRAY", 
                        String[].class, 
                        cb.literal(value)
                    )
                )
            );
        };
    }

    private Specification<Marker> attributeContains(String value) {
        return (root, query, cb) -> {
            Expression<String> attributes = root.get(Marker_.attributes);
            return cb.like(attributes, "%" + value + "%");
        };
    }
}