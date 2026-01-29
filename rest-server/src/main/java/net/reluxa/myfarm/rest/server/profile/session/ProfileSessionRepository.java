package net.reluxa.myfarm.rest.server.profile.session;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface ProfileSessionRepository extends JpaRepository<ProfileSessionEntity, UUID> {
    @NotNull Collection<ProfileSessionEntity> findByProfile_Id(@NotNull UUID profileId);

    @Query("SELECT pse FROM ProfileSessionEntity pse WHERE pse.profile.id = :profileId AND pse.timeDeleted IS NULL ORDER BY pse.timeCreated DESC LIMIT 1")
    @NotNull Optional<ProfileSessionEntity> findActive(@NotNull UUID profileId);

    @Query("SELECT pse FROM ProfileSessionEntity pse WHERE pse.profile.id = :profileId AND pse.endTick IS NOT NULL AND pse.timeDeleted IS NOT NULL ORDER BY pse.timeDeleted DESC LIMIT 1")
    @NotNull Optional<ProfileSessionEntity> findLastActive(@NotNull UUID profileId);

    @NotNull Collection<ProfileSessionEntity> findByTimeDeletedIsNull();
}
