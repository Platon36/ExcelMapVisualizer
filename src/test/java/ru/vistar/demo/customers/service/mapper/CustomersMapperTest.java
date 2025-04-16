package ru.vistar.demo.customers.service.mapper;

import static ru.vistar.demo.customers.domain.CustomersAsserts.*;
import static ru.vistar.demo.customers.domain.CustomersTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CustomersMapperTest {

    private CustomersMapper customersMapper;

    @BeforeEach
    void setUp() {
        customersMapper = new CustomersMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCustomersSample1();
        var actual = customersMapper.toEntity(customersMapper.toDto(expected));
        assertCustomersAllPropertiesEquals(expected, actual);
    }
}
