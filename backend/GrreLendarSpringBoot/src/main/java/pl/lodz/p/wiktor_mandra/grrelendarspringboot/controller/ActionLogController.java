package pl.lodz.p.wiktor_mandra.grrelendarspringboot.controller;

import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.ActionLog;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.Plant;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.User;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository.ActionLogRepository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository.PlantRepository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository.RoomRepository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository.UserRepository;

import java.net.http.HttpResponse;
import java.sql.Date;
import java.util.List;

@RestController
@RequestMapping("/action-log")
public class ActionLogController {

    private ActionLogRepository actionLogRepository;
    private PlantRepository plantRepository;
    private UserRepository userRepository;

    @Autowired
    public ActionLogController(ActionLogRepository actionLogRepository, PlantRepository plantRepository, UserRepository userRepository) {
        this.actionLogRepository = actionLogRepository;
        this.plantRepository = plantRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('GARDENER') or hasRole('USER')")
    public List<ActionLog> getAllActionLogs() {
        return actionLogRepository.findAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('GARDENER') or hasRole('USER')")
    public ResponseEntity<ActionLog> postActionLog(@RequestBody ActionLog actionLog) {
        actionLog.setDate(new Date(System.currentTimeMillis()));
        Long plantId = actionLog.getPlant().getId();
        Long userId = actionLog.getUser().getId();
        if (plantId == null ||  userId == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Plant whichPlant = plantRepository.findPlantById(userId);
        User whichUser =  userRepository.findUserById(userId);
        if (whichPlant == null || whichUser == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        actionLog.setPlant(whichPlant);
        actionLog.setUser(whichUser);
        actionLogRepository.save(actionLog);
        return new ResponseEntity<>(actionLog, HttpStatus.CREATED);
    }

    @DeleteMapping("/id")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ActionLog> deleteActionLog(@PathVariable Long id) {
        ActionLog deleteActionLog = actionLogRepository.findById(id).orElse(null);
        if (deleteActionLog == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        actionLogRepository.delete(deleteActionLog);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
