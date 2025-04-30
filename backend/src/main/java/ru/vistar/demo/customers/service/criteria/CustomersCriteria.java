package ru.vistar.demo.customers.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import ru.vistar.demo.customers.domain.enumeration.Sex;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link ru.vistar.demo.customers.domain.Customers} entity. This class is used
 * in {@link ru.vistar.demo.customers.web.rest.CustomersResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /customers?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CustomersCriteria implements Serializable, Criteria {

    /**
     * Class for filtering Sex
     */
    public static class SexFilter extends Filter<Sex> {

        public SexFilter() {}

        public SexFilter(SexFilter filter) {
            super(filter);
        }

        @Override
        public SexFilter copy() {
            return new SexFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter customerId;

    private StringFilter firstName;

    private StringFilter lastName;

    private StringFilter middleName;

    private SexFilter sex;

    private InstantFilter birthday;

    private ZonedDateTimeFilter createTime;

    private ZonedDateTimeFilter lastUpdateTime;

    private Boolean distinct;

    public CustomersCriteria() {}

    public CustomersCriteria(CustomersCriteria other) {
        this.customerId = other.optionalCustomerId().map(LongFilter::copy).orElse(null);
        this.firstName = other.optionalFirstName().map(StringFilter::copy).orElse(null);
        this.lastName = other.optionalLastName().map(StringFilter::copy).orElse(null);
        this.middleName = other.optionalMiddleName().map(StringFilter::copy).orElse(null);
        this.sex = other.optionalSex().map(SexFilter::copy).orElse(null);
        this.birthday = other.optionalBirthday().map(InstantFilter::copy).orElse(null);
        this.createTime = other.optionalCreateTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.lastUpdateTime = other.optionalLastUpdateTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public CustomersCriteria copy() {
        return new CustomersCriteria(this);
    }

    public LongFilter getCustomerId() {
        return customerId;
    }

    public Optional<LongFilter> optionalCustomerId() {
        return Optional.ofNullable(customerId);
    }

    public LongFilter customerId() {
        if (customerId == null) {
            setCustomerId(new LongFilter());
        }
        return customerId;
    }

    public void setCustomerId(LongFilter customerId) {
        this.customerId = customerId;
    }

    public StringFilter getFirstName() {
        return firstName;
    }

    public Optional<StringFilter> optionalFirstName() {
        return Optional.ofNullable(firstName);
    }

    public StringFilter firstName() {
        if (firstName == null) {
            setFirstName(new StringFilter());
        }
        return firstName;
    }

    public void setFirstName(StringFilter firstName) {
        this.firstName = firstName;
    }

    public StringFilter getLastName() {
        return lastName;
    }

    public Optional<StringFilter> optionalLastName() {
        return Optional.ofNullable(lastName);
    }

    public StringFilter lastName() {
        if (lastName == null) {
            setLastName(new StringFilter());
        }
        return lastName;
    }

    public void setLastName(StringFilter lastName) {
        this.lastName = lastName;
    }

    public StringFilter getMiddleName() {
        return middleName;
    }

    public Optional<StringFilter> optionalMiddleName() {
        return Optional.ofNullable(middleName);
    }

    public StringFilter middleName() {
        if (middleName == null) {
            setMiddleName(new StringFilter());
        }
        return middleName;
    }

    public void setMiddleName(StringFilter middleName) {
        this.middleName = middleName;
    }

    public SexFilter getSex() {
        return sex;
    }

    public Optional<SexFilter> optionalSex() {
        return Optional.ofNullable(sex);
    }

    public SexFilter sex() {
        if (sex == null) {
            setSex(new SexFilter());
        }
        return sex;
    }

    public void setSex(SexFilter sex) {
        this.sex = sex;
    }

    public InstantFilter getBirthday() {
        return birthday;
    }

    public Optional<InstantFilter> optionalBirthday() {
        return Optional.ofNullable(birthday);
    }

    public InstantFilter birthday() {
        if (birthday == null) {
            setBirthday(new InstantFilter());
        }
        return birthday;
    }

    public void setBirthday(InstantFilter birthday) {
        this.birthday = birthday;
    }

    public ZonedDateTimeFilter getCreateTime() {
        return createTime;
    }

    public Optional<ZonedDateTimeFilter> optionalCreateTime() {
        return Optional.ofNullable(createTime);
    }

    public ZonedDateTimeFilter createTime() {
        if (createTime == null) {
            setCreateTime(new ZonedDateTimeFilter());
        }
        return createTime;
    }

    public void setCreateTime(ZonedDateTimeFilter createTime) {
        this.createTime = createTime;
    }

    public ZonedDateTimeFilter getLastUpdateTime() {
        return lastUpdateTime;
    }

    public Optional<ZonedDateTimeFilter> optionalLastUpdateTime() {
        return Optional.ofNullable(lastUpdateTime);
    }

    public ZonedDateTimeFilter lastUpdateTime() {
        if (lastUpdateTime == null) {
            setLastUpdateTime(new ZonedDateTimeFilter());
        }
        return lastUpdateTime;
    }

    public void setLastUpdateTime(ZonedDateTimeFilter lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final CustomersCriteria that = (CustomersCriteria) o;
        return (
            Objects.equals(customerId, that.customerId) &&
            Objects.equals(firstName, that.firstName) &&
            Objects.equals(lastName, that.lastName) &&
            Objects.equals(middleName, that.middleName) &&
            Objects.equals(sex, that.sex) &&
            Objects.equals(birthday, that.birthday) &&
            Objects.equals(createTime, that.createTime) &&
            Objects.equals(lastUpdateTime, that.lastUpdateTime) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerId, firstName, lastName, middleName, sex, birthday, createTime, lastUpdateTime, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CustomersCriteria{" +
            optionalCustomerId().map(f -> "customerId=" + f + ", ").orElse("") +
            optionalFirstName().map(f -> "firstName=" + f + ", ").orElse("") +
            optionalLastName().map(f -> "lastName=" + f + ", ").orElse("") +
            optionalMiddleName().map(f -> "middleName=" + f + ", ").orElse("") +
            optionalSex().map(f -> "sex=" + f + ", ").orElse("") +
            optionalBirthday().map(f -> "birthday=" + f + ", ").orElse("") +
            optionalCreateTime().map(f -> "createTime=" + f + ", ").orElse("") +
            optionalLastUpdateTime().map(f -> "lastUpdateTime=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
