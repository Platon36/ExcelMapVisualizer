package ru.vistar.demo.customers.domain;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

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

    @OneToMany(mappedBy = "map", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Marker> markers = new ArrayList<>();

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "is_public", columnDefinition = "boolean default false")
    private boolean isPublic;

    @Column(name = "created_date", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdDate;

    @Column(name = "modified_date")
    private LocalDateTime modifiedDate;

    @OneToMany(
        mappedBy = "map",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<MapLink> mapLinks = new ArrayList<>();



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

    public List<Marker> getMarkers() {
        return markers;
    }

    public void setMarkers(List<Marker> markers) {
        this.markers = markers;
    }

    public void addMarker(Marker marker) {
        this.getMarkers().add(marker);
        marker.setMap(this);
    }

    public void removeMarker(Marker marker) {
        markers.remove(marker);
        marker.setMap(null);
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

    @PrePersist
    public void onCreate() {
        this.createdDate = LocalDateTime.now();
        this.modifiedDate = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.modifiedDate = LocalDateTime.now();
    }
}
