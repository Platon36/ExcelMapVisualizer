package ru.vistar.demo.customers.service.mapper;

import org.mapstruct.*;
import ru.vistar.demo.customers.domain.Customers;
import ru.vistar.demo.customers.service.dto.CustomersDTO;

/**
 * Mapper for the entity {@link Customers} and its DTO {@link CustomersDTO}.
 */
@Mapper(componentModel = "spring")
public interface CustomersMapper extends EntityMapper<CustomersDTO, Customers> {}
