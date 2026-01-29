package net.reluxa.myfarm.rest.server.quest.helper.controller;

import lombok.RequiredArgsConstructor;
import net.reluxa.myfarm.quest.helper.QuestHelperTypeDefinitionDto;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperTypeDefinitionEntity;
import net.reluxa.myfarm.rest.server.quest.helper.service.QuestHelperTypeDefinitionService;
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
@RequestMapping("/api/v1/quests/helper-types")
@RequiredArgsConstructor
public class QuestHelperTypeDefinitionController {

    private final QuestHelperTypeDefinitionService questHelperTypeDefinitionService;

    @PostMapping
    public QuestHelperTypeDefinitionEntity createQuestHelperTypeDefinition(@RequestBody QuestHelperTypeDefinitionDto questHelperTypeDefinition) {
        return questHelperTypeDefinitionService.createQuestHelperTypeDefinition(questHelperTypeDefinition);
    }

    @GetMapping
    public List<QuestHelperTypeDefinitionEntity> getAllQuestHelperTypeDefinitions() {
        return questHelperTypeDefinitionService.getAllQuestHelperTypeDefinitions();
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestHelperTypeDefinitionEntity> getQuestHelperTypeDefinitionById(@PathVariable UUID id) {
        QuestHelperTypeDefinitionEntity questHelperTypeDefinition = questHelperTypeDefinitionService.getQuestHelperTypeDefinitionById(id);
        if (questHelperTypeDefinition != null) {
            return ResponseEntity.ok(questHelperTypeDefinition);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestHelperTypeDefinitionEntity> updateQuestHelperTypeDefinition(@PathVariable UUID id, @RequestBody QuestHelperTypeDefinitionDto questHelperTypeDefinition) {
        QuestHelperTypeDefinitionEntity updatedQuestHelperTypeDefinition = questHelperTypeDefinitionService.updateQuestHelperTypeDefinition(id, questHelperTypeDefinition);
        if (updatedQuestHelperTypeDefinition != null) {
            return ResponseEntity.ok(updatedQuestHelperTypeDefinition);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestHelperTypeDefinition(@PathVariable UUID id) {
        questHelperTypeDefinitionService.deleteQuestHelperTypeDefinition(id);
        return ResponseEntity.noContent().build();
    }
}
