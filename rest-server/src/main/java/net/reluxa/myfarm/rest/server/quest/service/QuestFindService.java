package net.reluxa.myfarm.rest.server.quest.service;

import net.reluxa.myfarm.rest.server.quest.QuestEntity;
import net.reluxa.myfarm.rest.server.quest.QuestProfileEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface QuestFindService {
    @NotNull Optional<QuestEntity> find(@NotNull UUID id);

    @NotNull QuestProfileEntity findByProfile(@NotNull UUID profileId);
}
