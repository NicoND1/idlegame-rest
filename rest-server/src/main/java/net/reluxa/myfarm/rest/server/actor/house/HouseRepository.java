package net.reluxa.myfarm.rest.server.actor.house;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface HouseRepository extends JpaRepository<HouseEntity, UUID> {
    @NotNull Collection<HouseEntity> findByProfile_Id(@NotNull UUID profileId);
}
