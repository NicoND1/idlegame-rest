package net.reluxa.myfarm.rest.server.contest.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.contest.Contest;
import net.reluxa.myfarm.rest.contest.ContestNotActiveException;
import net.reluxa.myfarm.rest.server.contest.ContestEntity;
import net.reluxa.myfarm.rest.server.contest.ContestRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ContestLifeCycleServiceImpl implements ContestLifeCycleService {
    private final ContestService service;
    private final ContestRepository repository;

    @Autowired
    public ContestLifeCycleServiceImpl(ContestService service, ContestRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    @CacheEvict("activeContest")
    public boolean testContestStart() {
        ContestEntity contest = this.service.getActiveContest().orElseThrow(() -> new ContestNotActiveException());
        if (contest.getState() != Contest.State.PREPARATION) {
            throw new ResponseStatusException(HttpStatus.PRECONDITION_FAILED, "Contest is not in preparation state, but in " + contest.getState());
        }

        if (shouldContinue(contest.getTimeToStart())) {
            log.debug("Starting contest {}", contest.getId());

            contest.setState(Contest.State.ONGOING);
            this.repository.save(contest);
            return true;
        }
        return false;
    }

    @Override
    @CacheEvict("activeContest")
    public boolean testContestFinish() {
        ContestEntity contest = this.service.getActiveContest().orElseThrow(() -> new ContestNotActiveException());
        if (contest.getState() == Contest.State.FINISHED) {
            throw new ResponseStatusException(HttpStatus.NOT_MODIFIED);
        } else if (contest.getState() != Contest.State.ONGOING) {
            throw new ResponseStatusException(HttpStatus.PRECONDITION_FAILED, "Contest is not ongoing");
        }

        if (shouldContinue(contest.getTimeToEnd())) {
            log.debug("Finishing contest {}", contest.getId());

            contest.setState(Contest.State.FINISHED);
            this.repository.save(contest);
            // TODO: payout all
            // TODO: notify packet clients
            return true;
        }
        return false;
    }

    private boolean shouldContinue(@NotNull Date targetDate) {
        Date now = new Date();
        return now.after(targetDate);
    }
}
