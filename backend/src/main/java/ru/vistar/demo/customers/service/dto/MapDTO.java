package ru.vistar.demo.customers.service.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * A DTO for the {@link ru.vistar.demo.customers.domain.Map} entity.
 */
public class MapDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    // Для запроса
    @NotBlank(message = "Title must not be blank")
    private String title;

    @NotNull
    private Boolean isPublic;

    @NotNull
    private Long userId;

    // Для ответа
    private Long mapId;

    @Schema(description = "дата и время создания записи", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createdDate;

    @Schema(description = "дата и время обновления записи", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime modifiedDate;

    public MapDTO() {}

    public MapDTO(String title, Boolean isPublic, Long userId) {
        this.title = title;
        this.isPublic = isPublic;
        this.userId = userId;
    }

    public MapDTO(Long mapId, String title, Boolean isPublic, LocalDateTime createdDate, LocalDateTime modifiedDate) {
        this.mapId = mapId;
        this.title = title;
        this.isPublic = isPublic;
        this.createdDate = createdDate;
        this.modifiedDate = modifiedDate;
    }

    // Геттеры и сеттеры
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Boolean getIsPublic() {
        return isPublic;
    }

    public void setIsPublic(Boolean isPublic) {
        this.isPublic = isPublic;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getMapId() {
        return mapId;
    }

    public void setMapId(Long mapId) {
        this.mapId = mapId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MapDTO)) {
            return false;
        }

        MapDTO mapDTO = (MapDTO) o;
        if (this.mapId == null) {
            return false;
        }
        return Objects.equals(this.mapId, mapDTO.mapId);
    }
    

    @Override
    public int hashCode() {
        return Objects.hash(this.mapId);
    }

    @Override
    public String toString() {
        return "MapDTO{" +
               "mapId=" + mapId +
               ", title='" + title + '\'' +
               ", isPublic=" + isPublic +
               ", userId=" + userId +
               ", createdDate=" + createdDate +
               ", modifiedDate=" + modifiedDate +
               '}';
    }
}
