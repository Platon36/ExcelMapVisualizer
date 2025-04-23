package ru.vistar.demo.customers.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "map_link")
public class MapLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "map_id", nullable = false)
    private Map map;

    @Column(name = "short_url", nullable = false, unique = true)
    private String shortUrl;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "is_public", nullable = false)
    private boolean isPublic;

    @Column(name = "modified_date")
    private Instant modifiedDate;

    // Метод для автоматического заполнения createdAt при сохранении
    @PrePersist
    public void prePersist() {
        if (createdAt == null) {
            createdAt = Instant.now(); // Устанавливаем текущее время при вставке в базу
        }
    }

    // Метод для автоматического обновления modifiedDate при обновлении
    @PreUpdate
    public void preUpdate() {
        modifiedDate = Instant.now(); // Устанавливаем текущее время при обновлении
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Map getMap() {
        return map;
    }

    public void setMap(Map map) {
        this.map = map;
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

    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean aPublic) {
        isPublic = aPublic;
    }

    public Instant getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(Instant modifiedDate) {
        this.modifiedDate = modifiedDate;
    }
}
