package net.reluxa.myfarm.rest.server.profile.member;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileMemberRepository extends JpaRepository<ProfileMemberEntity, UUID> {
    @Query("SELECT pm FROM ProfileMemberEntity pm WHERE pm.uniqueId = :uniqueId AND pm.profile.deleted = false")
    @NotNull Collection<ProfileMemberEntity> findByUniqueId(@NotNull UUID uniqueId);
}
