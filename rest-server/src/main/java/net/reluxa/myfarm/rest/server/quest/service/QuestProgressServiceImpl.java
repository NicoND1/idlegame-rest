package net.reluxa.myfarm.rest.server.quest.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.quest.QuestDto;
import net.reluxa.myfarm.rest.quest.QuestCollectRequest;
import net.reluxa.myfarm.rest.quest.QuestProgressRequest;
import net.reluxa.myfarm.rest.quest.QuestProgressResponse;
import net.reluxa.myfarm.rest.response.Response;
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
public class QuestProgressServiceImpl implements QuestProgressService {
    private final QuestProgressService internalService;

    @Autowired
    public QuestProgressServiceImpl(@Qualifier("internal") QuestProgressService internalService) {
        this.internalService = internalService;
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 5,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull QuestProgressResponse<QuestDto> progress(@NotNull UUID id, @NotNull QuestProgressRequest request) {
        return this.internalService.progress(id, request);
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 5,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull QuestProgressResponse<QuestDto> collect(@NotNull UUID id, @NotNull QuestCollectRequest collectRequest) {
        return this.internalService.collect(id, collectRequest);
    }

    @Override
    @Retryable(
        retryFor = {OptimisticLockingFailureException.class},
        maxAttempts = 5,
        backoff = @Backoff(delay = 10L, multiplier = 2F, maxDelay = 250L)
    )
    public @NotNull Response<QuestDto> cancel(@NotNull UUID id) {
        return this.internalService.cancel(id);
    }
}
