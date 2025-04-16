package ru.vistar.demo.customers.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static ru.vistar.demo.customers.domain.CustomersTestSamples.*;

import org.junit.jupiter.api.Test;
import ru.vistar.demo.customers.web.rest.TestUtil;

class CustomersTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Customers.class);
        Customers customers1 = getCustomersSample1();
        Customers customers2 = new Customers();
        assertThat(customers1).isNotEqualTo(customers2);

        customers2.setCustomerId(customers1.getCustomerId());
        assertThat(customers1).isEqualTo(customers2);

        customers2 = getCustomersSample2();
        assertThat(customers1).isNotEqualTo(customers2);
    }
}
