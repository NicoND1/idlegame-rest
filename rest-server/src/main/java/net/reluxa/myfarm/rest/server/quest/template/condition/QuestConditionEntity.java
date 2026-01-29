package net.reluxa.myfarm.rest.server.quest.template.condition;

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
import net.reluxa.myfarm.quest.template.QuestCondition;
import net.reluxa.myfarm.quest.template.QuestConditionType;

import java.util.UUID;

@Data
@NoArgsConstructor
@Entity
@Table(name = "quest_condition")
public class QuestConditionEntity implements QuestCondition {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestConditionType conditionType;

    @Column
    private String conditionValue;

    @Column
    private Long conditionAmount;

    @Column(length = 10, nullable = false)
    private String logicalOperator = "AND";
}
