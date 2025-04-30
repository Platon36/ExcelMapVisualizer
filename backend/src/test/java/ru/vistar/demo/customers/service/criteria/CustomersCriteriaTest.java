package ru.vistar.demo.customers.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class CustomersCriteriaTest {

    @Test
    void newCustomersCriteriaHasAllFiltersNullTest() {
        var customersCriteria = new CustomersCriteria();
        assertThat(customersCriteria).is(criteriaFiltersAre(filter -> filter == null));
    }

    @Test
    void customersCriteriaFluentMethodsCreatesFiltersTest() {
        var customersCriteria = new CustomersCriteria();

        setAllFilters(customersCriteria);

        assertThat(customersCriteria).is(criteriaFiltersAre(filter -> filter != null));
    }

    @Test
    void customersCriteriaCopyCreatesNullFilterTest() {
        var customersCriteria = new CustomersCriteria();
        var copy = customersCriteria.copy();

        assertThat(customersCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(filter -> filter == null)),
            criteria -> assertThat(criteria).isEqualTo(customersCriteria)
        );
    }

    @Test
    void customersCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var customersCriteria = new CustomersCriteria();
        setAllFilters(customersCriteria);

        var copy = customersCriteria.copy();

        assertThat(customersCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(filter -> filter != null)),
            criteria -> assertThat(criteria).isEqualTo(customersCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var customersCriteria = new CustomersCriteria();

        assertThat(customersCriteria).hasToString("CustomersCriteria{}");
    }

    private static void setAllFilters(CustomersCriteria customersCriteria) {
        customersCriteria.customerId();
        customersCriteria.firstName();
        customersCriteria.lastName();
        customersCriteria.middleName();
        customersCriteria.sex();
        customersCriteria.birthday();
        customersCriteria.createTime();
        customersCriteria.lastUpdateTime();
        customersCriteria.distinct();
    }

    private static Condition<CustomersCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getCustomerId()) &&
                condition.apply(criteria.getFirstName()) &&
                condition.apply(criteria.getLastName()) &&
                condition.apply(criteria.getMiddleName()) &&
                condition.apply(criteria.getSex()) &&
                condition.apply(criteria.getBirthday()) &&
                condition.apply(criteria.getCreateTime()) &&
                condition.apply(criteria.getLastUpdateTime()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<CustomersCriteria> copyFiltersAre(CustomersCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getCustomerId(), copy.getCustomerId()) &&
                condition.apply(criteria.getFirstName(), copy.getFirstName()) &&
                condition.apply(criteria.getLastName(), copy.getLastName()) &&
                condition.apply(criteria.getMiddleName(), copy.getMiddleName()) &&
                condition.apply(criteria.getSex(), copy.getSex()) &&
                condition.apply(criteria.getBirthday(), copy.getBirthday()) &&
                condition.apply(criteria.getCreateTime(), copy.getCreateTime()) &&
                condition.apply(criteria.getLastUpdateTime(), copy.getLastUpdateTime()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
