package net.reluxa.myfarm.rest.server.quest.template.action.service;

import net.reluxa.myfarm.quest.template.QuestActionDto;
import net.reluxa.myfarm.rest.server.quest.template.action.QuestActionEntity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

public interface QuestActionService {
    @NotNull QuestActionEntity createQuestAction(@NotNull QuestActionDto questAction);

    @NotNull List<QuestActionEntity> getAllQuestActions();

    @NotNull QuestActionEntity getQuestActionById(@NotNull UUID id);

    @NotNull QuestActionEntity updateQuestAction(@NotNull UUID id, @NotNull QuestActionDto questAction);

    void deleteQuestAction(@NotNull UUID id);
}
