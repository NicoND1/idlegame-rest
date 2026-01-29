package net.reluxa.myfarm.rest.server.actor.house.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.server.actor.house.HouseEntity;
import net.reluxa.myfarm.rest.server.actor.house.HouseRepository;
import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import net.reluxa.myfarm.rest.server.level.service.LevelHolderService;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.service.ProfileService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class HouseServiceImpl implements HouseService {
    private final HouseRepository houseRepository;
    private final ProfileService profileService;
    private final LevelHolderService levelHolderService;

    @Autowired
    public HouseServiceImpl(HouseRepository houseRepository, ProfileService profileService, LevelHolderService levelHolderService) {
        this.houseRepository = houseRepository;
        this.profileService = profileService;
        this.levelHolderService = levelHolderService;
    }

    @Override
    @CacheEvict(value = "house", key = "#result.id")
    public @NotNull HouseEntity create(@NotNull UUID profileId, @NotNull String name) {
        ProfileEntity profile = this.profileService.findById(profileId).orElseThrow(EntityNotFoundException::new);
        LevelHolderEntity levelHolder = this.levelHolderService.create();

        HouseEntity entity = new HouseEntity();
        entity.setTimeCreated(new Date());
        entity.setName(name);
        entity.setProfile(profile);
        entity.setLevelHolder(levelHolder);

        this.houseRepository.save(entity);
        log.debug("Created new house with id {}", entity.getId());
        return entity;
    }

    @Override
    public @NotNull Collection<HouseEntity> findByProfile(@NotNull UUID profileId) {
        return this.houseRepository.findByProfile_Id(profileId);
    }

    @Override
    @CachePut(value = "house", key = "#id")
    public @NotNull Optional<HouseEntity> find(@NotNull UUID id) {
        return this.houseRepository.findById(id);
    }
}
