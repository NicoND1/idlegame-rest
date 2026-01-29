package net.reluxa.myfarm.rest.server.resource.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.resource.Resource;
import net.reluxa.myfarm.resource.ResourceDto;
import net.reluxa.myfarm.resource.ResourceMetadata;
import net.reluxa.myfarm.rest.server.resource.ResourceEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceMetadataEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ResourceServiceImpl implements ResourceService {
    private final ResourceRepository resourceRepository;

    @Autowired
    public ResourceServiceImpl(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    @Override
    @CachePut("all-resources")
    public @NotNull List<ResourceDto> all() {
        return this.resourceRepository.findAllByMetadataIsNull().stream().map(ResourceDto::of).toList();
    }

    @Override
    @Caching(put = {
        @CachePut(value = "resourceById", key = "#result.id"),
        @CachePut(value = "resourceByName", key = "#result.name")
    })
    public @NotNull ResourceEntity find(@NotNull UUID id) {
        return this.resourceRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    @Override
    @Caching(put = {
        @CachePut(value = "resourceById", key = "#result.id"),
        @CachePut(value = "resourceByName", key = "#result.name")
    })
    public @NotNull ResourceEntity find(@NotNull String name) {
        return this.resourceRepository.findFirstByNameEqualsAndMetadataIsNull(name).orElseGet(() -> this.create(name));
    }

    @Override
    @Caching(put = {
        @CachePut(value = "resourceById", key = "#result.id"),
        @CachePut(value = "resourceByName", key = "#result.name")
    })
    public @NotNull ResourceEntity find(@NotNull Resource resource) {
        if (resource.getId() == null) {
            if (resource.getMetadata() == null) {
                return find(resource.getName());
            }
            return this.resourceRepository.findWithMetadata(resource.getName(), resource.getMetadata())
                .orElseGet(() -> this.create(resource));
        }

        return find(resource.getId());
    }

    private @NotNull ResourceEntity create(@NotNull String name) {
        log.debug("Creating resource with name {}", name);

        ResourceEntity entity = new ResourceEntity();
        entity.setName(name);

        this.resourceRepository.save(entity);
        log.debug("Created resource with name {}", name);
        return entity;
    }

    private @NotNull ResourceEntity create(@NotNull Resource resource) {
        log.debug("Creating resource from object with name {}", resource.getName());

        ResourceEntity entity = new ResourceEntity();
        entity.setName(resource.getName());

        ResourceMetadata metadata = resource.getMetadata();
        if (metadata != null) {
            ResourceMetadataEntity metadataEntity = new ResourceMetadataEntity();
            metadataEntity.setWeight(metadata.getWeight());
            metadataEntity.setQuality(metadata.getQuality());
            entity.setMetadata(metadataEntity);
        }

        this.resourceRepository.save(entity);
        log.debug("Created resource from object with name {}", resource.getName());
        return entity;
    }
}
