package pl.lodz.p.wiktor_mandra.grrelendarspringboot.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.sql.Date;
import java.util.Set;

@Entity
@Table(name = "plant")
public class Plant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;

    private String genus;

    private String name;

    private Date createdAt;

    private Double waterRate;

    private Double fertilizerRate;

    private Double sprinkleRate;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "plant")
    private Set<Photo> photos;

    @JsonBackReference(value = "plantRoomReference")
    @ManyToOne(cascade = { CascadeType.MERGE })
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @JsonManagedReference(value = "ActionLogPlantReference")
    @OneToMany(mappedBy = "plant", cascade = CascadeType.ALL)
    private Set<ActionLog> actionLogs;

    @ManyToOne(fetch = FetchType.EAGER)
    private User user;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getGenus() {
        return genus;
    }

    public void setGenus(String genus) {
        this.genus = genus;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Double getWaterRate() {
        return waterRate;
    }

    public void setWaterRate(Double waterRate) {
        this.waterRate = waterRate;
    }

    public Double getFertilizerRate() {
        return fertilizerRate;
    }

    public void setFertilizerRate(Double fertilizerRate) {
        this.fertilizerRate = fertilizerRate;
    }

    public Double getSprinkleRate() {
        return sprinkleRate;
    }

    public void setSprinkleRate(Double sprinkleRate) {
        this.sprinkleRate = sprinkleRate;
    }

    public Set<Photo> getPhotos() {
        return photos;
    }

    public void setPhotos(Set<Photo> photos) {
        this.photos = photos;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public Set<ActionLog> getActionLogs() {
        return actionLogs;
    }

    public void setActionLogs(Set<ActionLog> actionLogs) {
        this.actionLogs = actionLogs;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
