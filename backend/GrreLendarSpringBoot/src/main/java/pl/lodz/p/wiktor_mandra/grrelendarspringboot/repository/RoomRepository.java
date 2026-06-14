package pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {
    Room findRoomById(Long id);
}


