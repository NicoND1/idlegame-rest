package net.reluxa.myfarm.rest.server.actor.house.controller.v1;

import net.reluxa.myfarm.actor.house.HouseDto;
import net.reluxa.myfarm.rest.server.actor.house.service.HouseService;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@RestController
@RequestMapping(DefaultMapping.V1)
public class HouseController {
    private final HouseService houseService;

    @Autowired
    public HouseController(HouseService houseService) {
        this.houseService = houseService;
    }

    @PostMapping("/profile/find/id/{profileId}/houses/{name}")
    public ResponseEntity<HouseDto> create(
        @PathVariable UUID profileId,
        @PathVariable String name
    ) {
        return ResponseEntity.ok(HouseDto.of(this.houseService.create(profileId, name)));
    }

    @GetMapping("/profile/find/id/{profileId}/houses")
    public ResponseEntity<List<HouseDto>> find(
        @PathVariable UUID profileId
    ) {
        return ResponseEntity.ok(this.houseService.findByProfile(profileId)
            .stream()
            .map(HouseDto::of)
            .toList());
    }
}
