package net.reluxa.myfarm.rest.server.quest;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface QuestProfileRepository extends JpaRepository<QuestProfileEntity, UUID> {
    @NotNull Optional<QuestProfileEntity> findByProfile_Id(@NotNull UUID profileId);
}
