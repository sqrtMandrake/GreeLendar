package pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.Photo;

import java.util.Set;

public interface PhotoRepository extends JpaRepository<Photo, Long> {
    Set<Photo> findByUserId(Long userId);
    Set<Photo> findByPlantId(Long plantId);
}
