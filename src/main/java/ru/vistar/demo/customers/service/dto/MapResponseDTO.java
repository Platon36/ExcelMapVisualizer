package ru.vistar.demo.customers.service.dto;

import java.time.LocalDateTime;

public class MapResponseDTO {
    private Long mapId;
    private String title;
    private boolean isPublic;
    private LocalDateTime createdDate;
    private LocalDateTime modifiedDate;

    private Long userId;

    public MapResponseDTO() {}

    public MapResponseDTO(Long mapId, String title, boolean isPublic,
                          LocalDateTime createdDate, LocalDateTime modifiedDate, Long userId) {
        this.mapId = mapId;
        this.title = title;
        this.isPublic = isPublic;
        this.createdDate = createdDate;
        this.modifiedDate = modifiedDate;
        this.userId = userId;
    }

    public Long getMapId() {
        return mapId;
    }

    public void setMapId(Long mapId) {
        this.mapId = mapId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean aPublic) {
        isPublic = aPublic;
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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
