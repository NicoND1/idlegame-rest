package net.reluxa.myfarm.rest.server.profile.controller.v1;

import net.reluxa.myfarm.profile.ProfileDto;
import net.reluxa.myfarm.profile.session.ProfileSessionDto;
import net.reluxa.myfarm.rest.response.Response;
import net.reluxa.myfarm.rest.response.Responses;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import net.reluxa.myfarm.rest.server.profile.service.ProfileCreateService;
import net.reluxa.myfarm.rest.server.profile.service.ProfileService;
import net.reluxa.myfarm.rest.server.profile.session.service.ProfileSessionFindService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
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
@RequestMapping(DefaultMapping.V1 + "/profile")
public class ProfileController {
    private final ProfileService profileService;
    private final ProfileCreateService profileCreateService;
    private final ProfileSessionFindService sessionFindService;

    @Autowired
    public ProfileController(ProfileService profileService, ProfileCreateService profileCreateService, ProfileSessionFindService sessionFindService) {
        this.profileService = profileService;
        this.profileCreateService = profileCreateService;
        this.sessionFindService = sessionFindService;
    }

    @GetMapping("/find/owner/{owner}")
    public ResponseEntity<List<ProfileDto>> findForOwner(
        @PathVariable UUID owner
    ) {
        return ResponseEntity.ok(this.profileService.findForOwner(owner).stream()
            .map(ProfileDto::of)
            .toList());
    }

    @GetMapping("/find/id/{id}")
    public ResponseEntity<Response<ProfileDto>> findById(
        @PathVariable UUID id
    ) {
        return this.profileService.findById(id)
            .map(ProfileDto::of)
            .map(Responses::success)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/create/{owner}")
    public ResponseEntity<Response<ProfileDto>> create(
        @PathVariable UUID owner
    ) {
        return Responses.success(ProfileDto.of(this.profileCreateService.create(owner)));
    }

    @PostMapping("/find/id/{id}/name")
    public ResponseEntity<Response<ProfileDto>> rename(
        @PathVariable UUID id,
        @RequestBody String name
    ) {
        return Responses.success(ProfileDto.of(this.profileService.rename(id, name)));
    }

    @DeleteMapping("/find/id/{id}")
    public ResponseEntity<Void> delete(
        @PathVariable UUID id
    ) {
        this.profileService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/find/id/{id}/session/active")
    public ResponseEntity<Response<ProfileSessionDto>> findActiveSession(
        @PathVariable UUID id
    ) {
        return this.sessionFindService.findActive(id)
            .map(ProfileSessionDto::of)
            .map(Responses::success)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/find/id/{id}/sessions")
    public ResponseEntity<List<ProfileSessionDto>> findSessions(
        @PathVariable UUID id
    ) {
        return ResponseEntity.ok(this.sessionFindService.findByProfile(id).stream()
            .map(ProfileSessionDto::of)
            .toList());
    }
}
