package pl.lodz.p.wiktor_mandra.grrelendarspringboot.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.auth.PlantAction;

import java.sql.Date;

@Entity
public class ActionLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Date date;

    @JsonBackReference(value = "ActionLogPlantReference")
    @ManyToOne
    @JoinColumn(name = "plant_id")
    private Plant plant;

    @JsonBackReference(value = "ActionLogUserReference")
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private PlantAction plantAction;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Plant getPlant() {
        return plant;
    }

    public void setPlant(Plant plant) {
        this.plant = plant;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public PlantAction getPlantAction() {
        return plantAction;
    }

    public void setPlantAction(PlantAction plantAction) {
        this.plantAction = plantAction;
    }
}
