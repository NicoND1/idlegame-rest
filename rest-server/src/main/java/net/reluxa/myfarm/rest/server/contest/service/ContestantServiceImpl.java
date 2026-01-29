package net.reluxa.myfarm.rest.server.contest.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.server.contest.ContestantRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ContestantServiceImpl implements ContestantService {
    private final ContestantRepository contestantRepository;

    @Autowired
    public ContestantServiceImpl(ContestantRepository contestantRepository) {
        this.contestantRepository = contestantRepository;
    }

    @Override
    public void addScore(@NotNull UUID player, double score) {
        this.contestantRepository.addScore(player, score);
        log.debug("Added score {} for player {}", score, player);
    }

    @Override
    public void invalidateAll() {
        this.contestantRepository.invalidateAll();
        log.debug("Invalidated all contestants");
    }

    @Override
    public @NotNull Optional<Long> getPlacement(@NotNull UUID player) {
        return this.contestantRepository.getPlacement(player);
    }
}
