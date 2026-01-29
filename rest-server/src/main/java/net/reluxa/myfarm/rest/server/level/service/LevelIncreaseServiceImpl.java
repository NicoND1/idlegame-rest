package net.reluxa.myfarm.rest.server.level.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import net.reluxa.myfarm.rest.server.level.LevelHolderRepository;
import net.reluxa.myfarm.rest.server.level.LevelIncreaseEntity;
import net.reluxa.myfarm.rest.server.level.LevelIncreaseRepository;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class LevelIncreaseServiceImpl implements LevelIncreaseService {
    // TODO: adding to caching sync problem from ProfileEntity; call holder service here and it publishes it? Like we only call the increase id there and they resolve it themselves?
    private final LevelHolderService levelHolderService;
    private final LevelHolderRepository levelHolderRepository;
    private final LevelIncreaseRepository levelIncreaseRepository;

    @Autowired
    public LevelIncreaseServiceImpl(LevelHolderService levelHolderService, LevelHolderRepository levelHolderRepository, LevelIncreaseRepository levelIncreaseRepository) {
        this.levelHolderService = levelHolderService;
        this.levelHolderRepository = levelHolderRepository;
        this.levelIncreaseRepository = levelIncreaseRepository;
    }

    @Override
    @CacheEvict(value = "level", key = "#holderId")
    @Transactional
    public @NotNull LevelHolderEntity startIncrease(@NotNull UUID holderId, @Nullable Long duration) {
        log.debug("Starting level increase for holder ID {}", holderId);

        LevelHolderEntity levelHolderEntity = this.levelHolderService.find(holderId).orElseThrow(EntityNotFoundException::new);
        if (duration != null) {
            createIncrease(levelHolderEntity, duration);
        } else {
            directlyIncrease(levelHolderEntity);
        }
        return levelHolderEntity;
    }

    private void createIncrease(@NotNull LevelHolderEntity levelHolderEntity, long duration) {
        log.debug("Creating new level increase entity for holder ID {}", levelHolderEntity.getId());

        LevelIncreaseEntity increaseEntity = new LevelIncreaseEntity();
        increaseEntity.setTimeCreated(new Date());
        increaseEntity.setInitialDuration(duration);
        increaseEntity.setRunning(true);
        levelHolderEntity.setIncrease(increaseEntity);

        this.levelHolderRepository.save(levelHolderEntity);
    }

    private void directlyIncrease(@NotNull LevelHolderEntity levelHolderEntity) {
        log.debug("Directly increasing level for holder ID {}", levelHolderEntity.getId());

        levelHolderEntity.setIncrease(null);
        levelHolderEntity.setLevel(levelHolderEntity.getLevel() + 1);
        levelHolderEntity.setExperience(0.0D);

        this.levelHolderRepository.save(levelHolderEntity);
    }

    @Override
    public @NotNull LevelHolderEntity setIncreaseDuration(@NotNull UUID holderId, long duration) {
        log.debug("Setting level increase duration for holder ID {} to {}", holderId, duration);

        LevelHolderEntity levelHolderEntity = this.levelHolderService.find(holderId).orElseThrow(EntityNotFoundException::new);
        LevelIncreaseEntity increase = levelHolderEntity.getIncrease();
        if (increase == null) {
            log.debug("No level increase found for holder ID {}", holderId);
            throw new EntityNotFoundException();
        }

        increase.setDuration(duration);
        this.levelHolderRepository.save(levelHolderEntity);
        log.debug("Set level increase duration for holder ID {} to {}", holderId, duration);
        return levelHolderEntity;
    }

    @Override
    @CacheEvict(value = "level", key = "#holderId")
    @Transactional
    public @NotNull LevelHolderEntity setIncreaseRunStatus(@NotNull UUID holderId, boolean running) {
        log.debug("Setting level increase run status for holder ID {} to {}", holderId, running);

        LevelHolderEntity levelHolderEntity = this.levelHolderService.find(holderId).orElseThrow(EntityNotFoundException::new);
        LevelIncreaseEntity increase = levelHolderEntity.getIncrease();
        if (increase == null) {
            log.debug("No level increase found for holder ID {}", holderId);
            throw new EntityNotFoundException();
        }

        boolean currentlyRunning = increase.isRunning();
        if (currentlyRunning != running) {
            increase.setRunning(running);

            this.levelHolderRepository.save(levelHolderEntity);
            log.debug("Set level increase run status for holder ID {} to {}", holderId, running);
        } else {
            log.debug("Level increase run status for holder ID {} is already {}", holderId, running);
        }

        return levelHolderEntity;
    }

    @Override
    @CacheEvict(value = "level", key = "#holderId")
    @Transactional
    public @NotNull LevelHolderEntity finishIncrease(@NotNull UUID holderId) {
        log.debug("Finishing level increase for holder ID {}", holderId);

        LevelHolderEntity levelHolderEntity = this.levelHolderService.find(holderId).orElseThrow(EntityNotFoundException::new);
        LevelIncreaseEntity increase = levelHolderEntity.getIncrease();

        if (increase == null) {
            log.debug("No level increase found for holder ID {}", holderId);
            throw new EntityNotFoundException();
        }

        levelHolderEntity.setLevel(levelHolderEntity.getLevel() + 1);
        levelHolderEntity.setIncrease(null);
        this.levelIncreaseRepository.delete(increase);
        this.levelHolderRepository.save(levelHolderEntity);

        return levelHolderEntity;
    }

    @Override
    public @NotNull LevelHolderEntity setExperience(@NotNull UUID holderId, double experience, @Nullable Integer level, @Nullable Integer levelIncreases) {
        log.debug("Setting experience for level holder {} to {}", holderId, experience);

        LevelHolderEntity levelHolderEntity = this.levelHolderService.find(holderId).orElseThrow(EntityNotFoundException::new);
        levelHolderEntity.setExperience(experience);

        if (level != null) {
            levelHolderEntity.setLevel(level);
            log.debug("Also setting level for level holder {} to {}", holderId, level);
        } else if (levelIncreases != null) {
            levelHolderEntity.setLevel(levelHolderEntity.getLevel() + levelIncreases);
            log.debug("Also increasing level for level holder {} to {}", holderId, levelHolderEntity.getLevel());
        }

        this.levelHolderRepository.save(levelHolderEntity);

        return levelHolderEntity;
    }
}
