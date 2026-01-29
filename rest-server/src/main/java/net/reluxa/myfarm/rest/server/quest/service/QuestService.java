package net.reluxa.myfarm.rest.server.quest.service;

import net.reluxa.myfarm.rest.quest.QuestCreateRequest;
import net.reluxa.myfarm.rest.quest.QuestProfileUpdateRequest;
import net.reluxa.myfarm.rest.server.quest.QuestEntity;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface QuestService {
    @NotNull QuestEntity create(@NotNull UUID profileId, @NotNull QuestCreateRequest request);

    void delete(@NotNull UUID questId);

    void update(@NotNull UUID questProfileId, @NotNull QuestProfileUpdateRequest updateRequest);
}
