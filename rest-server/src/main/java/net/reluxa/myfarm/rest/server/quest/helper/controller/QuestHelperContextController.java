package net.reluxa.myfarm.rest.server.quest.helper.controller;

import net.reluxa.myfarm.quest.helper.QuestHelperContextDto;
import net.reluxa.myfarm.rest.server.quest.helper.service.QuestHelperContextService;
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

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/quests/helper-contexts")
public class QuestHelperContextController {
    private final QuestHelperContextService questHelperContextService;

    @Autowired
    public QuestHelperContextController(QuestHelperContextService questHelperContextService) {
        this.questHelperContextService = questHelperContextService;
    }

    @PostMapping
    public QuestHelperContextDto createQuestHelperContext(@RequestBody QuestHelperContextDto questHelperContext) {
        return QuestHelperContextDto.of(questHelperContextService.createQuestHelperContext(questHelperContext));
    }

    @GetMapping
    public List<QuestHelperContextDto> getAllQuestHelperContexts() {
        return questHelperContextService.getAllQuestHelperContexts().stream().map(QuestHelperContextDto::of).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestHelperContextDto> getQuestHelperContextById(@PathVariable UUID id) {
        return ResponseEntity.ok(QuestHelperContextDto.of(this.questHelperContextService.getQuestHelperContextById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestHelperContextDto> updateQuestHelperContext(@PathVariable UUID id, @RequestBody QuestHelperContextDto questHelperContext) {
        return ResponseEntity.ok(QuestHelperContextDto.of(this.questHelperContextService.updateQuestHelperContext(id, questHelperContext)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestHelperContext(@PathVariable UUID id) {
        questHelperContextService.deleteQuestHelperContext(id);
        return ResponseEntity.noContent().build();
    }
}
