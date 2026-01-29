package net.reluxa.myfarm.rest.server.quest.helper.service;

import net.reluxa.myfarm.quest.helper.QuestHelperContextDto;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperContextEntity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

public interface QuestHelperContextService {
    @NotNull QuestHelperContextEntity createQuestHelperContext(@NotNull QuestHelperContextDto questHelperContext);

    @NotNull List<QuestHelperContextEntity> getAllQuestHelperContexts();

    @NotNull QuestHelperContextEntity getQuestHelperContextById(@NotNull UUID id);

    @NotNull QuestHelperContextEntity updateQuestHelperContext(@NotNull UUID id, @NotNull QuestHelperContextDto questHelperContext);

    void deleteQuestHelperContext(@NotNull UUID id);
}
