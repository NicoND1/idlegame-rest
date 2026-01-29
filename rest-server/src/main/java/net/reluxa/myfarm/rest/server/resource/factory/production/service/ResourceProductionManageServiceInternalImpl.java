package net.reluxa.myfarm.rest.server.resource.factory.production.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.resource.factory.production.ResourceProductionAlreadyCollectedException;
import net.reluxa.myfarm.rest.resource.factory.production.ResourceProductionAlreadyFinishedException;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionEntity;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionRepository;
import net.reluxa.myfarm.rest.server.resource.service.ResourceStakeService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Qualifier("internal")
@Service
@Log4j2
public class ResourceProductionManageServiceInternalImpl implements ResourceProductionManageService {
    private final ResourceProductionService resourceProductionService;
    private final ResourceProductionRepository resourceProductionRepository;
    private final ResourceStakeService resourceStakeService;

    @Autowired
    public ResourceProductionManageServiceInternalImpl(ResourceProductionService resourceProductionService, ResourceProductionRepository resourceProductionRepository, ResourceStakeService resourceStakeService) {
        this.resourceProductionService = resourceProductionService;
        this.resourceProductionRepository = resourceProductionRepository;
        this.resourceStakeService = resourceStakeService;
    }

    @Override
    @CachePut(value = "resourceProduction", key = "#productionId")
    @Transactional
    public @NotNull ResourceProductionEntity setDuration(@NotNull UUID productionId, long newDuration) {
        log.debug("Setting duration of production {} to {}", productionId, newDuration);

        ResourceProductionEntity productionEntity = this.resourceProductionService.find(productionId).orElseThrow(EntityNotFoundException::new);
        productionEntity.setDuration(newDuration);

        this.resourceProductionRepository.save(productionEntity);
        log.debug("Set duration of production {} to {}", productionId, newDuration);
        return productionEntity;
    }

    @Override
    @Caching(evict = {
        @CacheEvict(value = "resourceProduction", key = "#productionId"),
        @CacheEvict(value = "resourceFactory", key = "#result.id")
    })
    @Transactional
    public @NotNull ResourceProductionEntity collect(@NotNull UUID productionId) {
        log.debug("Collecting production {}", productionId);

        ResourceProductionEntity productionEntity = this.resourceProductionService.find(productionId).orElseThrow(EntityNotFoundException::new);
        if (productionEntity.isCollected()) {
            log.debug("Production {} already collected", productionId);
            throw new ResourceProductionAlreadyCollectedException(productionId);
        }

        productionEntity.setCollected(true);

        this.resourceProductionRepository.save(productionEntity);
        log.debug("Collected production {}", productionId);
        return productionEntity;
    }

    @Override
    @CachePut(value = "resourceProduction", key = "#productionId")
    @Transactional
    public @NotNull ResourceProductionEntity setRunning(@NotNull UUID productionId, boolean running) {
        log.debug("Setting running of production {} to {}", productionId, running);

        ResourceProductionEntity productionEntity = this.resourceProductionService.find(productionId).orElseThrow(EntityNotFoundException::new);
        productionEntity.setRunning(running);

        this.resourceProductionRepository.save(productionEntity);
        log.debug("Set running of production {} to {}", productionId, running);
        return productionEntity;
    }

    @Override
    @CachePut(value = "resourceProduction", key = "#productionId")
    @Transactional
    public @NotNull ResourceProductionEntity finish(@NotNull UUID productionId) {
        log.debug("Finishing production {}", productionId);

        ResourceProductionEntity productionEntity = this.resourceProductionService.find(productionId).orElseThrow(EntityNotFoundException::new);
        if (productionEntity.isFinished()) {
            log.debug("Production {} already finished", productionId);
            throw new ResourceProductionAlreadyFinishedException(productionId);
        }

        productionEntity.setFinished(true);
        productionEntity.setRunning(false);

        this.resourceProductionRepository.save(productionEntity);
        log.debug("Finished production {}", productionId);
        return productionEntity;
    }

    @Override
    @CachePut(value = "resourceProduction", key = "#productionId")
    public @NotNull ResourceProductionEntity spoil(@NotNull UUID productionId) {
        log.debug("Spoiling production {}", productionId);

        ResourceProductionEntity productionEntity = this.resourceProductionService.find(productionId).orElseThrow(EntityNotFoundException::new);
        if (productionEntity.isSpoiled()) {
            log.debug("Production {} already spoiled", productionId);
            throw new ResourceProductionAlreadyFinishedException(productionId);
        }

        productionEntity.setSpoiled(true);

        this.resourceProductionRepository.save(productionEntity);
        log.debug("Spoiled production {}", productionId);
        return productionEntity;
    }
}
