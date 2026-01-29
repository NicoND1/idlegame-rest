package net.reluxa.myfarm.rest.server.contest.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.contest.Contest;
import net.reluxa.myfarm.contest.ContestStake;
import net.reluxa.myfarm.rest.contest.ContestAlreadyExistsException;
import net.reluxa.myfarm.rest.server.contest.ContestEntity;
import net.reluxa.myfarm.rest.server.contest.ContestRepository;
import net.reluxa.myfarm.rest.server.contest.ContestStakeEntity;
import net.reluxa.myfarm.rest.server.resource.service.ResourceStakeService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ContestManageServiceImpl implements ContestManageService {
    private final ContestService service;
    private final ContestRepository repository;
    private final ContestantService contestantService;
    private final ResourceStakeService resourceStakeService;

    @Autowired
    public ContestManageServiceImpl(ContestService service, ContestRepository repository, ContestantService contestantService, ResourceStakeService resourceStakeService) {
        this.service = service;
        this.repository = repository;
        this.contestantService = contestantService;
        this.resourceStakeService = resourceStakeService;
    }

    @Override
    public @NotNull Contest create(@NotNull Date timeToEnd, @NotNull ContestStake stake) {
        if (this.service.getActiveContest().isPresent()) {
            throw new ContestAlreadyExistsException();
        }

        ContestEntity contest = new ContestEntity();
        contest.setState(Contest.State.PREPARATION);
        contest.setTimeCreated(new Date());
        contest.setTimeToStart(new Date());
        contest.setTimeToEnd(timeToEnd);
        contest.setStake(createStake(stake));

        this.repository.save(contest);
        this.contestantService.invalidateAll();
        return contest;
    }

    private @NotNull ContestStakeEntity createStake(@NotNull ContestStake stake) {
        ContestStakeEntity stakeEntity = new ContestStakeEntity();
        stakeEntity.setName(stake.getName());
        stakeEntity.setResourceStake(this.resourceStakeService.create(stake.getResourceStake()));
        return stakeEntity;
    }
}
