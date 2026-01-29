package net.reluxa.myfarm.rest.server.quest.template.action.controller;

import net.reluxa.myfarm.quest.template.QuestActionDto;
import net.reluxa.myfarm.rest.server.quest.template.action.service.QuestActionService;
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
@RequestMapping("/api/v1/quests/actions")
public class QuestActionController {
    private final QuestActionService questActionService;

    @Autowired
    public QuestActionController(QuestActionService questActionService) {
        this.questActionService = questActionService;
    }

    @PostMapping
    public QuestActionDto createQuestAction(@RequestBody QuestActionDto questAction) {
        return QuestActionDto.of(questActionService.createQuestAction(questAction));
    }

    @GetMapping
    public List<QuestActionDto> getAllQuestActions() {
        return questActionService.getAllQuestActions().stream().map(QuestActionDto::of).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestActionDto> getQuestActionById(@PathVariable UUID id) {
        return ResponseEntity.ok(QuestActionDto.of(this.questActionService.getQuestActionById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestActionDto> updateQuestAction(@PathVariable UUID id, @RequestBody QuestActionDto questAction) {
        return ResponseEntity.ok(QuestActionDto.of(this.questActionService.updateQuestAction(id, questAction)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestAction(@PathVariable UUID id) {
        questActionService.deleteQuestAction(id);
        return ResponseEntity.noContent().build();
    }
}
