package net.reluxa.myfarm.rest.server.resource.offer.controller;

import net.reluxa.myfarm.resource.offer.ResourceOfferRestrictionDto;
import net.reluxa.myfarm.rest.resource.offer.ResourceOfferConsumeRequest;
import net.reluxa.myfarm.rest.response.ResourceTransferResponse;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import net.reluxa.myfarm.rest.server.resource.offer.service.ResourceOfferRestrictionService;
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
@RestController
@RequestMapping(DefaultMapping.V1)
public class ResourceOfferRestrictionController {
    private final ResourceOfferRestrictionService restrictionService;

    @Autowired
    public ResourceOfferRestrictionController(ResourceOfferRestrictionService restrictionService) {
        this.restrictionService = restrictionService;
    }

    @GetMapping("/profile/find/id/{profileId}/resource/offer/restriction")
    public ResponseEntity<List<ResourceOfferRestrictionDto>> findAll(
        @PathVariable UUID profileId
    ) {
        return ResponseEntity.ok(this.restrictionService.listAll(profileId).stream()
            .map(ResourceOfferRestrictionDto::of)
            .toList());
    }

    @PostMapping("/resource/offer/consume")
    public ResponseEntity<ResourceTransferResponse<ResourceOfferRestrictionDto>> consume(
        @RequestBody ResourceOfferConsumeRequest consumeRequest
    ) {
        return ResponseEntity.ok(this.restrictionService.consume(consumeRequest));
    }
}
