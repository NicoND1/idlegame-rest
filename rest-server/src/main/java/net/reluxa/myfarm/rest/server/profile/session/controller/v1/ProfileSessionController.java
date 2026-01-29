package net.reluxa.myfarm.rest.server.profile.session.controller.v1;

import jakarta.persistence.EntityNotFoundException;
import net.reluxa.myfarm.profile.session.ProfileSessionDto;
import net.reluxa.myfarm.rest.profile.session.ProfileSessionCreateRequest;
import net.reluxa.myfarm.rest.response.Response;
import net.reluxa.myfarm.rest.response.Responses;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import net.reluxa.myfarm.rest.server.profile.session.queue.service.SessionQueueWorkService;
import net.reluxa.myfarm.rest.server.profile.session.service.ProfileSessionFindService;
import net.reluxa.myfarm.rest.server.profile.session.service.ProfileSessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@RestController
@RequestMapping(DefaultMapping.V1 + "/profile/session")
public class ProfileSessionController {
    private final ProfileSessionService sessionService;
    private final ProfileSessionFindService sessionFindService;
    private final SessionQueueWorkService queueWorkService;

    @Autowired
    public ProfileSessionController(ProfileSessionService sessionService, ProfileSessionFindService sessionFindService, SessionQueueWorkService queueWorkService) {
        this.sessionService = sessionService;
        this.sessionFindService = sessionFindService;
        this.queueWorkService = queueWorkService;
    }

    @PostMapping("/create")
    public ResponseEntity<Response<ProfileSessionDto>> create(
        @RequestBody ProfileSessionCreateRequest request
    ) {
        return Responses.success(ProfileSessionDto.of(this.sessionService.create(request.getProfileId(), request.getMember())));
    }

    @PostMapping("/find/id/{id}/finish-load")
    public ResponseEntity<Response<Void>> finishLoad(
        @PathVariable UUID id
    ) {
        this.sessionService.finishLoad(id);
        return Responses.emptySuccess();
    }

    @DeleteMapping("/find/id/{id}")
    public ResponseEntity<Response<Void>> delete(
        @PathVariable UUID id,
        @RequestHeader Integer endTick
    ) {
        this.sessionService.delete(id, endTick);
        return Responses.emptySuccess();
    }

    @GetMapping("/find/id/{id}")
    public ResponseEntity<Response<ProfileSessionDto>> find(
        @PathVariable UUID id
    ) {
        return Responses.success(ProfileSessionDto.of(this.sessionFindService.find(id).orElseThrow(EntityNotFoundException::new)));
    }

    @PostMapping("/queue/work")
    public ResponseEntity<Void> workQueue() {
        this.queueWorkService.work();
        return ResponseEntity.ok().build();
    }
}
