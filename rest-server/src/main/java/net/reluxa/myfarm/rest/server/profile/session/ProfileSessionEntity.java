package net.reluxa.myfarm.rest.server.profile.session;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.profile.session.ProfileSession;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "profile_session")
@Data
@NoArgsConstructor
public class ProfileSessionEntity implements ProfileSession, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private Date timeCreated;

    @ManyToOne
    private ProfileEntity profile;

    @Column
    private Date timeLoaded;

    @Column
    private Date timeDeleted;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "profile_session_members", joinColumns = {@JoinColumn(name = "profile_session_id")})
    @Column(name = "member_id")
    private Set<UUID> members;

    @OneToOne
    private ProfileSessionOwnerEntity owner;

    @Column(nullable = false)
    private int startTick;

    @Column(nullable = false)
    private int bulkTicks;

    @Column
    private Integer endTick;
}
