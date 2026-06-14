package pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.Plant;

import java.util.Set;

public interface PlantRepository extends JpaRepository<Plant, Long> {
    Set<Plant> findByRoomId(Long roomId);
    Plant findPlantById(Long id);
}
