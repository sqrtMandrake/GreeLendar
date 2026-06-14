package pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.ActionLog;

import java.util.Set;

public interface ActionLogRepository extends JpaRepository<ActionLog, Long> {
    Set<ActionLog> findByUserId(Long userId);
    Set<ActionLog> findByPlantId(Long plantId);
}
