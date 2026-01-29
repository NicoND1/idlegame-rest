package net.reluxa.myfarm.rest.server.test.resource.container;

import jakarta.validation.constraints.NotNull;
import net.reluxa.myfarm.resource.ResourceAmountDto;
import net.reluxa.myfarm.resource.ResourceDto;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.resource.container.TransferInsufficientInputException;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntity;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerEntryService;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerService;
import net.reluxa.myfarm.rest.server.test.TestRedisConfig;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@SpringBootTest(classes = TestRedisConfig.class)
public class ResourceContainerEntryServiceTest {

    private final ResourceContainerService containerService;
    private final ResourceContainerEntryService entryService;

    @Autowired
    public ResourceContainerEntryServiceTest(ResourceContainerService containerService, ResourceContainerEntryService entryService) {
        this.containerService = containerService;
        this.entryService = entryService;
    }

    @Test
    public void create() {
        ResourceContainerEntity container = this.containerService.create();
        Assertions.assertNotNull(container);
        Assertions.assertNotNull(container.getId());

        Assertions.assertThrows(TransferInsufficientInputException.class, () -> this.entryService.transfer(container.getId(), inputOutputStake(), true));

        testOutputTransfer(container.getId());
        testInputTransfer(container.getId());

        ResourceContainerEntity newContainer = this.containerService.find(container.getId()).orElseThrow(NullPointerException::new);
        Assertions.assertEquals(2, newContainer.getEntries().size());
    }

    private void testOutputTransfer(UUID containerId) {
        ResourceContainerTransfer transfer = this.entryService.transfer(containerId, outputStake(), false);
        Assertions.assertNotNull(transfer);
        Assertions.assertFalse(transfer.isEmpty());

        ResourceContainerEntity resourceContainerEntity = this.containerService.find(containerId).orElseThrow(EntityNotFoundException::new);
        Assertions.assertTrue(resourceContainerEntity.getEntries().stream().anyMatch(
            entry -> entry.getResource().getName().equals("test1") && entry.getAmount() == 1
        ));
    }

    private void testInputTransfer(UUID containerId) {
        ResourceContainerTransfer transfer = this.entryService.transfer(containerId, inputOutputStake(), true);
        Assertions.assertNotNull(transfer);
        Assertions.assertFalse(transfer.isEmpty());

        ResourceContainerEntity resourceContainerEntity = this.containerService.find(containerId).orElseThrow(EntityNotFoundException::new);
        Assertions.assertTrue(resourceContainerEntity.getEntries().stream().anyMatch(
            entry -> entry.getResource().getName().equals("test2") && entry.getAmount() == 3
        ));
    }

    private static @NotNull ResourceStakeServer outputStake() {
        return ResourceStakeServer.of(ResourceStakeDto.builder()
            .output(List.of(new ResourceAmountDto(ResourceDto.of("test1"), 1)))
            .build());
    }

    private static @NotNull ResourceStakeServer inputOutputStake() {
        return ResourceStakeServer.of(ResourceStakeDto.builder()
            .input(List.of(new ResourceAmountDto(ResourceDto.of("test1"), 1)))
            .output(List.of(new ResourceAmountDto(ResourceDto.of("test2"), 3)))
            .build());
    }
}
