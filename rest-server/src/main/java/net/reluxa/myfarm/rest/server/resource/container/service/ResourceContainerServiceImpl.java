package net.reluxa.myfarm.rest.server.resource.container.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.resource.ResourceAmount;
import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntity;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntryEntity;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerRepository;
import net.reluxa.myfarm.rest.server.resource.service.ResourceService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ResourceContainerServiceImpl implements ResourceContainerService {
    private final ResourceContainerRepository resourceContainerRepository;
    private final ResourceService resourceService;

    @Autowired
    public ResourceContainerServiceImpl(ResourceContainerRepository resourceContainerRepository, ResourceService resourceService) {
        this.resourceContainerRepository = resourceContainerRepository;
        this.resourceService = resourceService;
    }

    @Override
    @CacheEvict(value = "resourceContainer", key = "#result.id")
    public @NotNull ResourceContainerEntity create() {
        log.debug("Creating new resource container");

        ResourceContainerEntity entity = new ResourceContainerEntity();
        entity.setTimeCreated(new Date());
        entity.setEntries(List.of());

        this.resourceContainerRepository.save(entity);

        log.debug("Created new resource container with id {}", entity.getId());
        return entity;
    }

    @Override
    public @NotNull ResourceContainerEntity create(@NotNull ResourceStake defaultStake) {
        log.debug("Creating new resource container with default stake");

        ResourceContainerEntity entity = new ResourceContainerEntity();
        entity.setTimeCreated(new Date());
        this.resourceContainerRepository.save(entity);

        List<ResourceContainerEntryEntity> entries = new ArrayList<>();
        for (ResourceAmount resourceAmount : defaultStake.getOutput()) {
            ResourceContainerEntryEntity entry = new ResourceContainerEntryEntity();
            entry.setContainer(entity);
            entry.setResource(this.resourceService.find(resourceAmount.getResource()));
            entry.setAmount(resourceAmount.getAmount());
            entry.setTimeCreated(new Date());

            entries.add(entry);
        }

        entity.setEntries(entries);

        this.resourceContainerRepository.save(entity);

        log.debug("Created new resource container with id {} and default stake", entity.getId());
        return entity;
    }

    @Override
    //@CachePut(value = "resourceContainer", key = "#id")
    public @NotNull Optional<ResourceContainerEntity> find(@NotNull UUID id) {
        return this.resourceContainerRepository.findById(id);
    }

    @Override
    @CacheEvict(value = "resourceContainer", key = "#id")
    public void evictCache(@NotNull UUID id) {
    }
}
