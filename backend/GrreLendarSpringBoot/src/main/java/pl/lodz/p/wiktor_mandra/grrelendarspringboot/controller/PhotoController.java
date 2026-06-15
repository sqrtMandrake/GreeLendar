package pl.lodz.p.wiktor_mandra.grrelendarspringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.io.ApplicationResourceLoader;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.Photo;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository.PhotoRepository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository.PlantRepository;

import java.io.File;
import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/photo")
public class PhotoController {

    private PhotoRepository photoRepository;
    private PlantRepository plantRepository;

    @Autowired
    public PhotoController(PhotoRepository photoRepository, PlantRepository plantRepository) {
        this.photoRepository = photoRepository;
        this.plantRepository = plantRepository;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('GARDENER') or hasRole('USER')")

    public List<Photo> getPhotos() {
        return photoRepository.findAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('GARDENER') or hasRole('USER')")
    public ResponseEntity<Photo> createPhoto(@RequestBody Photo photo) {
        File file = new File(photo.getPath());
        if (!file.isFile()) {
            System.out.println("not a filepath");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(photoRepository.save(photo), HttpStatus.CREATED);
    }

}
