package pl.lodz.p.wiktor_mandra.grrelendarspringboot.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Room {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    @JsonManagedReference(value = "plantRoomReference")
    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    private Set<Plant> plants;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Plant> getPlants() {
        return plants;
    }

    public void setPlants(Set<Plant> plants) {
        this.plants = plants;
    }
}
