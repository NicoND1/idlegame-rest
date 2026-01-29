package net.reluxa.myfarm.rest.server.booster.controller.v1;

import lombok.extern.slf4j.Slf4j;
import net.reluxa.myfarm.booster.BoosterDto;
import net.reluxa.myfarm.rest.booster.CreateBoosterRequest;
import net.reluxa.myfarm.rest.booster.ProlongBoosterRequest;
import net.reluxa.myfarm.rest.response.Response;
import net.reluxa.myfarm.rest.server.booster.service.BoosterService;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Slf4j
@RestController
@RequestMapping(DefaultMapping.V1)
public class BoosterController {
    private final BoosterService service;

    @Autowired
    public BoosterController(BoosterService service) {
        this.service = service;
    }

    @PostMapping("/profile/find/id/{profileId}/booster")
    public ResponseEntity<Response<BoosterDto>> create(
        @PathVariable UUID profileId,
        @RequestBody CreateBoosterRequest request
    ) {
        return this.service.create(profileId, request).toOkResponse();
    }

    @GetMapping("/profile/find/id/{profileId}/booster")
    public ResponseEntity<List<BoosterDto>> findProfileBoosters(@PathVariable UUID profileId) {
        return ResponseEntity.ok(this.service.findByProfile(profileId));
    }

    @PostMapping("/booster/find/id/{boosterId}/prolong")
    public ResponseEntity<Response<BoosterDto>> prolong(
        @PathVariable UUID boosterId,
        @RequestBody ProlongBoosterRequest request
    ) {
        return this.service.prolong(boosterId, request).toOkResponse();
    }

    @PostMapping("/booster/find/id/{boosterId}/finish")
    public ResponseEntity<Void> finish(
        @PathVariable UUID boosterId
    ) {
        this.service.finish(boosterId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/booster/find/id/{boosterId}/set-duration")
    public ResponseEntity<BoosterDto> setDuration(
        @PathVariable UUID boosterId,
        @RequestBody long duration
    ) {
        return ResponseEntity.ok(this.service.setDuration(boosterId, duration));
    }
}
