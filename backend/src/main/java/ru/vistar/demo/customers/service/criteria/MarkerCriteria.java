package ru.vistar.demo.customers.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;

import org.springdoc.core.annotations.ParameterObject;

import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.DoubleFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;
import tech.jhipster.service.filter.ZonedDateTimeFilter;

/**
 * Criteria class for the {@link ru.vistar.demo.customers.domain.Marker} entity. This class is used
 * in {@link ru.vistar.demo.customers.web.rest.MapResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MarkerCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    public class AttributesFilter extends StringFilter  {

        public AttributesFilter() {}

        public AttributesFilter(AttributesFilter filter) {
            super(filter);
        }

        @Override
        public AttributesFilter copy() {
            return new AttributesFilter(this);
        }
    }

    private LongFilter id;
    private LongFilter mapId;
    private DoubleFilter latitude;
    private DoubleFilter longitude;
    private StringFilter type;
    private DoubleFilter price;
    private AttributesFilter attributes;
    private StringFilter iconId;
    private ZonedDateTimeFilter createdDate;
    private ZonedDateTimeFilter modifiedDate;
    private Boolean distinct;

    public MarkerCriteria() {}

    public MarkerCriteria(MarkerCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.mapId = other.optionalMapId().map(LongFilter::copy).orElse(null);
        this.latitude = other.optionalLatitude().map(DoubleFilter::copy).orElse(null);
        this.longitude = other.optionalLongitude().map(DoubleFilter::copy).orElse(null);
        this.type = other.optionalType().map(StringFilter::copy).orElse(null);
        this.price = other.optionalPrice().map(DoubleFilter::copy).orElse(null);
        this.attributes = other.optionalAttributes().map(AttributesFilter::copy).orElse(null);
        this.iconId = other.optionalIconId().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(ZonedDateTimeFilter::copy).orElse(null);
        this.modifiedDate = other.optionalModifiedDate().map(ZonedDateTimeFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MarkerCriteria copy() {
        return new MarkerCriteria(this);
    }

    public LongFilter getId() { return id; }

    public Optional<LongFilter> optionalId() { return Optional.ofNullable(id); }

    public LongFilter id() {
        if (id == null) setId(new LongFilter());
        return id;
    }

    public void setId(LongFilter id) { this.id = id; }

    public LongFilter getMapId() {
        return mapId;
    }

    public Optional<LongFilter> optionalMapId() {
        return Optional.ofNullable(mapId);
    }

    public LongFilter mapId() {
        if (mapId == null) {
            setMapId(new LongFilter());
        }
        return mapId;
    }

    public void setMapId(LongFilter mapId) {
        this.mapId = mapId;
    }

    public DoubleFilter getLatitude() {
        return latitude;
    }

    public Optional<DoubleFilter> optionalLatitude() {
        return Optional.ofNullable(latitude);
    }

    public DoubleFilter latitude() {
        if (latitude == null) {
            setLatitude(new DoubleFilter());
        }
        return latitude;
    }

    public void setLatitude(DoubleFilter latitude) {
        this.latitude = latitude;
    }

    public DoubleFilter getLongitude() {
        return longitude;
    }

    public Optional<DoubleFilter> optionalLongitude() {
        return Optional.ofNullable(longitude);
    }

    public DoubleFilter longitude() {
        if (longitude == null) {
            setLongitude(new DoubleFilter());
        }
        return longitude;
    }

    public void setLongitude(DoubleFilter longitude) {
        this.longitude = longitude;
    }

    public StringFilter getType() {
        return type;
    }

    public Optional<StringFilter> optionalType() {
        return Optional.ofNullable(type);
    }

    public StringFilter type() {
        if (type == null) {
            setType(new StringFilter());
        }
        return type;
    }

    public void setType(StringFilter type) {
        this.type = type;
    }

    public DoubleFilter getPrice() {
        return price;
    }

    public Optional<DoubleFilter> optionalPrice() {
        return Optional.ofNullable(price);
    }

    public DoubleFilter price() {
        if (price == null) {
            setPrice(new DoubleFilter());
        }
        return price;
    }

    public void setPrice(DoubleFilter price) {
        this.price = price;
    }

    public AttributesFilter getAttributes() {
        return attributes;
    }

    public Optional<AttributesFilter> optionalAttributes() {
        return Optional.ofNullable(attributes);
    }

    public AttributesFilter attributes() {
        if (attributes == null) {
            setAttributes(new AttributesFilter());
        }
        return attributes;
    }

    public void setAttributes(AttributesFilter attributes) {
        this.attributes = attributes;
    }

    public StringFilter getIconId() {
        return iconId;
    }

    public Optional<StringFilter> optionalIconId() {
        return Optional.ofNullable(iconId);
    }

    public StringFilter iconId() {
        if (iconId == null) {
            setIconId(new StringFilter());
        }
        return iconId;
    }

    public void setIconId(StringFilter iconId) {
        this.iconId = iconId;
    }

    public ZonedDateTimeFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<ZonedDateTimeFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public ZonedDateTimeFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new ZonedDateTimeFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(ZonedDateTimeFilter createdDate) {
        this.createdDate = createdDate;
    }

    public ZonedDateTimeFilter getModifiedDate() {
        return modifiedDate;
    }

    public Optional<ZonedDateTimeFilter> optionalModifiedDate() {
        return Optional.ofNullable(modifiedDate);
    }

    public ZonedDateTimeFilter modifiedDate() {
        if (modifiedDate == null) {
            setModifiedDate(new ZonedDateTimeFilter());
        }
        return modifiedDate;
    }

    public void setModifiedDate(ZonedDateTimeFilter modifiedDate) {
        this.modifiedDate = modifiedDate;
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
        final MarkerCriteria that = (MarkerCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(mapId, that.mapId) &&
            Objects.equals(latitude, that.latitude) &&
            Objects.equals(longitude, that.longitude) &&
            Objects.equals(type, that.type) &&
            Objects.equals(price, that.price) &&
            Objects.equals(attributes, that.attributes) &&
            Objects.equals(iconId, that.iconId) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(modifiedDate, that.modifiedDate) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            mapId,
            latitude,
            longitude,
            type,
            price,
            attributes,
            iconId,
            createdDate,
            modifiedDate,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MapCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalMapId().map(f -> "mapId=" + f + ", ").orElse("") +
            optionalLatitude().map(f -> "latitude=" + f + ", ").orElse("") +
            optionalLongitude().map(f -> "longitude=" + f + ", ").orElse("") +
            optionalType().map(f -> "type=" + f + ", ").orElse("") +
            optionalPrice().map(f -> "price=" + f + ", ").orElse("") +
            optionalAttributes().map(f -> "attributes=" + f + ", ").orElse("") +
            optionalIconId().map(f -> "iconId=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalModifiedDate().map(f -> "modifiedDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
