package net.reluxa.myfarm.rest.server.contest.service;

import net.reluxa.myfarm.rest.server.contest.ContestEntity;
import net.reluxa.myfarm.rest.server.contest.ContestRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * @author Nico_ND1
 */
@Service
public class ContestServiceImpl implements ContestService {
    private final ContestRepository contestRepository;

    @Autowired
    public ContestServiceImpl(ContestRepository contestRepository) {
        this.contestRepository = contestRepository;
    }

    @Override
    @Cacheable(value = "activeContest")
    public @NotNull Optional<ContestEntity> getActiveContest() {
        return this.contestRepository.findActive();
    }
}
