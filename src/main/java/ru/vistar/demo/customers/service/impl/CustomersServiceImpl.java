package ru.vistar.demo.customers.service.impl;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vistar.demo.customers.domain.Customers;
import ru.vistar.demo.customers.repository.CustomersRepository;
import ru.vistar.demo.customers.service.CustomersService;
import ru.vistar.demo.customers.service.dto.CustomersDTO;
import ru.vistar.demo.customers.service.mapper.CustomersMapper;

/**
 * Service Implementation for managing {@link ru.vistar.demo.customers.domain.Customers}.
 */
@Service
@Transactional
public class CustomersServiceImpl implements CustomersService {

    private static final Logger LOG = LoggerFactory.getLogger(CustomersServiceImpl.class);

    private final CustomersRepository customersRepository;

    private final CustomersMapper customersMapper;

    public CustomersServiceImpl(CustomersRepository customersRepository, CustomersMapper customersMapper) {
        this.customersRepository = customersRepository;
        this.customersMapper = customersMapper;
    }

    @Override
    public CustomersDTO save(CustomersDTO customersDTO) {
        LOG.debug("Request to save Customers : {}", customersDTO);
        Customers customers = customersMapper.toEntity(customersDTO);
        customers = customersRepository.save(customers);
        return customersMapper.toDto(customers);
    }

    @Override
    public CustomersDTO update(CustomersDTO customersDTO) {
        LOG.debug("Request to update Customers : {}", customersDTO);
        Customers customers = customersMapper.toEntity(customersDTO);
        customers = customersRepository.save(customers);
        return customersMapper.toDto(customers);
    }

    @Override
    public Optional<CustomersDTO> partialUpdate(CustomersDTO customersDTO) {
        LOG.debug("Request to partially update Customers : {}", customersDTO);

        return customersRepository
            .findById(customersDTO.getCustomerId())
            .map(existingCustomers -> {
                customersMapper.partialUpdate(existingCustomers, customersDTO);

                return existingCustomers;
            })
            .map(customersRepository::save)
            .map(customersMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CustomersDTO> findOne(Long id) {
        LOG.debug("Request to get Customers : {}", id);
        return customersRepository.findById(id).map(customersMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Customers : {}", id);
        customersRepository.deleteById(id);
    }
}
