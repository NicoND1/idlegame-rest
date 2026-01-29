package net.reluxa.myfarm.rest.server.quest.template.controller;

import net.reluxa.myfarm.quest.template.QuestTemplateDto;
import net.reluxa.myfarm.rest.server.quest.template.service.QuestTemplateService;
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
@RequestMapping("/api/v1/quests/templates")
public class QuestTemplateController {
    private final QuestTemplateService questTemplateService;

    @Autowired
    public QuestTemplateController(QuestTemplateService questTemplateService) {
        this.questTemplateService = questTemplateService;
    }

    @PostMapping
    public QuestTemplateDto createQuestTemplate(@RequestBody QuestTemplateDto questTemplate) {
        return QuestTemplateDto.of(questTemplateService.createQuestTemplate(questTemplate));
    }

    @GetMapping
    public List<QuestTemplateDto> getAllQuestTemplates() {
        return questTemplateService.getAllQuestTemplates().stream().map(QuestTemplateDto::of).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestTemplateDto> getQuestTemplateById(@PathVariable UUID id) {
        return ResponseEntity.ok(QuestTemplateDto.of(this.questTemplateService.getQuestTemplateById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestTemplateDto> updateQuestTemplate(@PathVariable UUID id, @RequestBody QuestTemplateDto questTemplate) {
        return ResponseEntity.ok(QuestTemplateDto.of(this.questTemplateService.updateQuestTemplate(id, questTemplate)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestTemplate(@PathVariable UUID id) {
        questTemplateService.deleteQuestTemplate(id);
        return ResponseEntity.noContent().build();
    }
}
