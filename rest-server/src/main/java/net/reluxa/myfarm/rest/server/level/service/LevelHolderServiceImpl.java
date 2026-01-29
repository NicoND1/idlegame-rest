package net.reluxa.myfarm.rest.server.level.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import net.reluxa.myfarm.rest.server.level.LevelHolderRepository;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class LevelHolderServiceImpl implements LevelHolderService {
    private final LevelHolderRepository repository;

    @Autowired
    public LevelHolderServiceImpl(LevelHolderRepository repository) {
        this.repository = repository;
    }

    @Override
    @CachePut(value = "level", key = "#id")
    public @NotNull Optional<LevelHolderEntity> find(@NotNull UUID id) {
        return this.repository.findById(id);
    }

    @Override
    @CacheEvict(value = "level", key = "#result.id")
    @Transactional
    public @NotNull LevelHolderEntity create() {
        return create(null);
    }

    @Override
    @CacheEvict(value = "level", key = "#result.id")
    public @NotNull LevelHolderEntity create(@Nullable Integer level) {
        log.debug("Creating new level holder entity with level {}", level);

        LevelHolderEntity entity = new LevelHolderEntity();
        if (level != null) {
            entity.setLevel(level);
        }
        entity.setTimeCreated(new Date());
        this.repository.save(entity);

        log.debug("Created new level holder entity with ID {} and level {}", entity.getId(), level);
        return entity;
    }
}
