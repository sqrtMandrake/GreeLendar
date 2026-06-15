package pl.lodz.p.wiktor_mandra.grrelendarspringboot.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.User;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserRepository userRepository;

    @Autowired
    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<User> postUser(@RequestBody User user) {
        userRepository.save(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @DeleteMapping("/id")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<User> deleteUser(@PathVariable Long id) {
        User deleteUser = userRepository.findById(id).orElse(null);
        if (deleteUser == null) {
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        userRepository.delete(deleteUser);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
