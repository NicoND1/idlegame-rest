package net.reluxa.myfarm.rest.server.profile;

import net.reluxa.myfarm.rest.server.profile.member.ProfileMemberEntity;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileRepository extends JpaRepository<ProfileEntity, UUID> {
    @NotNull Collection<ProfileEntity> findByMembersContains(@NotNull ProfileMemberEntity member);
}
