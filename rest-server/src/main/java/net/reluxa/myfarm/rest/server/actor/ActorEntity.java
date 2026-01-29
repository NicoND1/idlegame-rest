package net.reluxa.myfarm.rest.server.actor;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import net.reluxa.myfarm.actor.Actor;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;

import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@MappedSuperclass
@Getter
@Setter
public abstract class ActorEntity implements Actor {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private Date timeCreated;

    @ManyToOne // TODO: use fetch LAZY?
    //@JoinColumn(name = "profile_id", nullable = false)
    private ProfileEntity profile;

    @Column(nullable = false)
    private String name;
}
