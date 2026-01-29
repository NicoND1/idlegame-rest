package net.reluxa.myfarm.rest.server.resource.container.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.resource.ResourceAmountDto;
import net.reluxa.myfarm.resource.ResourceDto;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import net.reluxa.myfarm.resource.container.ResourceContainerEntryDto;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.resource.container.ResourceContainerTransferDto;
import net.reluxa.myfarm.rest.resource.container.TransferInsufficientInputException;
import net.reluxa.myfarm.rest.server.resource.ResourceAmountServer;
import net.reluxa.myfarm.rest.server.resource.ResourceEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntity;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntryEntity;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerEntryRepository;
import net.reluxa.myfarm.rest.server.resource.container.ResourceContainerRepository;
import net.reluxa.myfarm.rest.server.resource.service.ResourceService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.function.Supplier;

/**
 * @author Nico_ND1
 */
//@Service
@Log4j2
public class ResourceContainerInternalEntryServiceImpl implements ResourceContainerInternalEntryService {
    private final ResourceContainerService resourceContainerService;
    private final ResourceContainerRepository resourceContainerRepository;
    private final ResourceContainerEntryRepository entryRepository;
    private final ResourceService resourceService;

    @Autowired
    public ResourceContainerInternalEntryServiceImpl(ResourceContainerService resourceContainerService, ResourceContainerRepository resourceContainerRepository, ResourceContainerEntryRepository entryRepository, ResourceService resourceService) {
        this.resourceContainerService = resourceContainerService;
        this.resourceContainerRepository = resourceContainerRepository;
        this.entryRepository = entryRepository;
        this.resourceService = resourceService;
    }

    @Override
    @Transactional
    public @NotNull ResourceContainerTransfer transfer(@NotNull UUID containerId, @NotNull ResourceStakeServer stake, boolean failInsufficientInput) {
        List<ResourceContainerTransfer> transfers = doTransfers(List.of(containerId), stake, failInsufficientInput);
        return transfers.getFirst();
    }

    @Override
    @Transactional
    public @NotNull List<ResourceContainerTransfer> doTransfers(@NotNull List<UUID> preferredContainerIds, @NotNull ResourceStakeServer stake, boolean failInsufficientInput) {
        List<ResourceContainerEntity> containerEntities = new ArrayList<>();
        for (UUID preferredContainerId : preferredContainerIds) {
            containerEntities.add(this.resourceContainerService.find(preferredContainerId).orElseThrow(EntityNotFoundException::new));
        }

        List<Supplier<ResourceContainerTransfer>> transfers = new ArrayList<>();
        Set<ResourceContainerEntryEntity> removedEntities = new HashSet<>();
        Set<ResourceContainerEntryEntity> updatedEntities = new HashSet<>();

        for (ResourceContainerEntity containerEntity : containerEntities) {
            if (stake.isEmpty()) {
                break;
            }

            transfers.add(transfer(stake, containerEntity, removedEntities, updatedEntities));
        }

        if (failInsufficientInput && !stake.isInputEmpty()) {
            log.debug("Insufficient input resources for stake {}", stake);
            throw new TransferInsufficientInputException();
        }

        if (!stake.isOutputEmpty()) {
            throw new IllegalStateException("Output resources left after transfer");
        }

        for (ResourceContainerEntity containerEntity : containerEntities) {
            assert containerEntity.getId() != null;
            this.resourceContainerService.evictCache(containerEntity.getId());
            this.resourceContainerRepository.saveAndFlush(containerEntity);

            for (ResourceContainerEntryEntity updatedEntity : updatedEntities) {
                if (updatedEntity.getId() == null) {
                    for (ResourceContainerEntryEntity entryEntity : containerEntity.getEntryEntities()) {
                        if (isSame(updatedEntity, entryEntity)) {
                            updatedEntity.setId(entryEntity.getId());
                            break;
                        }
                    }
                }
            }
        }

        for (ResourceContainerEntryEntity updatedEntity : updatedEntities) {
            if (updatedEntity.getId() == null) {
                log.warn("Updated entity has no id2: {}", updatedEntity);
            }
        }

        return transfers.stream()
            .map(Supplier::get)
            //.filter(transfer -> !transfer.isEmpty())
            .toList();
    }

    private boolean isSame(ResourceContainerEntryEntity updatedEntity, ResourceContainerEntryEntity entryEntity) {
        return ResourceDto.of(updatedEntity.getResource()).equals(entryEntity.getResource());
    }

    private @NotNull Supplier<@NotNull ResourceContainerTransfer> transfer(
        ResourceStakeServer stake, ResourceContainerEntity containerEntity,
        Set<ResourceContainerEntryEntity> totalRemovedEntities, Set<ResourceContainerEntryEntity> totalUpdatedEntities
    ) {
        Set<ResourceContainerEntryEntity> removedEntities = new HashSet<>();
        Set<ResourceContainerEntryEntity> updatedEntities = new HashSet<>();

        ResourceStakeDto outputChangeStake = ResourceStakeDto.builder()
            .output(new ArrayList<>())
            .build();

        transferInput(stake, containerEntity, removedEntities, updatedEntities);
        transferOutput(stake, outputChangeStake, containerEntity, updatedEntities);

        totalRemovedEntities.addAll(removedEntities);
        totalUpdatedEntities.addAll(updatedEntities);

        log.debug("Transferred {} resources from and {} resources to container {}", stake.getInput().size(), stake.getOutput().size(), containerEntity.getId());
        return () -> {
            assert containerEntity.getId() != null;
            for (ResourceContainerEntryEntity updatedEntity : updatedEntities) {
                if (updatedEntity.getId() == null) {
                    log.warn("Updated entity has no id: {}", updatedEntity);
                }
            }
            return new ResourceContainerTransferDto(
                containerEntity.getId(),
                removedEntities.stream().map(ResourceContainerEntryEntity::getId).toList(),
                updatedEntities.stream().map(ResourceContainerEntryDto::of).toList(),
                outputChangeStake
            );
        };
    }

    private void transferInput(
        ResourceStakeServer stake, ResourceContainerEntity containerEntity,
        Set<ResourceContainerEntryEntity> removedEntities, Set<ResourceContainerEntryEntity> updatedEntities
    ) {
        for (ResourceAmountServer input : stake.getServerInput()) {
            if (input.getAmount() <= 0) {
                continue;
            }

            for (ResourceContainerEntryEntity entry : containerEntity.getEntryEntities()) {
                if (input.getResource().equals(entry.getResource())) {
                    int amountToRemove;
                    if (entry.getAmount() >= input.getAmount()) {
                        amountToRemove = input.getAmount();
                    } else {
                        amountToRemove = entry.getAmount();
                    }

                    entry.setAmount(entry.getAmount() - amountToRemove);
                    input.setAmount(input.getAmount() - amountToRemove);

                    if (entry.getAmount() == 0) {
                        removedEntities.add(entry);
                        containerEntity.getEntryEntities().removeIf(e -> Objects.equals(entry.getId(), e.getId()));
                    } else {
                        updatedEntities.add(entry);
                    }
                    break;
                }
            }
        }
    }

    private void transferOutput(ResourceStakeServer stake, ResourceStakeDto outputChangeStake, ResourceContainerEntity containerEntity, Set<ResourceContainerEntryEntity> updatedEntities) {
        loop:
        for (ResourceAmountServer output : stake.getServerOutput()) {
            for (ResourceContainerEntryEntity entry : containerEntity.getEntryEntities()) {
                if (output.getResource().equals(entry.getResource())) {
                    outputChangeStake.addOrMergeOutput(ResourceAmountDto.of(entry.getResource(), output.getAmount()));

                    entry.setAmount(entry.getAmount() + output.getAmount());
                    output.setAmount(0);
                    updatedEntities.add(entry);
                    continue loop;
                }
            }

            ResourceEntity resourceEntity = this.resourceService.find(output.getResource());

            ResourceContainerEntryEntity entryEntity = new ResourceContainerEntryEntity();
            entryEntity.setContainer(containerEntity);
            containerEntity.getEntryEntities().add(entryEntity);
            entryEntity.setTimeCreated(new Date());
            entryEntity.setResource(resourceEntity);
            entryEntity.setAmount(output.getAmount());

            outputChangeStake.addOrMergeOutput(ResourceAmountDto.of(entryEntity.getResource(), output.getAmount()));
            output.setAmount(0);

            updatedEntities.add(entryEntity);
            if (!containerEntity.getEntryEntities().contains(entryEntity)) {
                containerEntity.getEntryEntities().add(entryEntity);
            }
        }
    }
}
