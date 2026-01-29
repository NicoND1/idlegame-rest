package net.reluxa.myfarm.rest.server.quest.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.quest.QuestCreateRequest;
import net.reluxa.myfarm.rest.quest.QuestProfileUpdateRequest;
import net.reluxa.myfarm.rest.server.quest.QuestEntity;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Primary
@Log4j2
public class QuestServiceImpl implements QuestService {
    private final QuestService internalService;

    @Autowired
    public QuestServiceImpl(@Qualifier("internal") QuestService internalService) {
        this.internalService = internalService;
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 10,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull QuestEntity create(@NotNull UUID profileId, @NotNull QuestCreateRequest request) {
        return this.internalService.create(profileId, request);
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 50,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public void delete(@NotNull UUID questId) {
        this.internalService.delete(questId);
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 5,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public void update(@NotNull UUID questProfileId, @NotNull QuestProfileUpdateRequest updateRequest) {
        this.internalService.update(questProfileId, updateRequest);
    }
}
