package pl.lodz.p.wiktor_mandra.grrelendarspringboot.controller;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.Plant;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.Room;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.User;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository.PlantRepository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository.RoomRepository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository.UserRepository;

import java.sql.Date;
import java.util.List;

@RestController
@RequestMapping("/plant")
public class PlantController {

    private final PlantRepository plantRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    @Autowired
    public PlantController(PlantRepository plantRepository, RoomRepository roomRepository, UserRepository userRepository) {
        this.plantRepository = plantRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('GARDENER') or hasRole('USER')")
    public List<Plant> getAllPlants() {
        return plantRepository.findAll();
    }

    @PostMapping()
        @PreAuthorize("hasRole('ADMIN') or hasRole('GARDENER') or hasRole('USER')")
    public ResponseEntity<Plant> postPlant(@RequestBody Plant plant) {
        plant.setCreatedAt(new Date(System.currentTimeMillis()));

        if (plant.getRoom() != null) {
            Long roomId =  plant.getRoom().getId();

            Long userId = plant.getUser().getId();
            if (userId == null) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            User whichUser = userRepository.findUserById(userId);
            if (whichUser == null) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            plant.setUser(whichUser);

            if (roomRepository.findById(roomId).isPresent()) {
                Room existingRoom = roomRepository.findRoomById(roomId);
                if (existingRoom == null) {
                    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                }
                plant.setRoom(existingRoom);
            } else {
                Room savedRoom = roomRepository.save(plant.getRoom());
                plant.setRoom(savedRoom);
            }

        }
        System.out.println(plant.getRoom().getName());
        System.out.println(plant.getUser().getUsername());
        System.out.println(plant.getId());
        plantRepository.save(plant);
        return new ResponseEntity<>(plant, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('GARDENER')")
    public ResponseEntity<Plant> deletePlant(@PathVariable Long id) {
        Plant deletePlant = plantRepository.findPlantById(id);
        if (deletePlant == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        plantRepository.delete(deletePlant);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
