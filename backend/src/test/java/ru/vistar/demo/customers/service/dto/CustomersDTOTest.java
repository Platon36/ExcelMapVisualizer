package ru.vistar.demo.customers.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import ru.vistar.demo.customers.web.rest.TestUtil;

class CustomersDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(CustomersDTO.class);
        CustomersDTO customersDTO1 = new CustomersDTO();
        customersDTO1.setCustomerId(1L);
        CustomersDTO customersDTO2 = new CustomersDTO();
        assertThat(customersDTO1).isNotEqualTo(customersDTO2);
        customersDTO2.setCustomerId(customersDTO1.getCustomerId());
        assertThat(customersDTO1).isEqualTo(customersDTO2);
        customersDTO2.setCustomerId(2L);
        assertThat(customersDTO1).isNotEqualTo(customersDTO2);
        customersDTO1.setCustomerId(null);
        assertThat(customersDTO1).isNotEqualTo(customersDTO2);
    }
}
