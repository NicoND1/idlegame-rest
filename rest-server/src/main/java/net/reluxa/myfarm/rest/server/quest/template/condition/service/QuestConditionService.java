package net.reluxa.myfarm.rest.server.quest.template.condition.service;

import net.reluxa.myfarm.quest.template.QuestConditionDto;
import net.reluxa.myfarm.rest.server.quest.template.condition.QuestConditionEntity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

public interface QuestConditionService {
    @NotNull QuestConditionEntity createQuestCondition(@NotNull QuestConditionDto questCondition);

    @NotNull List<QuestConditionEntity> getAllQuestConditions();

    @NotNull QuestConditionEntity getQuestConditionById(UUID id);

    @NotNull QuestConditionEntity updateQuestCondition(UUID id, QuestConditionDto questCondition);

    void deleteQuestCondition(@NotNull UUID id);
}
