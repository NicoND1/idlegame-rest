package net.reluxa.myfarm.rest.server.test.resource;

import jakarta.persistence.EntityNotFoundException;
import net.reluxa.myfarm.resource.Resource;
import net.reluxa.myfarm.resource.ResourceDto;
import net.reluxa.myfarm.resource.ResourceMetadataDto;
import net.reluxa.myfarm.rest.server.resource.ResourceEntity;
import net.reluxa.myfarm.rest.server.resource.service.ResourceService;
import net.reluxa.myfarm.rest.server.test.TestRedisConfig;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@SpringBootTest(classes = TestRedisConfig.class)
public class ResourceServiceTest {
    private static final String NAME = "test-123";

    private final ResourceService resourceService;

    @Autowired
    public ResourceServiceTest(ResourceService resourceService) {
        this.resourceService = resourceService;
    }

    @Test
    public void names() {
        Assertions.assertThrows(EntityNotFoundException.class, () -> this.resourceService.find(UUID.randomUUID()));

        Resource resource = ResourceDto.of(NAME);

        ResourceEntity byRawEntity = this.resourceService.find(NAME);
        ResourceEntity byDtoEntity = this.resourceService.find(resource);

        Assertions.assertNotNull(byRawEntity);
        Assertions.assertEquals(byRawEntity, byDtoEntity);
        Assertions.assertEquals(byRawEntity.getName(), byDtoEntity.getName());
        Assertions.assertEquals(byRawEntity.getId(), byDtoEntity.getId());

        ResourceEntity resourceEntity = this.resourceService.find(byRawEntity.getId());
        Assertions.assertEquals(byRawEntity, resourceEntity);
        Assertions.assertEquals(byDtoEntity, resourceEntity);
    }

    @Test
    public void optionalMetadata() {
        String resourceName = "test-456";
        ResourceDto resource = ResourceDto.builder()
            .name(resourceName)
            .metadata(ResourceMetadataDto.builder()
                .quality(1.0D)
                .build()
            ).build();

        ResourceEntity emptyMetadataEmpty = this.resourceService.find(resourceName);
        ResourceEntity metadataEntity = this.resourceService.find(resource);
        Assertions.assertNotNull(emptyMetadataEmpty);
        Assertions.assertNotNull(emptyMetadataEmpty.getId());
        Assertions.assertNotEquals(emptyMetadataEmpty.getId(), metadataEntity.getId());

        ResourceEntity consecutiveMetadataEntity = this.resourceService.find(resource);
        Assertions.assertNotNull(consecutiveMetadataEntity);
        Assertions.assertEquals(metadataEntity.getId(), consecutiveMetadataEntity.getId());
    }
}
