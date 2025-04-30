package ru.vistar.demo.customers.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CustomersTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Customers getCustomersSample1() {
        return new Customers().customerId(1L).firstName("firstName1").lastName("lastName1").middleName("middleName1");
    }

    public static Customers getCustomersSample2() {
        return new Customers().customerId(2L).firstName("firstName2").lastName("lastName2").middleName("middleName2");
    }

    public static Customers getCustomersRandomSampleGenerator() {
        return new Customers()
            .customerId(longCount.incrementAndGet())
            .firstName(UUID.randomUUID().toString())
            .lastName(UUID.randomUUID().toString())
            .middleName(UUID.randomUUID().toString());
    }
}
