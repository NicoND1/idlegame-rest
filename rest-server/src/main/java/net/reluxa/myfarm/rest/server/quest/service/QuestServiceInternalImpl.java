package net.reluxa.myfarm.rest.server.quest.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.quest.QuestProgressDto;
import net.reluxa.myfarm.quest.QuestStatus;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.quest.QuestCreateRequest;
import net.reluxa.myfarm.rest.quest.QuestProfileUpdateRequest;
import net.reluxa.myfarm.rest.server.quest.QuestEntity;
import net.reluxa.myfarm.rest.server.quest.QuestProfileEntity;
import net.reluxa.myfarm.rest.server.quest.QuestProfileRepository;
import net.reluxa.myfarm.rest.server.quest.QuestProgressEntity;
import net.reluxa.myfarm.rest.server.quest.QuestRepository;
import net.reluxa.myfarm.rest.server.resource.service.ResourceStakeService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Qualifier("internal")
@Log4j2
public class QuestServiceInternalImpl implements QuestService {
    private final QuestRepository questRepository;
    private final QuestProfileRepository questProfileRepository;
    private final QuestFindService questFindService;
    private final ResourceStakeService stakeService;

    @Autowired
    public QuestServiceInternalImpl(QuestRepository questRepository, QuestProfileRepository questProfileRepository, QuestFindService questFindService, ResourceStakeService stakeService) {
        this.questRepository = questRepository;
        this.questProfileRepository = questProfileRepository;
        this.questFindService = questFindService;
        this.stakeService = stakeService;
    }

    @Override
    @Transactional
    public @NotNull QuestEntity create(@NotNull UUID profileId, @NotNull QuestCreateRequest request) {
        QuestProfileEntity questProfile = this.questFindService.findByProfile(profileId);

        QuestEntity quest = new QuestEntity();
        quest.setTimeCreated(new Date());
        quest.setQuestProfile(questProfile);
        quest.setName(request.getName());
        quest.setType(request.getType());
        quest.setStatus(QuestStatus.ACTIVE);
        quest.setTimeScheduledDeletion(request.getTimeScheduledDeletion());
        quest.setStake(this.stakeService.create(request.getStake()));
        quest.setExpReward(request.getExpReward());

        this.questRepository.save(quest);

        List<QuestProgressEntity> progressEntities = new ArrayList<>();
        for (QuestProgressDto progress : request.getProgress()) {
            QuestProgressEntity progressEntity = new QuestProgressEntity();
            progressEntity.setQuest(quest);
            progressEntity.setTimeCreated(new Date());
            progressEntity.setKey(progress.getKey());
            progressEntity.setCurrentValue(progress.getCurrentValue());
            progressEntity.setTargetValue(progress.getTargetValue());

            progressEntities.add(progressEntity);
        }
        quest.setProgress(progressEntities);

        this.questRepository.save(quest);

        log.debug("Created quest: {}", quest);
        return quest;
    }

    @Override
    @Transactional
    public void delete(@NotNull UUID questId) {
        QuestEntity quest = this.questRepository.findById(questId).orElseThrow(EntityNotFoundException::new);

        this.questRepository.delete(quest);
        log.debug("Deleted quest with id: {}", questId);
    }

    @Override
    @Transactional
    public void update(@NotNull UUID questProfileId, @NotNull QuestProfileUpdateRequest updateRequest) {
        QuestProfileEntity questProfile = this.questProfileRepository.findById(questProfileId).orElseThrow(EntityNotFoundException::new);

        if (updateRequest.getTutorialWanted() != null) {
            questProfile.setTutorialWanted(updateRequest.getTutorialWanted());
        }
        if (updateRequest.getTutorialFinished() != null) {
            questProfile.setTutorialFinished(updateRequest.getTutorialFinished());
        }
        if (updateRequest.getStoryFinished() != null) {
            questProfile.setStoryFinished(updateRequest.getStoryFinished());
        }

        this.questProfileRepository.save(questProfile);
        log.debug("Updated quest profile with id: {} with request: {}", questProfileId, updateRequest);
    }
}
