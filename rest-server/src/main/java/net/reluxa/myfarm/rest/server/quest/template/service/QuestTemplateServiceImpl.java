package net.reluxa.myfarm.rest.server.quest.template.service;

import net.reluxa.myfarm.data.identifiable.Identifiable;
import net.reluxa.myfarm.quest.helper.QuestHelperContext;
import net.reluxa.myfarm.quest.helper.QuestHelperTypeDefinition;
import net.reluxa.myfarm.quest.helper.QuestHelperTypeDefinitionDto;
import net.reluxa.myfarm.quest.template.QuestAction;
import net.reluxa.myfarm.quest.template.QuestCondition;
import net.reluxa.myfarm.quest.template.QuestTemplateDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperContextEntity;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperTypeDefinitionEntity;
import net.reluxa.myfarm.rest.server.quest.helper.service.QuestHelperTypeDefinitionService;
import net.reluxa.myfarm.rest.server.quest.template.QuestTemplateEntity;
import net.reluxa.myfarm.rest.server.quest.template.QuestTemplateRepository;
import net.reluxa.myfarm.rest.server.quest.template.action.QuestActionEntity;
import net.reluxa.myfarm.rest.server.quest.template.condition.QuestConditionEntity;
import net.reluxa.myfarm.rest.server.resource.service.ResourceStakeService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

@Service
public class QuestTemplateServiceImpl implements QuestTemplateService {
    private final ResourceStakeService resourceStakeService;
    private final QuestTemplateRepository questTemplateRepository;
    private final QuestHelperTypeDefinitionService helperTypeDefinitionService;

    @Autowired
    public QuestTemplateServiceImpl(ResourceStakeService resourceStakeService, QuestTemplateRepository questTemplateRepository, QuestHelperTypeDefinitionService helperTypeDefinitionService) {
        this.resourceStakeService = resourceStakeService;
        this.questTemplateRepository = questTemplateRepository;
        this.helperTypeDefinitionService = helperTypeDefinitionService;
    }

    @Override
    public @NotNull QuestTemplateEntity createQuestTemplate(@NotNull QuestTemplateDto questTemplate) {
        QuestTemplateEntity templateEntity = new QuestTemplateEntity();
        templateEntity.setActions(new ArrayList<>());
        templateEntity.setConditions(new ArrayList<>());
        templateEntity.setHelpers(new ArrayList<>());

        apply(templateEntity, questTemplate);
        this.questTemplateRepository.save(templateEntity);
        return templateEntity;
    }

    @Override
    public @NotNull List<QuestTemplateEntity> getAllQuestTemplates() {
        return questTemplateRepository.findAll();
    }

    @Override
    public @NotNull QuestTemplateEntity getQuestTemplateById(@NotNull UUID id) {
        return questTemplateRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    @Override
    public @NotNull QuestTemplateEntity updateQuestTemplate(@NotNull UUID id, @NotNull QuestTemplateDto questTemplate) {
        QuestTemplateEntity questTemplateEntity = this.questTemplateRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        apply(questTemplateEntity, questTemplate);

        this.questTemplateRepository.save(questTemplateEntity);
        return questTemplateEntity;
    }

    @Override
    public void deleteQuestTemplate(@NotNull UUID id) {
        questTemplateRepository.deleteById(id);
    }

    private void apply(@NotNull QuestTemplateEntity entity, @NotNull QuestTemplateDto template) {
        entity.setName(template.getName());
        entity.setStake(this.resourceStakeService.create(template.getStake()));
        entity.setQuestType(template.getQuestType());
        entity.setLifetime(template.getLifetime());
        entity.setExpReward(template.getExpReward());

        applyActions(entity, template.getActions());
        applyConditions(entity, template.getConditions());
        applyHelpers(entity, template.getHelpers());
    }

    private void applyActions(@NotNull QuestTemplateEntity entity, @NotNull List<QuestAction> actions) {
        merge(
            entity.getActionEntities(),
            actions,
            QuestActionEntity::new,
            (actionEntity, questAction) -> {
                actionEntity.setType(questAction.getType());
                actionEntity.setName(questAction.getName());
                actionEntity.setConditionData(questAction.getConditionData());
                actionEntity.setConditionAmount(questAction.getConditionAmount());
            }
        );
    }

    private void applyConditions(@NotNull QuestTemplateEntity entity, @NotNull List<QuestCondition> conditions) {
        merge(
            entity.getConditionEntities(),
            conditions,
            QuestConditionEntity::new,
            (questConditionEntity, questCondition) -> {
                questConditionEntity.setName(questCondition.getName());
                questConditionEntity.setConditionType(questCondition.getConditionType());
                questConditionEntity.setConditionValue(questCondition.getConditionValue());
                questConditionEntity.setConditionAmount(questCondition.getConditionAmount());
                questConditionEntity.setLogicalOperator(questCondition.getLogicalOperator());
            }
        );
    }

    private void applyHelpers(@NotNull QuestTemplateEntity entity, @NotNull List<QuestHelperContext> helpers) {
        merge(
            entity.getHelperEntities(),
            helpers,
            QuestHelperContextEntity::new,
            (helperEntity, helperContext) -> {
                QuestHelperTypeDefinition helperType = helperContext.getHelperType();
                QuestHelperTypeDefinitionEntity helperTypeDefinitionEntity;
                if (helperType.getId() == null) {
                    helperTypeDefinitionEntity = this.helperTypeDefinitionService.createQuestHelperTypeDefinition(QuestHelperTypeDefinitionDto.of(helperType));
                } else {
                    helperTypeDefinitionEntity = this.helperTypeDefinitionService.getQuestHelperTypeDefinitionById(helperType.getId());
                }

                helperEntity.setHelperType(helperTypeDefinitionEntity);
                helperEntity.setQuestActionId(helperContext.getQuestActionId());
                helperEntity.setMessageKey(helperContext.getMessageKey());
                helperEntity.setTargetRegionName(helperContext.getTargetRegionName());
            }
        );
    }

    private <T extends Identifiable, E extends Identifiable> void merge(
        @NotNull List<E> currentEntities,
        @NotNull List<T> newEntities,
        @NotNull Supplier<E> entitySupplier,
        @NotNull BiConsumer<E, T> updater
    ) {
        for (E currentEntity : currentEntities) {
            boolean found = false;
            for (T newEntity : newEntities) {
                if (newEntity.getId() != null && newEntity.getId().equals(currentEntity.getId())) {
                    found = true;
                    updater.accept(currentEntity, newEntity);
                    break;
                }
            }

            if (!found) {
                currentEntities.remove(currentEntity);
            }
        }

        for (T newEntity : newEntities) {
            if (newEntity.getId() == null) {
                E entity = entitySupplier.get();
                updater.accept(entity, newEntity);
                currentEntities.add(entity);
            }
        }
    }
}
