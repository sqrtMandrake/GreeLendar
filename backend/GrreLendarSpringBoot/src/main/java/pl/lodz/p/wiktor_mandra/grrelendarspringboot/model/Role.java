package pl.lodz.p.wiktor_mandra.grrelendarspringboot.model;

import jakarta.persistence.*;
import org.hibernate.annotations.NaturalId;
import pl.lodz.p.wiktor_mandra.grrelendarspringboot.auth.AccessLevel;

@Entity
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @NaturalId
    private AccessLevel name;

    public Role() {}

    public Role(AccessLevel name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AccessLevel getName() {
        return name;
    }

    public void setName(AccessLevel accessLevel) {
        this.name = accessLevel;
    }
}
