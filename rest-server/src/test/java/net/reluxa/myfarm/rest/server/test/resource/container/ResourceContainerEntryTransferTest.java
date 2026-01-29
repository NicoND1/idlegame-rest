package net.reluxa.myfarm.rest.server.test.resource.container;

import jakarta.validation.constraints.NotNull;
import net.reluxa.myfarm.resource.ResourceDto;
import net.reluxa.myfarm.resource.ResourceStake;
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
public class ResourceContainerEntryTransferTest {
    private final ResourceContainerService containerService;
    private final ResourceContainerEntryService entryService;

    /*
    cases:
    - transfer test1:10 from the combined test1:9 -> fails because of insufficient input
    - transfer test1:7 from the combined test1:9 -> test for removal of the entry in first container
    - transfer test1:9 from the combined test1:9 -> test for removal of the entry in both containers
    - transfer test2:3 from the combined test2:4 -> test for exact amount
     */

    @Autowired
    public ResourceContainerEntryTransferTest(ResourceContainerService containerService, ResourceContainerEntryService entryService) {
        this.containerService = containerService;
        this.entryService = entryService;
    }

    @Test
    public void testTransferTooMuch() {
        ResourceContainerEntity firstContainer = prepare(firstPreparationStake());
        ResourceContainerEntity secondContainer = prepare(secondPreparationStake());
        assert firstContainer.getId() != null && secondContainer.getId() != null;

        ResourceStake tooMuchStake = ResourceStakeServer.create().addInput(ResourceDto.of("test1"), 10);

        Assertions.assertThrows(TransferInsufficientInputException.class, () -> {
            this.entryService.transfer(firstContainer.getId(), ResourceStakeServer.of(tooMuchStake), true);
        });

        Assertions.assertThrows(TransferInsufficientInputException.class, () -> {
            this.entryService.doTransfers(List.of(firstContainer.getId(), secondContainer.getId()), ResourceStakeServer.of(tooMuchStake), true);
        });
    }

    //@Test
    public void testOneEntryRemoval() {
        List<UUID> containerIds = prepareBothContainers();
        ResourceStakeServer oneEntryStake = ResourceStakeServer.create().addInput(ResourceDto.of("test1"), 7);

        for (UUID containerId : containerIds) {
            ResourceContainerEntity resourceContainerEntity = this.containerService.find(containerId).orElseThrow(EntityNotFoundException::new);
            assert resourceContainerEntity.getId() != null;
        }

        List<ResourceContainerTransfer> transfers = this.entryService.doTransfers(containerIds, oneEntryStake, true);
        Assertions.assertNotNull(transfers);
        Assertions.assertTrue(transfers.stream().noneMatch(ResourceContainerTransfer::isEmpty));

        UUID firstContainerId = containerIds.getFirst();
        ResourceContainerEntity firstContainer = this.containerService.find(firstContainerId).orElseThrow(EntityNotFoundException::new);
        Assertions.assertTrue(firstContainer.getEntries().stream().noneMatch(entry -> entry.getResource().getName().equals("test1")));
    }

    //@Test
    public void testBothEntriesRemoval() {
        List<UUID> containerIds = prepareBothContainers();
        ResourceStakeServer bothEntriesStake = ResourceStakeServer.create().addInput(ResourceDto.of("test1"), 9);

        List<ResourceContainerTransfer> transfers = this.entryService.doTransfers(containerIds, bothEntriesStake, true);
        Assertions.assertNotNull(transfers);
        Assertions.assertTrue(transfers.stream().noneMatch(ResourceContainerTransfer::isEmpty));

        for (UUID containerId : containerIds) {
            ResourceContainerEntity container = this.containerService.find(containerId).orElseThrow(EntityNotFoundException::new);
            Assertions.assertTrue(container.getEntries().stream().noneMatch(entry -> entry.getResource().getName().equals("test1")));
        }
    }

    //@Test
    public void testExactAmount() {
        List<UUID> containerIds = prepareBothContainers();
        ResourceStakeServer exactAmountStake = ResourceStakeServer.create().addInput(ResourceDto.of("test2"), 3);

        List<ResourceContainerTransfer> transfers = this.entryService.doTransfers(containerIds, exactAmountStake, true);
        Assertions.assertNotNull(transfers);
        Assertions.assertTrue(transfers.stream().noneMatch(ResourceContainerTransfer::isEmpty));

        for (ResourceContainerTransfer transfer : transfers) {
            Assertions.assertTrue(transfer.getUpdates().stream().allMatch(entry -> entry.getId() != null));
        }

        for (UUID containerId : containerIds) {
            ResourceContainerEntity container = this.containerService.find(containerId).orElseThrow(EntityNotFoundException::new);

            boolean containsEntryAtAll = container.getEntries().stream().anyMatch(entry -> entry.getResource().getName().equals("test2"));
            if (containsEntryAtAll) {
                boolean containsExactEntry = container.getEntries().stream().anyMatch(entry -> entry.getResource().getName().equals("test2") && entry.getAmount() == 1);
                Assertions.assertTrue(containsExactEntry);
            }
        }
    }

    private @NotNull List<UUID> prepareBothContainers() {
        ResourceContainerEntity firstContainer = prepare(firstPreparationStake());
        ResourceContainerEntity secondContainer = prepare(secondPreparationStake());
        assert firstContainer.getId() != null && secondContainer.getId() != null;
        return List.of(firstContainer.getId(), secondContainer.getId());
    }

    private @NotNull ResourceContainerEntity prepare(@NotNull ResourceStakeServer stake) {
        ResourceContainerEntity containerEntity = this.containerService.create();
        Assertions.assertNotNull(containerEntity);
        Assertions.assertNotNull(containerEntity.getId());

        ResourceContainerTransfer transfer = this.entryService.transfer(containerEntity.getId(), stake, false);
        Assertions.assertNotNull(transfer);
        Assertions.assertFalse(transfer.isEmpty());

        containerEntity = this.containerService.find(containerEntity.getId()).orElseThrow(EntityNotFoundException::new);
        Assertions.assertEquals(stake.getOutput().size(), containerEntity.getEntries().size());
        return containerEntity;
    }

    private static @NotNull ResourceStakeServer firstPreparationStake() {
        return ResourceStakeServer.create()
            .addOutput(ResourceDto.of("test1"), 6)
            .addOutput(ResourceDto.of("test2"), 4);
    }

    private static @NotNull ResourceStakeServer secondPreparationStake() {
        return ResourceStakeServer.create()
            .addOutput(ResourceDto.of("test1"), 3);
    }
}
