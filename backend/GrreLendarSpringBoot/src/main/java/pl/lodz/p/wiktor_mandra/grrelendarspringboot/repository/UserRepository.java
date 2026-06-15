package pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findUserById(Long id);
    Optional<User> findUserByUsername(String username);
    Boolean existsByUsername(String username);
}
