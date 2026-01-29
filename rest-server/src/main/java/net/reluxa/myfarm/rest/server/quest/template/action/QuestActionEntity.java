package net.reluxa.myfarm.rest.server.quest.template.action;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.quest.template.QuestAction;
import net.reluxa.myfarm.quest.template.QuestActionType;

import java.util.UUID;

@Data
@NoArgsConstructor
@Entity
@Table(name = "quest_action")
public class QuestActionEntity implements QuestAction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestActionType type;

    @Column
    private Integer conditionAmount;

    @Column
    private String conditionData;
}
