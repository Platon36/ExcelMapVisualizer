package ru.vistar.demo.customers.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

/**
 * A DTO for the {@link ru.vistar.demo.customers.domain.MapLink} entity.
 */
public class MapLinkDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long mapId;

    private String shortUrl;

    @Schema(description = "дата и время создания записи", requiredMode = Schema.RequiredMode.REQUIRED)
    private Instant createdAt;

    @NotNull
    private boolean isPublic;

    @Schema(description = "дата и время обновления записи", requiredMode = Schema.RequiredMode.REQUIRED)
    private Instant modifiedDate;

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

    public String getShortUrl() {
        return shortUrl;
    }

    public void setShortUrl(String shortUrl) {
        this.shortUrl = shortUrl;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public boolean getIsPublic() {
        return isPublic;
    }

    public void setIsPublic(boolean aPublic) {
        this.isPublic = aPublic;
    }

    public Instant getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(Instant modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MapLinkDTO)) {
            return false;
        }

        MapLinkDTO mapLinkDTO = (MapLinkDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, mapLinkDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "MapLinkDTO{" +
            "id=" + id +
            ", mapId=" + mapId +
            ", shortUrl='" + shortUrl + '\'' +
            ", createdAt=" + createdAt +
            ", isPublic=" + isPublic +
            ", modifiedDate=" + modifiedDate +
            '}';
    }
}
