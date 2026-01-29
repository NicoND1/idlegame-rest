package net.reluxa.myfarm.rest.server.contest.service;

import net.reluxa.myfarm.contest.Contest;
import net.reluxa.myfarm.contest.ContestStake;
import org.jetbrains.annotations.NotNull;

import java.util.Date;

/**
 * @author Nico_ND1
 */
public interface ContestManageService {
    @NotNull Contest create(@NotNull Date timeToEnd, @NotNull ContestStake stake);
}
