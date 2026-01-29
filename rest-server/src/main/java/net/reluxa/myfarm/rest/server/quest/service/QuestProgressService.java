package net.reluxa.myfarm.rest.server.quest.service;

import net.reluxa.myfarm.quest.QuestDto;
import net.reluxa.myfarm.rest.quest.QuestCollectRequest;
import net.reluxa.myfarm.rest.quest.QuestProgressRequest;
import net.reluxa.myfarm.rest.quest.QuestProgressResponse;
import net.reluxa.myfarm.rest.response.Response;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface QuestProgressService {
    @NotNull QuestProgressResponse<QuestDto> progress(@NotNull UUID id, @NotNull QuestProgressRequest request);

    @NotNull QuestProgressResponse<QuestDto> collect(@NotNull UUID id, @NotNull QuestCollectRequest request);

    @NotNull Response<QuestDto> cancel(@NotNull UUID id);
}
