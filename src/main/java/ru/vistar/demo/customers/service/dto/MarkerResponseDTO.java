package ru.vistar.demo.customers.service.dto;

import java.time.LocalDateTime;

public class MarkerResponseDTO {
    private Long id;
    private Long mapId;
    private Double latitude;
    private Double longitude;
    private String type;
    private Double price;
    private String attributes;
    private String iconId;
    private LocalDateTime createdDate;
    private LocalDateTime modifiedDate;

    public MarkerResponseDTO() {}

    public MarkerResponseDTO(Long id, Long mapId, Double latitude, Double longitude, String type, 
                           Double price, String attributes, String iconId, 
                           LocalDateTime createdDate, LocalDateTime modifiedDate) {
        this.id = id;
        this.mapId = mapId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.type = type;
        this.price = price;
        this.attributes = attributes;
        this.iconId = iconId;
        this.createdDate = createdDate;
        this.modifiedDate = modifiedDate;
    }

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


    public String getIconId() {
        return iconId;
    }

    public void setIconId(String iconId) {
        this.iconId = iconId;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(LocalDateTime modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public String getAttributes() {
        return attributes;
    }

    public void setAttributes(String attributes) {
        this.attributes = attributes;
    }
}