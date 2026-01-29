package net.reluxa.myfarm.rest.server.resource.factory.production.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.position.Position;
import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.rest.resource.factory.production.CreateResourceProductionBulkRequest;
import net.reluxa.myfarm.rest.server.position.PositionEntity;
import net.reluxa.myfarm.rest.server.position.PositionRepository;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeEntity;
import net.reluxa.myfarm.rest.server.resource.factory.ResourceFactoryEntity;
import net.reluxa.myfarm.rest.server.resource.factory.ResourceFactoryRepository;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionEntity;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionRepository;
import net.reluxa.myfarm.rest.server.resource.service.ResourceStakeService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ResourceProductionInternalCreateServiceImpl implements ResourceProductionInternalCreateService {
    private final ResourceFactoryRepository resourceFactoryRepository;
    private final ResourceProductionRepository resourceProductionRepository;
    private final ResourceStakeService resourceStakeService;
    private final PositionRepository positionRepository;

    @Autowired
    public ResourceProductionInternalCreateServiceImpl(ResourceFactoryRepository resourceFactoryRepository, ResourceProductionRepository resourceProductionRepository, ResourceStakeService resourceStakeService, PositionRepository positionRepository) {
        this.resourceFactoryRepository = resourceFactoryRepository;
        this.resourceProductionRepository = resourceProductionRepository;
        this.resourceStakeService = resourceStakeService;
        this.positionRepository = positionRepository;
    }

    @Override
    /*@Caching(evict = {
        @CacheEvict(value = "resourceProduction", key = "#result.id"),
        @CacheEvict(value = "resourceFactory", key = "#result.factory.id"),
    })*/
    @Transactional
    public @NotNull ResourceProductionEntity create(
        @NotNull UUID factoryId,
        @NotNull String name,
        @NotNull String producerName,
        @Nullable Double expReward,
        @Nullable Long duration,
        @NotNull ResourceStake stake,
        @NotNull Position position
    ) {
        log.debug("Creating new resource production for factory {} named {} from producer {}", factoryId, name, producerName);

        boolean isOccupied = this.resourceProductionRepository.existsRunningAt(factoryId, position.getX(), position.getY(), position.getZ());
        boolean runningByDefault = !isOccupied;

        ResourceFactoryEntity resourceFactoryEntity = this.resourceFactoryRepository.getReferenceById(factoryId);

        ResourceStakeEntity resourceStakeEntity = this.resourceStakeService.create(stake);

        PositionEntity positionEntity = new PositionEntity(position);
        this.positionRepository.save(positionEntity);

        ResourceProductionEntity resourceProductionEntity = new ResourceProductionEntity();
        Date timeCreated = new Date();
        resourceProductionEntity.setTimeCreated(timeCreated);
        resourceProductionEntity.setName(name);
        resourceProductionEntity.setProducerName(producerName);
        resourceProductionEntity.setExpReward(expReward);
        resourceProductionEntity.setFactory(resourceFactoryEntity);
        resourceProductionEntity.setStake(resourceStakeEntity);
        resourceProductionEntity.setPosition(positionEntity);
        setDuration(resourceProductionEntity, duration, runningByDefault);

        this.resourceProductionRepository.save(resourceProductionEntity);
        return resourceProductionEntity;
    }

    @Override
    public @NotNull List<ResourceProductionEntity> createBulk(@NotNull UUID factoryId, @NotNull String name, @NotNull String producerName, @NotNull List<CreateResourceProductionBulkRequest.BulkEntry> entries) {
        log.debug("Creating new resource productions for factory {} named {} from producer {}", factoryId, name, producerName);

        ResourceFactoryEntity resourceFactoryEntity = this.resourceFactoryRepository.getReferenceById(factoryId);

        List<ResourceProductionEntity> createdProductions = new ArrayList<>();
        for (CreateResourceProductionBulkRequest.BulkEntry entry : entries) {
            boolean runningByDefault = isRunningByDefault(entry.getPosition(), resourceFactoryEntity);

            ResourceStakeEntity resourceStakeEntity = this.resourceStakeService.create(entry.getStake());

            PositionEntity positionEntity = new PositionEntity(entry.getPosition());
            this.positionRepository.save(positionEntity);

            ResourceProductionEntity resourceProductionEntity = new ResourceProductionEntity();
            Date timeCreated = new Date();
            resourceProductionEntity.setTimeCreated(timeCreated);
            resourceProductionEntity.setName(name);
            resourceProductionEntity.setProducerName(producerName);
            resourceProductionEntity.setExpReward(entry.getExpReward());
            resourceProductionEntity.setFactory(resourceFactoryEntity);
            resourceProductionEntity.setStake(resourceStakeEntity);
            resourceProductionEntity.setPosition(positionEntity);
            setDuration(resourceProductionEntity, entry.getDuration(), runningByDefault);

            // resourceFactoryEntity.addProduction(resourceProductionEntity);

            createdProductions.add(resourceProductionEntity);
        }

        this.resourceProductionRepository.saveAll(createdProductions);
        log.debug("Created {} new resource productions", createdProductions.size());
        return createdProductions;
    }

    private boolean isRunningByDefault(@NotNull Position position, @NotNull ResourceFactoryEntity resourceFactoryEntity) {
        return !this.resourceProductionRepository.existsRunningAt(resourceFactoryEntity.getId(), position.getX(), position.getY(), position.getZ());
    }

    private void setDuration(@NotNull ResourceProductionEntity productionEntity, @Nullable Long duration, boolean runningByDefault) {
        if (duration != null) {
            productionEntity.setInitialDuration(duration);

            if (runningByDefault) {
                productionEntity.setRunning(true);
            }
        } else {
            productionEntity.setFinished(true);
        }
    }
}
