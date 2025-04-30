package ru.vistar.demo.customers.service;

import java.util.Optional;
import ru.vistar.demo.customers.service.dto.CustomersDTO;

/**
 * Service Interface for managing {@link ru.vistar.demo.customers.domain.Customers}.
 */
public interface CustomersService {
    /**
     * Save a customers.
     *
     * @param customersDTO the entity to save.
     * @return the persisted entity.
     */
    CustomersDTO save(CustomersDTO customersDTO);

    /**
     * Updates a customers.
     *
     * @param customersDTO the entity to update.
     * @return the persisted entity.
     */
    CustomersDTO update(CustomersDTO customersDTO);

    /**
     * Partially updates a customers.
     *
     * @param customersDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<CustomersDTO> partialUpdate(CustomersDTO customersDTO);

    /**
     * Get the "id" customers.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<CustomersDTO> findOne(Long id);

    /**
     * Delete the "id" customers.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
