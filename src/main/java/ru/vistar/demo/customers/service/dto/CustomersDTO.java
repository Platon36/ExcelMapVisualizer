package ru.vistar.demo.customers.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import ru.vistar.demo.customers.domain.enumeration.Sex;

/**
 * A DTO for the {@link ru.vistar.demo.customers.domain.Customers} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CustomersDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long customerId;

    @NotNull
    @Size(max = 64)
    private String firstName;

    @NotNull
    @Size(max = 64)
    private String lastName;

    @NotNull
    @Size(max = 64)
    private String middleName;

    @NotNull
    private Sex sex;

    @NotNull
    private Instant birthday;

    @NotNull
    @Schema(description = "дата и время создания записи", requiredMode = Schema.RequiredMode.REQUIRED)
    private ZonedDateTime createTime;

    @NotNull
    @Schema(description = "дата и время обновления записи", requiredMode = Schema.RequiredMode.REQUIRED)
    private ZonedDateTime lastUpdateTime;

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public Sex getSex() {
        return sex;
    }

    public void setSex(Sex sex) {
        this.sex = sex;
    }

    public Instant getBirthday() {
        return birthday;
    }

    public void setBirthday(Instant birthday) {
        this.birthday = birthday;
    }

    public ZonedDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(ZonedDateTime createTime) {
        this.createTime = createTime;
    }

    public ZonedDateTime getLastUpdateTime() {
        return lastUpdateTime;
    }

    public void setLastUpdateTime(ZonedDateTime lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CustomersDTO)) {
            return false;
        }

        CustomersDTO customersDTO = (CustomersDTO) o;
        if (this.customerId == null) {
            return false;
        }
        return Objects.equals(this.customerId, customersDTO.customerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.customerId);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CustomersDTO{" +
            "customerId=" + getCustomerId() +
            ", firstName='" + getFirstName() + "'" +
            ", lastName='" + getLastName() + "'" +
            ", middleName='" + getMiddleName() + "'" +
            ", sex='" + getSex() + "'" +
            ", birthday='" + getBirthday() + "'" +
            ", createTime='" + getCreateTime() + "'" +
            ", lastUpdateTime='" + getLastUpdateTime() + "'" +
            "}";
    }
}
