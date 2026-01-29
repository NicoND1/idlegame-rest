package net.reluxa.myfarm.rest.server.resource.factory.controller.v1;

import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.resource.factory.ResourceFactoryDto;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import net.reluxa.myfarm.rest.resource.factory.ResourceFactoryCreateRequest;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponseDto;
import net.reluxa.myfarm.rest.response.Response;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import net.reluxa.myfarm.rest.server.profile.ProfileEntity;
import net.reluxa.myfarm.rest.server.profile.service.ProfileService;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerEntryService;
import net.reluxa.myfarm.rest.server.resource.factory.service.ResourceFactoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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
public class ResourceFactoryController {
    private final ProfileService profileService;
    private final ResourceFactoryService factoryService;
    private final ResourceContainerEntryService containerEntryService;

    @Autowired
    public ResourceFactoryController(ProfileService profileService, ResourceFactoryService factoryService, ResourceContainerEntryService containerEntryService) {
        this.profileService = profileService;
        this.factoryService = factoryService;
        this.containerEntryService = containerEntryService;
    }

    @PostMapping("/profile/find/id/{profileId}/factories")
    public ResponseEntity<Response<ResourceFactoryDto>> create(
        @PathVariable UUID profileId,
        @RequestBody ResourceFactoryCreateRequest request
    ) {
        ProfileEntity profileEntity = this.profileService.findById(profileId).orElseThrow(EntityNotFoundException::new);
        assert profileEntity.getStorage().getId() != null;

        ResourceStakeServer resourceStakeServer = ResourceStakeServer.of(request.getStake());
        List<ResourceContainerTransfer> transfers = Collections.emptyList();
        if (!resourceStakeServer.isEmpty()) {
            transfers = this.containerEntryService.doTransfers(List.of(profileEntity.getStorage().getId()), resourceStakeServer, true);
        }

        return ProfileAndResourceTransferResponseDto.of(
            ResourceFactoryDto.of(this.factoryService.create(profileId, request.getName(), request.getLevel())),
            profileId,
            null,
            transfers
        ).toOkResponse();
    }

    @DeleteMapping("/profile/find/id/{profileId}/factories/{factoryId}")
    public ResponseEntity<Response<ResourceFactoryDto>> delete(
        @PathVariable UUID profileId,
        @PathVariable UUID factoryId
    ) {
        ProfileEntity profileEntity = this.profileService.findById(profileId).orElseThrow(EntityNotFoundException::new);
        assert profileEntity.getStorage().getId() != null;

        return this.factoryService.deleteFactory(factoryId).toOkResponse();
    }

    @GetMapping("/profile/find/id/{profileId}/factories")
    public ResponseEntity<List<ResourceFactoryDto>> find(
        @PathVariable UUID profileId
    ) {
        return ResponseEntity.ok(this.factoryService.findByProfile(profileId)
            .stream()
            .map(ResourceFactoryDto::of)
            .toList());
    }
}
