package net.reluxa.myfarm.rest.server.quest.template.action.service;

import lombok.RequiredArgsConstructor;
import net.reluxa.myfarm.quest.template.QuestActionDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.server.quest.template.action.QuestActionEntity;
import net.reluxa.myfarm.rest.server.quest.template.action.QuestActionRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class QuestActionServiceImpl implements QuestActionService {

    private final QuestActionRepository questActionRepository;

    @Override
    public @NotNull QuestActionEntity createQuestAction(@NotNull QuestActionDto questAction) {
        QuestActionEntity entity = new QuestActionEntity();
        apply(entity, questAction);
        return this.questActionRepository.save(entity);
    }

    @Override
    public @NotNull List<QuestActionEntity> getAllQuestActions() {
        return questActionRepository.findAll();
    }

    @Override
    public @NotNull QuestActionEntity getQuestActionById(@NotNull UUID id) {
        return questActionRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    @Override
    public @NotNull QuestActionEntity updateQuestAction(@NotNull UUID id, @NotNull QuestActionDto questAction) {
        QuestActionEntity entity = this.questActionRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        apply(entity, questAction);
        return this.questActionRepository.save(entity);
    }

    @Override
    public void deleteQuestAction(@NotNull UUID id) {
        questActionRepository.deleteById(id);
    }

    private void apply(@NotNull QuestActionEntity entity, @NotNull QuestActionDto update) {
        entity.setType(update.getType());
        entity.setName(update.getName());
        entity.setConditionAmount(update.getConditionAmount());
        entity.setConditionData(update.getConditionData());
    }
}
