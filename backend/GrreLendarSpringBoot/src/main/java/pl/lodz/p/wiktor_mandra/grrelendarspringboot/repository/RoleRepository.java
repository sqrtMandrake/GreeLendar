package pl.lodz.p.wiktor_mandra.grrelendarspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.auth.AccessLevel;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.model.Role;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(AccessLevel accessLevel);
}
