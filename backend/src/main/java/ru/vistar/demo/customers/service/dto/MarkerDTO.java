package ru.vistar.demo.customers.service.dto;

import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.Objects;

public class MarkerDTO implements Serializable {
    private Long id;
    private Long mapId;
    private Double latitude;
    private Double longitude;
    private String type;
    private Double price;
    private String attributes;
    private String iconId;
    private ZonedDateTime createdDate;
    private ZonedDateTime modifiedDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMapId() {
        return mapId;
    }

    public void setMapId(Long mapId) {
        this.mapId = mapId;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getAttributes() {
        return attributes;
    }

    public void setAttributes(String attributes) {
        this.attributes = attributes;
    }

    public ZonedDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(ZonedDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public ZonedDateTime getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(ZonedDateTime modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public String getIconId() {
        return iconId;
    }

    public void setIconId(String iconId) {
        this.iconId = iconId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MarkerDTO markerDto = (MarkerDTO) o;
        return Objects.equals(id, markerDto.id)
            && Objects.equals(mapId, markerDto.mapId)
            && Objects.equals(latitude, markerDto.latitude)
            && Objects.equals(longitude, markerDto.longitude)
            && Objects.equals(type, markerDto.type)
            && Objects.equals(price, markerDto.price)
            && Objects.equals(attributes, markerDto.attributes)
            && Objects.equals(iconId, markerDto.iconId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, mapId, latitude, longitude, type, price, attributes, iconId);
    }

    @Override
    public String toString() {
        return "MarkerDto{" +
               "id=" + id +
               ", mapId=" + mapId +
               ", latitude=" + latitude +
               ", longitude=" + longitude +
               ", type='" + type + '\'' +
               ", price=" + price +
               ", attributes='" + attributes + '\'' +
               ", iconId='" + iconId + '\'' +
               ", createdDate=" + createdDate +
               ", modifiedDate=" + modifiedDate +
               '}';
    }
}
