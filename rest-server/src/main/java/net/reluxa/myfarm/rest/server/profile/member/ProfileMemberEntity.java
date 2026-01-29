package net.reluxa.myfarm.rest.server.profile.member;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.profile.member.ProfileMember;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "profile_member")
@Data
@NoArgsConstructor
public class ProfileMemberEntity implements ProfileMember, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private Date timeCreated;

    @Version
    @Column(nullable = false)
    private Integer version;

    @Column(nullable = false)
    private UUID uniqueId;

    @ManyToOne
    @JoinColumn(name = "profile_id", nullable = false)
    private ProfileEntity profile;

    @Column(nullable = false)
    private Role role;
}
