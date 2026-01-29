package net.reluxa.myfarm.rest.server.quest.template.condition.controller;

import net.reluxa.myfarm.quest.template.QuestConditionDto;
import net.reluxa.myfarm.rest.server.quest.template.condition.service.QuestConditionService;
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
@RequestMapping("/api/v1/quests/conditions")
public class QuestConditionController {
    private final QuestConditionService questConditionService;

    @Autowired
    public QuestConditionController(QuestConditionService questConditionService) {
        this.questConditionService = questConditionService;
    }

    @PostMapping
    public QuestConditionDto createQuestCondition(@RequestBody QuestConditionDto questCondition) {
        return QuestConditionDto.of(questConditionService.createQuestCondition(questCondition));
    }

    @GetMapping
    public List<QuestConditionDto> getAllQuestConditions() {
        return questConditionService.getAllQuestConditions().stream().map(QuestConditionDto::of).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestConditionDto> getQuestConditionById(@PathVariable UUID id) {
        return ResponseEntity.ok(QuestConditionDto.of(this.questConditionService.getQuestConditionById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestConditionDto> updateQuestCondition(@PathVariable UUID id, @RequestBody QuestConditionDto questCondition) {
        return ResponseEntity.ok(QuestConditionDto.of(this.questConditionService.updateQuestCondition(id, questCondition)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestCondition(@PathVariable UUID id) {
        questConditionService.deleteQuestCondition(id);
        return ResponseEntity.noContent().build();
    }
}
