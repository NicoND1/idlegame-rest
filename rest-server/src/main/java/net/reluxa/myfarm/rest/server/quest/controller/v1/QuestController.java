package net.reluxa.myfarm.rest.server.quest.controller.v1;

import lombok.extern.slf4j.Slf4j;
import net.reluxa.myfarm.quest.QuestDto;
import net.reluxa.myfarm.quest.QuestProfileDto;
import net.reluxa.myfarm.rest.quest.QuestCollectRequest;
import net.reluxa.myfarm.rest.quest.QuestCreateRequest;
import net.reluxa.myfarm.rest.quest.QuestProfileUpdateRequest;
import net.reluxa.myfarm.rest.quest.QuestProgressRequest;
import net.reluxa.myfarm.rest.response.Response;
import net.reluxa.myfarm.rest.server.controller.DefaultMapping;
import net.reluxa.myfarm.rest.server.quest.service.QuestFindService;
import net.reluxa.myfarm.rest.server.quest.service.QuestProgressService;
import net.reluxa.myfarm.rest.server.quest.service.QuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Slf4j
@RestController
@RequestMapping(DefaultMapping.V1)
public class QuestController {
    private final QuestService service;
    private final QuestFindService findService;
    private final QuestProgressService progressService;

    @Autowired
    public QuestController(QuestService service, QuestFindService findService, QuestProgressService progressService) {
        this.service = service;
        this.findService = findService;
        this.progressService = progressService;
    }

    @PostMapping("/profile/find/id/{profileId}/quests")
    public ResponseEntity<QuestDto> create(
        @PathVariable UUID profileId,
        @RequestBody QuestCreateRequest createRequest
    ) {
        return ResponseEntity.ok(QuestDto.of(this.service.create(profileId, createRequest)));
    }

    @PostMapping("/quest/find/id/{questId}/progress")
    public ResponseEntity<Response<QuestDto>> progress(
        @PathVariable UUID questId,
        @RequestBody QuestProgressRequest progressRequest
    ) {
        return this.progressService.progress(questId, progressRequest).toOkResponse();
    }

    @PostMapping("/quest/find/id/{questId}/collect")
    public ResponseEntity<Response<QuestDto>> collect(
        @PathVariable UUID questId,
        @RequestBody QuestCollectRequest collectRequest
    ) {
        log.info("Collect request received for questId {}: {}", questId, collectRequest);
        return this.progressService.collect(questId, collectRequest).toOkResponse();
    }

    @PostMapping("/quest/find/id/{questId}/cancel")
    public ResponseEntity<Response<QuestDto>> cancel(
        @PathVariable UUID questId
    ) {
        return this.progressService.cancel(questId).toOkResponse();
    }

    @DeleteMapping("/quest/find/id/{questId}")
    public ResponseEntity<Void> delete(
        @PathVariable UUID questId
    ) {
        this.service.delete(questId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/profile/find/id/{profileId}/quests")
    public ResponseEntity<QuestProfileDto> find(
        @PathVariable UUID profileId
    ) {
        return ResponseEntity.ok(QuestProfileDto.of(this.findService.findByProfile(profileId)));
    }

    @PutMapping("/quest/profile/find/id/{questProfileId}")
    public ResponseEntity<Void> update(
        @PathVariable UUID questProfileId,
        @RequestBody QuestProfileUpdateRequest updateRequest
    ) {
        this.service.update(questProfileId, updateRequest);
        return ResponseEntity.ok().build();
    }
}
