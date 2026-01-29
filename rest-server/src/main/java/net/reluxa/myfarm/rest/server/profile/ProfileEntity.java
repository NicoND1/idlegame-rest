package net.reluxa.myfarm.rest.server.profile;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.profile.Profile;
import net.reluxa.myfarm.profile.member.ProfileMember;
import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import net.reluxa.myfarm.rest.server.profile.member.ProfileMemberEntity;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntity;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.Where;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "profile")
@Data
@NoArgsConstructor
@SQLRestriction("deleted = false")
public class ProfileEntity implements Profile, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private Date timeCreated;

    @Version
    @Column(nullable = false)
    private Integer version;

    @Column
    @ColumnDefault("'My Profile'")
    private String name;

    @OneToMany(cascade = CascadeType.ALL)
    private List<ProfileMemberEntity> members;

    @OneToOne
    private ResourceContainerEntity storage;

    // TODO: level holder is getting cached by LevelHolderService, we need to make sure that it's consistent with ProfileService caching
    @OneToOne
    private LevelHolderEntity levelHolder;

    @Column(nullable = false)
    private boolean deleted = false;

    @Override
    public @NotNull Collection<ProfileMember> getMembers() {
        return members.stream().map(ProfileMember.class::cast).toList();
    }
}
