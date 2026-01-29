package net.reluxa.myfarm.rest.server.resource.container.rank.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.server.resource.container.rank.ResourceContainerRankEntity;
import net.reluxa.myfarm.rest.server.resource.container.rank.ResourceContainerRankRepository;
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
public class ResourceContainerRankServiceImpl implements ResourceContainerRankService {
    private final ResourceContainerRankRepository repository;
    private final ResourceContainerRankUpdateService updateService;

    @Autowired
    public ResourceContainerRankServiceImpl(ResourceContainerRankRepository repository, ResourceContainerRankUpdateService updateService) {
        this.repository = repository;
        this.updateService = updateService;
    }

    @Override
    public @NotNull Optional<ResourceContainerRankEntity> find(@NotNull UUID resourceContainerId, @NotNull UUID resourceId) {
        Optional<ResourceContainerRankEntity> optionalRankEntity = this.repository.findByResourceContainerIdAndResourceId(resourceContainerId, resourceId);
        log.debug("Finding ResourceContainerRankEntity for resourceContainerId {} and resourceId {}: found={}",
            resourceContainerId, resourceId, optionalRankEntity.isPresent());
        if (optionalRankEntity.isEmpty() || optionalRankEntity.get().requiresUpdate()) {
            log.debug("ResourceContainerRankEntity not found or requires update. Triggering update for resourceContainerId {}.", resourceContainerId);
            this.updateService.update(resourceContainerId);

            optionalRankEntity = this.repository.findByResourceContainerIdAndResourceId(resourceContainerId, resourceId);
        }

        return optionalRankEntity;
    }
}
