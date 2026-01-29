package net.reluxa.myfarm.rest.server.level.controller.v1;

import net.reluxa.myfarm.level.LevelHolderDto;
import net.reluxa.myfarm.resource.container.ResourceContainerTransfer;
import net.reluxa.myfarm.rest.level.ExperienceSetRequest;
import net.reluxa.myfarm.rest.level.LevelIncreaseStartRequest;
import net.reluxa.myfarm.rest.response.ProfileAndResourceTransferResponseDto;
import net.reluxa.myfarm.rest.response.Response;
import net.reluxa.myfarm.rest.response.Responses;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import net.reluxa.myfarm.rest.server.level.service.LevelHolderService;
import net.reluxa.myfarm.rest.server.level.service.LevelIncreaseService;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeServer;
import net.reluxa.myfarm.rest.server.resource.container.service.ResourceContainerEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
@RequestMapping(DefaultMapping.V1 + "/level")
public class LevelController {
    private final LevelHolderService holderService;
    private final LevelIncreaseService increaseService;
    private final ResourceContainerEntryService containerEntryService;

    @Autowired
    public LevelController(LevelHolderService holderService, LevelIncreaseService increaseService, ResourceContainerEntryService containerEntryService) {
        this.holderService = holderService;
        this.increaseService = increaseService;
        this.containerEntryService = containerEntryService;
    }

    @GetMapping("/find/id/{id}")
    public ResponseEntity<Response<LevelHolderDto>> find(
        @PathVariable UUID id
    ) {
        return this.holderService.find(id)
            .map(LevelHolderDto::of)
            .map(Responses::success)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/find/id/{id}/increase")
    public ResponseEntity<Response<LevelHolderDto>> startIncrease(
        @PathVariable UUID id,
        @RequestBody LevelIncreaseStartRequest request
    ) {
        List<ResourceContainerTransfer> transfers = Collections.emptyList();
        if (request.getStake() != null) {
            ResourceStakeServer stake = ResourceStakeServer.of(request.getStake());
            if (!stake.isEmpty()) {
                transfers = this.containerEntryService.doTransfers(request.getPreferredContainerIds(), stake, true);
            }
        }

        return ProfileAndResourceTransferResponseDto.of(
            LevelHolderDto.of(this.increaseService.startIncrease(id, request.getDuration())),
            request.getProfileId(),
            null,
            transfers
        ).toOkResponse();
    }

    @PostMapping("/find/id/{id}/increase/duration")
    public ResponseEntity<Response<LevelHolderDto>> setIncreaseDuration(
        @PathVariable UUID id,
        @RequestBody long duration
    ) {
        return Responses.success(LevelHolderDto.of(this.increaseService.setIncreaseDuration(id, duration)));
    }

    @PostMapping("/find/id/{id}/increase/status")
    public ResponseEntity<Response<LevelHolderDto>> setIncreaseRunStatus(
        @PathVariable UUID id,
        @RequestBody Boolean running
    ) {
        return Responses.success(LevelHolderDto.of(this.increaseService.setIncreaseRunStatus(id, running)));
    }

    @PostMapping("/find/id/{id}/increase/finish")
    public ResponseEntity<Response<LevelHolderDto>> finishIncrease(
        @PathVariable UUID id
    ) {
        return Responses.success(LevelHolderDto.of(this.increaseService.finishIncrease(id)));
    }

    @PostMapping("/find/id/{id}/experience")
    public ResponseEntity<Response<LevelHolderDto>> setExperience(
        @PathVariable UUID id,
        @RequestBody ExperienceSetRequest request
    ) {
        return Responses.success(LevelHolderDto.of(this.increaseService.setExperience(id, request.getExperience(), request.getLevel(), request.getLevelIncreases())));
    }

}
