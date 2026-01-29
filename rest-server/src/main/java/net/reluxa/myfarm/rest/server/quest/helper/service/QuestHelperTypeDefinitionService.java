package net.reluxa.myfarm.rest.server.quest.helper.service;

import net.reluxa.myfarm.quest.helper.QuestHelperTypeDefinitionDto;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperTypeDefinitionEntity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

public interface QuestHelperTypeDefinitionService {
    @NotNull QuestHelperTypeDefinitionEntity createQuestHelperTypeDefinition(@NotNull QuestHelperTypeDefinitionDto questHelperTypeDefinition);

    @NotNull List<QuestHelperTypeDefinitionEntity> getAllQuestHelperTypeDefinitions();

    @NotNull QuestHelperTypeDefinitionEntity getQuestHelperTypeDefinitionById(@NotNull UUID id);

    @NotNull QuestHelperTypeDefinitionEntity updateQuestHelperTypeDefinition(@NotNull UUID id, @NotNull QuestHelperTypeDefinitionDto questHelperTypeDefinition);

    void deleteQuestHelperTypeDefinition(@NotNull UUID id);
}
