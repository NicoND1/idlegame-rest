package net.reluxa.myfarm.rest.server.quest.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.quest.QuestDto;
import net.reluxa.myfarm.quest.QuestStatus;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.quest.QuestCollectRequest;
import net.reluxa.myfarm.rest.quest.QuestProgressRequest;
import net.reluxa.myfarm.rest.quest.QuestProgressResponse;
import net.reluxa.myfarm.rest.quest.QuestProgressResponseDto;
import net.reluxa.myfarm.rest.response.Response;
import net.reluxa.myfarm.rest.response.ResponseDto;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.quest.QuestEntity;
import net.reluxa.myfarm.rest.server.quest.QuestProfileEntity;
import net.reluxa.myfarm.rest.server.quest.QuestProgressEntity;
import net.reluxa.myfarm.rest.server.quest.QuestRepository;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntity;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerEntryService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.BiConsumer;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
@Qualifier("internal")
public class QuestProgressServiceInternalImpl implements QuestProgressService {
    private final QuestFindService findService;
    private final QuestRepository repository;
    private final ResourceContainerEntryService containerEntryService;

    @Autowired
    public QuestProgressServiceInternalImpl(QuestFindService findService, QuestRepository repository, ResourceContainerEntryService containerEntryService) {
        this.findService = findService;
        this.repository = repository;
        this.containerEntryService = containerEntryService;
    }

    @Override
    @Transactional
    public @NotNull QuestProgressResponse<QuestDto> progress(@NotNull UUID id, @NotNull QuestProgressRequest request) {
        QuestEntity quest = this.findService.find(id).orElseThrow(EntityNotFoundException::new);

        Map<String, Double> progressIncreaseValues = request.getProgressIncreaseValues();
        modifyProgress(quest, progressIncreaseValues, (progressEntity, value) -> {
            progressEntity.setCurrentValue(progressEntity.getCurrentValue() + value);
        });

        Map<String, Double> progressSetValues = request.getProgressSetValues();
        modifyProgress(quest, progressSetValues, QuestProgressEntity::setCurrentValue);

        if (quest.isCompleted()) {
            if (request.isAutomaticCollect()) {
                return internalCollect(quest, request.isAutomaticDeleteOnComplete(), null);
            } else {
                quest.setStatus(QuestStatus.COMPLETED);
            }
        }

        this.repository.save(quest);
        return QuestProgressResponseDto.of(QuestDto.of(quest), quest.isCompleted(), List.of());
    }

    @Override
    @Transactional
    public @NotNull QuestProgressResponse<QuestDto> collect(@NotNull UUID id, @NotNull QuestCollectRequest request) {
        log.info("Collecting quest {} with request {}.", id, request);
        QuestEntity quest = this.findService.find(id).orElseThrow(EntityNotFoundException::new);
        if (quest.getStatus() == QuestStatus.COLLECTED) {
            log.info("Quest {} has already been collected.", id);
            throw new ResponseStatusException(HttpStatus.EXPECTATION_FAILED);
        }

        ResourceContainerTransfer resourceTransfer = null;
        if (request.getRequiredStake() != null && request.getRequiredStakeContainerId() != null) {
            log.info("Transferring required stake for quest {} from container {}.", id, request.getRequiredStakeContainerId());
            resourceTransfer = this.containerEntryService.transfer(request.getRequiredStakeContainerId(), ResourceStakeServer.of(request.getRequiredStake()), true);
            log.info("Transferred required stake for quest {}: {}.", id, resourceTransfer);
        }

        log.info("Collecting quest {}.", id);
        return internalCollect(quest, request.isDelete(), resourceTransfer);
    }

    @Override
    public @NotNull Response<QuestDto> cancel(@NotNull UUID id) {
        QuestEntity quest = this.findService.find(id).orElseThrow(EntityNotFoundException::new);
        if (quest.getStatus() == QuestStatus.CANCELLED) {
            throw new ResponseStatusException(HttpStatus.EXPECTATION_FAILED);
        }

        quest.setStatus(QuestStatus.CANCELLED);
        this.repository.save(quest);
        return new ResponseDto<>(QuestDto.of(quest));
    }

    private @NotNull QuestProgressResponse<QuestDto> internalCollect(@NotNull QuestEntity quest, boolean delete, @Nullable ResourceContainerTransfer resourceTransfer) {
        log.info("Internal collecting quest {} (delete={})).", quest.getId(), delete);
        QuestProfileEntity questProfile = quest.getQuestProfile();
        ProfileEntity profile = questProfile.getProfile();
        ResourceContainerEntity storage = profile.getStorage();
        assert storage.getId() != null;

        log.info("Preparing stake transfer for quest {} to profile {} storage {}.", quest.getId(), profile.getId(), storage.getId());

        ResourceStakeServer stake = ResourceStakeServer.of(ResourceStakeDto.ofOutput(quest.getStake()));
        List<ResourceContainerTransfer> transfers = new ArrayList<>();
        if (resourceTransfer != null) {
            transfers.add(resourceTransfer);
        }

        if (!stake.isEmpty()) {
            ResourceContainerTransfer transfer = this.containerEntryService.transfer(storage.getId(), stake, false);
            transfers.add(transfer);
        }

        quest.setStatus(QuestStatus.COLLECTED);
        if (delete) {
            this.repository.delete(quest);
            return QuestProgressResponseDto.of(null, true, transfers);
        } else {
            this.repository.save(quest);
            return QuestProgressResponseDto.of(QuestDto.of(quest), true, transfers);
        }
    }

    private void modifyProgress(@NotNull QuestEntity quest, @NotNull Map<String, Double> valuesMap, @NotNull BiConsumer<QuestProgressEntity, Double> consumer) {
        loop:
        for (Map.Entry<String, Double> entry : valuesMap.entrySet()) {
            String key = entry.getKey();
            Double value = entry.getValue();

            for (QuestProgressEntity progressEntity : quest.getProgressEntities()) {
                if (!progressEntity.getKey().equals(key)) continue;

                consumer.accept(progressEntity, value);
                continue loop;
            }

            log.warn("Quest {} does not have a progress with key '{}', skipping.", quest.getId(), key);
        }
    }
}
