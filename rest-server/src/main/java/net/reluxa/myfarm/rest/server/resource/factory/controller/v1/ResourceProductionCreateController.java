package net.reluxa.myfarm.rest.server.resource.factory.controller.v1;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.resource.factory.production.ResourceProductionDto;
import net.reluxa.myfarm.rest.resource.factory.production.CreateResourceProductionBulkRequest;
import net.reluxa.myfarm.rest.resource.factory.production.CreateResourceProductionRequest;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponseDto;
import net.reluxa.myfarm.rest.response.Response;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerEntryService;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionEntity;
import net.reluxa.myfarm.rest.server.resource.factory.production.service.ResourceProductionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Log4j2
@RestController
@RequestMapping(DefaultMapping.V1)
// TODO: move resource transfer to transactional service
public class ResourceProductionCreateController {
    private final ResourceProductionService productionService;
    private final ResourceContainerEntryService containerEntryService;

    @Autowired
    public ResourceProductionCreateController(ResourceProductionService productionService, ResourceContainerEntryService containerEntryService) {
        this.productionService = productionService;
        this.containerEntryService = containerEntryService;
    }

    @PostMapping("/productions/factory/{factoryId}/create")
    public ResponseEntity<Response<ResourceProductionDto>> create(
        @PathVariable UUID factoryId,
        @RequestBody CreateResourceProductionRequest request
    ) {
        ResourceStakeDto stake = request.getStake();
        List<ResourceContainerTransfer> transfers;
        if (!stake.getInput().isEmpty()) {
            ResourceStake inputStake = ResourceStakeDto.ofInput(stake);
            // TODO: decide if we want to (automatically) transfer, since the trader would like to create
            //  productions and transfer it himself [upon user action]
            transfers = this.containerEntryService.doTransfers(request.getPreferredContainerIds(), ResourceStakeServer.of(inputStake), true);
        } else {
            transfers = Collections.emptyList();
        }

        ResourceProductionEntity resourceProductionEntity = this.productionService.create(
            factoryId,
            request.getName(),
            request.getProducerName(),
            request.getExpReward(),
            request.getDuration(),
            stake,
            request.getPosition()
        );

        return ProfileAndResourceTransferResponseDto.of(
            ResourceProductionDto.of(resourceProductionEntity),
            request.getProfileId(),
            null,
            transfers
        ).toOkResponse();
    }

    @PostMapping("/productions/factory/{factoryId}/create/bulk")
    public ResponseEntity<Response<List<ResourceProductionDto>>> createBulk(
        @PathVariable UUID factoryId,
        @RequestBody CreateResourceProductionBulkRequest request
    ) {
        ResourceStakeDto stake = request.combineStakeInputs();
        List<ResourceContainerTransfer> transfers;
        if (!stake.getInput().isEmpty()) {
            ResourceStake inputStake = ResourceStakeDto.ofInput(stake);
            transfers = this.containerEntryService.doTransfers(request.getPreferredContainerIds(), ResourceStakeServer.of(inputStake), true);
        } else {
            transfers = Collections.emptyList();
        }

        List<ResourceProductionEntity> resourceProductionEntities = this.productionService.createBulk(
            factoryId,
            request.getName(),
            request.getProducerName(),
            request.getEntries()
        );

        return ProfileAndResourceTransferResponseDto.of(
            resourceProductionEntities.stream().map(ResourceProductionDto::of).toList(),
            request.getProfileId(),
            null,
            transfers
        ).toOkResponse();
    }
}
