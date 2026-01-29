package net.reluxa.myfarm.rest.server.contest.service;

import net.reluxa.myfarm.rest.server.contest.ContestEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * @author Nico_ND1
 */
public interface ContestService {
    @NotNull Optional<ContestEntity> getActiveContest();
}
