package net.reluxa.myfarm.rest.server.resource.factory.controller.v1;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.resource.ResourceStake;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.resource.factory.production.ResourceProductionDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponseDto;
import net.reluxa.myfarm.rest.response.Response;
import net.reluxa.myfarm.rest.response.Responses;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerEntryService;
import net.reluxa.myfarm.rest.server.resource.factory.ResourceFactoryEntity;
import net.reluxa.myfarm.rest.server.resource.factory.production.ResourceProductionEntity;
import net.reluxa.myfarm.rest.server.resource.factory.production.service.ResourceProductionManageService;
import net.reluxa.myfarm.rest.server.resource.factory.production.service.ResourceProductionService;
import net.reluxa.myfarm.rest.server.resource.factory.service.ResourceFactoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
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
@RestController
@RequestMapping(DefaultMapping.V1)
@Log4j2
public class ResourceProductionController {
    private final ResourceProductionService productionService;
    private final ResourceProductionManageService productionManageService;
    private final ResourceContainerEntryService containerEntryService;
    private final ResourceFactoryService factoryService;

    @Autowired
    public ResourceProductionController(
        ResourceProductionService productionService,
        ResourceProductionManageService productionManageService,
        ResourceContainerEntryService containerEntryService,
        ResourceFactoryService factoryService
    ) {
        this.productionService = productionService;
        this.productionManageService = productionManageService;
        this.containerEntryService = containerEntryService;
        this.factoryService = factoryService;
    }

    @PostMapping("/productions/find/id/{id}/set-duration")
    public ResponseEntity<Response<ResourceProductionDto>> setDuration(
        @PathVariable UUID id,
        @RequestBody Long duration
    ) {
        return Responses.success(ResourceProductionDto.of(this.productionManageService.setDuration(id, duration)));
    }

    @PostMapping("/productions/find/id/{id}/collect")
    public ResponseEntity<Response<ResourceProductionDto>> collect(
        @PathVariable UUID id
    ) {
        ResourceProductionEntity productionEntity = this.productionManageService.collect(id);
        ResourceStake stake = ResourceStakeDto.ofOutput(productionEntity.getStake());

        ResourceFactoryEntity factoryEntity = productionEntity.getFactory();
        ProfileEntity profile = factoryEntity.getProfile();

        UUID storageId = profile.getStorage().getId();
        assert storageId != null;
        List<ResourceContainerTransfer> transfers = Collections.emptyList();
        if (!productionEntity.isSpoiled()) {
            transfers = this.containerEntryService.doTransfers(List.of(storageId), ResourceStakeServer.of(stake), true);
        }

        return ProfileAndResourceTransferResponseDto.of(
            ResourceProductionDto.of(productionEntity),
            profile.getId(),
            null,
            transfers
        ).toOkResponse();
    }

    @PostMapping("/productions/find/id/{id}/collectAndDelete")
    public ResponseEntity<Response<ResourceProductionDto>> collectAndDelete(
        @PathVariable UUID id
    ) {
        ResponseEntity<Response<ResourceProductionDto>> collectResponse = collect(id);
        if (collectResponse.getStatusCode().is2xxSuccessful()) {
            ResourceProductionEntity productionEntity = this.productionService.find(id).orElseThrow(EntityNotFoundException::new);
            UUID factoryId = productionEntity.getFactory().getId();
            assert factoryId != null;
            return collectResponse;
        }
        return collectResponse;
    }

    @DeleteMapping("/productions/find/id/{id}")
    public ResponseEntity<Response<ResourceProductionDto>> delete(
        @PathVariable UUID id
    ) {
        ResourceProductionEntity productionEntity = this.productionService.find(id).orElseThrow(EntityNotFoundException::new);
        ResourceFactoryEntity factoryEntity = productionEntity.getFactory();
        log.debug("Deleting production with id {} from factory with id {}", id, factoryEntity.getId());
        assert factoryEntity.getId() != null && productionEntity.getId() != null;

        return this.factoryService.deleteProduction(factoryEntity.getId(), productionEntity.getId()).toOkResponse();
    }

    @PostMapping("/productions/find/id/{id}/set-running")
    public ResponseEntity<Response<ResourceProductionDto>> setRunning(
        @PathVariable UUID id,
        @RequestBody Boolean running
    ) {
        return Responses.success(ResourceProductionDto.of(this.productionManageService.setRunning(id, running)));
    }

    @PostMapping("/productions/find/id/{id}/finish")
    public ResponseEntity<Response<ResourceProductionDto>> finish(
        @PathVariable UUID id
    ) {
        return Responses.success(ResourceProductionDto.of(this.productionManageService.finish(id)));
    }

    @PostMapping("/productions/find/id/{id}/spoil")
    public ResponseEntity<Response<ResourceProductionDto>> spoil(
        @PathVariable UUID id
    ) {
        return Responses.success(ResourceProductionDto.of(this.productionManageService.spoil(id)));
    }
}
