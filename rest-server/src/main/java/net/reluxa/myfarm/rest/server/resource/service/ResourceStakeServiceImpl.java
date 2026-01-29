package net.reluxa.myfarm.rest.server.resource.service;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.resource.ResourceAmount;
import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.rest.server.resource.ResourceEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeItemEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ResourceStakeServiceImpl implements ResourceStakeService {
    private final ResourceStakeRepository resourceStakeRepository;
    private final ResourceService resourceService;

    @Autowired
    public ResourceStakeServiceImpl(ResourceStakeRepository resourceStakeRepository, ResourceService resourceService) {
        this.resourceStakeRepository = resourceStakeRepository;
        this.resourceService = resourceService;
    }

    @Override
    public @NotNull ResourceStakeEntity create(@NotNull ResourceStake stake) {
        log.debug("Creating new resource stake with {} input and {} output items", stake.getInput().size(), stake.getOutput().size());

        ResourceStakeEntity entity = new ResourceStakeEntity();
        entity.setTimeCreated(new Date());

        List<ResourceStakeItemEntity> items = new ArrayList<>();
        for (ResourceAmount input : stake.getInput()) {
            ResourceStakeItemEntity item = createItem(entity, input, ResourceStakeItemEntity.Destination.INPUT);
            items.add(item);
        }

        for (ResourceAmount output : stake.getOutput()) {
            ResourceStakeItemEntity item = createItem(entity, output, ResourceStakeItemEntity.Destination.OUTPUT);
            items.add(item);
        }

        entity.setItems(items);

        this.resourceStakeRepository.save(entity);
        log.debug("Created new resource stake with id {}", entity.getId());
        return entity;
    }

    @Override
    @Cacheable(cacheNames = "emptyStake", cacheManager = "localCache")
    public @NotNull ResourceStakeEntity empty() {
        return this.resourceStakeRepository.findFirstByItemsIsEmpty().orElseGet(() -> {
            ResourceStakeEntity emptyEntity = new ResourceStakeEntity();
            emptyEntity.setTimeCreated(new Date());
            return this.resourceStakeRepository.save(emptyEntity);
        });
    }

    private @NotNull ResourceStakeItemEntity createItem(@NotNull ResourceStakeEntity stake, @NotNull ResourceAmount resourceAmount, @NotNull ResourceStakeItemEntity.Destination destination) {
        ResourceEntity resourceEntity = this.resourceService.find(resourceAmount.getResource());

        ResourceStakeItemEntity item = new ResourceStakeItemEntity();
        item.setStake(stake);
        item.setDestination(destination);
        item.setResource(resourceEntity);
        item.setAmount(resourceAmount.getAmount());
        return item;
    }
}
