package net.reluxa.myfarm.rest.server.actor.employee.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.actor.employee.EmployeeAttributes;
import net.reluxa.myfarm.actor.employee.EmployeeType;
import net.reluxa.myfarm.rest.server.actor.employee.EmployeeEntity;
import net.reluxa.myfarm.rest.server.actor.employee.EmployeeRepository;
import net.reluxa.myfarm.rest.server.level.LevelHolderEntity;
import net.reluxa.myfarm.rest.server.level.service.LevelHolderService;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.service.ProfileService;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntity;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final ProfileService profileService;
    private final LevelHolderService levelHolderService;
    private final ResourceContainerService resourceContainerService;

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepository, ProfileService profileService, LevelHolderService levelHolderService, ResourceContainerService resourceContainerService) {
        this.employeeRepository = employeeRepository;
        this.profileService = profileService;
        this.levelHolderService = levelHolderService;
        this.resourceContainerService = resourceContainerService;
    }

    @Override
    @CacheEvict(value = "employee", key = "#result.id")
    @Transactional
    public @NotNull EmployeeEntity create(@NotNull UUID profileId, @NotNull String name, @NotNull EmployeeType type, @NotNull EmployeeAttributes attributes) {
        log.debug("Creating new employee for profile {}", profileId);

        ProfileEntity profile = this.profileService.findById(profileId).orElseThrow(EntityNotFoundException::new);
        LevelHolderEntity levelHolder = this.levelHolderService.create();
        ResourceContainerEntity storage = this.resourceContainerService.create();

        EmployeeEntity entity = new EmployeeEntity();
        entity.setTimeCreated(new Date());
        entity.setName(name);
        entity.setType(type);
        entity.setProfile(profile);
        entity.setLevelHolder(levelHolder);
        entity.setStorage(storage);

        this.employeeRepository.save(entity);
        log.debug("Created new employee with id {}", entity.getId());
        return entity;
    }

    @Override
    public @NotNull Collection<EmployeeEntity> findByProfile(@NotNull UUID profileId) {
        return this.employeeRepository.findByProfile_Id(profileId);
    }

    @Override
    @CachePut(value = "employee", key = "#id")
    public @NotNull Optional<EmployeeEntity> find(@NotNull UUID id) {
        return this.employeeRepository.findById(id);
    }
}
