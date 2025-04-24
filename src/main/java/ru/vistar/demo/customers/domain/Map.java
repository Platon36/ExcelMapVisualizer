package ru.vistar.demo.customers.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "map")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Map implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "map_id", unique = true)
    private Long mapId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "is_public", columnDefinition = "boolean default false")
    private boolean isPublic;

    @Column(name = "createdDate", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdDate;

    @Column(name = "modifiedDate")
    private LocalDateTime modifiedDate;


    public Long getMapId() {
        return mapId;
    }

    public void setMapId(Long mapId) {
        this.mapId = mapId;
    }

    public Map mapId(Long id) {
        this.setMapId(id);
        return this;
    }


    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Map user(User user) {
        this.setUser(user);
        return this;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Map title(String title) {
        this.setTitle(title);
        return this;
    }


    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean aPublic) {
        isPublic = aPublic;
    }

    public Map isPublic(boolean isPublic) {
        this.setPublic(isPublic);
        return this;
    }


    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public Map createdDate(LocalDateTime createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }


    public LocalDateTime getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(LocalDateTime modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public Map modifiedDate(LocalDateTime modifiedDate) {
        this.setModifiedDate(modifiedDate);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Map)) {
            return false;
        }
        return getMapId() != null && getMapId().equals(((Map) o).getMapId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Map{" +
               "mapId=" + mapId +
               ", title='" + title + '\'' +
               ", isPublic=" + isPublic +
               ", createdDate=" + createdDate +
               ", modifiedDate=" + modifiedDate +
               ", user=" + (user != null ? user.getId() : null) +
               '}';
    }

    public Long getId() {
        return mapId;
    }
}
