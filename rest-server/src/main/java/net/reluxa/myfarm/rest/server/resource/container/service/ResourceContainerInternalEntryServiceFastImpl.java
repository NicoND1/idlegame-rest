package net.reluxa.myfarm.rest.server.resource.container.service;

import jakarta.transaction.Transactional;
import lombok.extern.log4j.Log4j2;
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
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Log4j2
public class ResourceContainerInternalEntryServiceFastImpl implements ResourceContainerInternalEntryService {
    private final ResourceContainerEntryRepository entryRepository;
    private final ResourceService resourceService;
    private final ResourceContainerRepository containerRepository;

    @Autowired
    public ResourceContainerInternalEntryServiceFastImpl(ResourceContainerEntryRepository entryRepository, ResourceService resourceService, ResourceContainerRepository containerRepository) {
        this.entryRepository = entryRepository;
        this.resourceService = resourceService;
        this.containerRepository = containerRepository;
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
        List<ResourceContainerTransfer> transfers = new ArrayList<>();

        for (UUID containerId : preferredContainerIds) {
            List<ResourceContainerEntryEntity> entries = this.entryRepository.findByContainerAndResourcesLocked(
                containerId,
                stake.getResources().stream()
                    .map(resource -> this.resourceService.find(resource).getId())
                    .toList()
            );

            if (!stake.isInputEmpty()) {
                inputLoop:
                for (ResourceAmountServer input : stake.getServerInput()) {
                    if (input.getAmount() <= 0) continue;

                    for (ResourceContainerEntryEntity entry : entries) {
                        if (entry.getResource().equals(input.getResource())) {
                            if (failInsufficientInput && entry.getAmount() < input.getAmount()) {
                                throw new TransferInsufficientInputException();
                            } else {
                                entry.setAmount(entry.getAmount() - input.getAmount());
                                continue inputLoop;
                            }
                        }
                    }

                    if (failInsufficientInput) {
                        throw new TransferInsufficientInputException();
                    }
                }
            }

            ResourceStakeDto outputChange = ResourceStakeDto.builder().output(new ArrayList<>()).build();
            if (!stake.isOutputEmpty()) {
                outputLoop:
                for (ResourceAmountServer output : stake.getServerOutput()) {
                    if (output.getAmount() <= 0) continue;

                    ResourceEntity resourceEntity = this.resourceService.find(output.getResource());

                    for (ResourceContainerEntryEntity entry : entries) {
                        if (entry.getResource().equals(output.getResource())) {
                            entry.setAmount(entry.getAmount() + output.getAmount());
                            outputChange.addOrMergeOutput(output);
                            continue outputLoop;
                        }
                    }

                    ResourceContainerEntity dummyContainer = this.containerRepository.getReferenceById(containerId);

                    ResourceContainerEntryEntity entryEntity = new ResourceContainerEntryEntity();
                    entryEntity.setContainer(dummyContainer);
                    entryEntity.setResource(resourceEntity);
                    entryEntity.setAmount(output.getAmount());
                    entryEntity.setTimeCreated(new Date());

                    ResourceContainerEntryEntity savedEntryEntity = this.entryRepository.saveAndFlush(entryEntity);
                    entries.add(savedEntryEntity);

                    outputChange.addOrMergeOutput(output);
                }
            }

            transfers.add(new ResourceContainerTransferDto(
                containerId,
                List.of(),
                entries.stream().map(ResourceContainerEntryDto::ofNotNull).toList(),
                outputChange
            ));
        }

        return transfers;
    }
}
