package net.reluxa.myfarm.rest.server.booster;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface BoosterRepository extends JpaRepository<BoosterEntity, UUID> {
    @NotNull Optional<BoosterEntity> findByProfileId(@NotNull UUID profileId);
}
