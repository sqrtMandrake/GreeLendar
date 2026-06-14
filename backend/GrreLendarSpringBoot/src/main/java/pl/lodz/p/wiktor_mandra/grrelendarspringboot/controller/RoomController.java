package pl.lodz.p.wiktor_mandra.grrelendarspringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.Plant;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.Room;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository.RoomRepository;

import java.util.List;

@RestController
@RequestMapping("/room")
public class RoomController {

    private RoomRepository roomRepository;

    @Autowired
    public RoomController(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @GetMapping
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Room> postRoom(@RequestBody Room room) {
        roomRepository.save(room);
        return new ResponseEntity<Room>(room, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Room> deleteRoom(@PathVariable Long id) {
        Room deleteRoom = roomRepository.findById(id).orElse(null);
        if (deleteRoom == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        roomRepository.delete(deleteRoom);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
