package net.reluxa.myfarm.rest.server.quest.template;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.quest.QuestType;
import net.reluxa.myfarm.quest.template.QuestAction;
import net.reluxa.myfarm.quest.template.QuestCondition;
import net.reluxa.myfarm.quest.helper.QuestHelperContext;
import net.reluxa.myfarm.quest.template.QuestTemplate;
import net.reluxa.myfarm.rest.server.quest.template.action.QuestActionEntity;
import net.reluxa.myfarm.rest.server.quest.template.condition.QuestConditionEntity;
import net.reluxa.myfarm.rest.server.quest.helper.QuestHelperContextEntity;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeEntity;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@Entity
@Table(name = "quest_template")
public class QuestTemplateEntity implements QuestTemplate {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @OneToOne
    private ResourceStakeEntity stake;

    @OneToMany
    private List<QuestActionEntity> actions;

    @OneToMany
    private List<QuestHelperContextEntity> helpers;

    @OneToMany
    private List<QuestConditionEntity> conditions;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestType questType;

    @Column
    private Duration lifetime;

    @Column
    private Double expReward;

    @Override
    public @NotNull String getName() {
        return name;
    }

    public @NotNull List<QuestActionEntity> getActionEntities() {
        return this.actions;
    }

    public @NotNull List<QuestAction> getActions() {
        return this.actions.stream().map(QuestAction.class::cast).toList();
    }

    public @NotNull List<QuestHelperContextEntity> getHelperEntities() {
        return this.helpers;
    }

    @Override
    public @NotNull List<QuestHelperContext> getHelpers() {
        return this.helpers.stream().map(QuestHelperContext.class::cast).toList();
    }

    public @NotNull List<QuestConditionEntity> getConditionEntities() {
        return this.conditions;
    }

    @Override
    public @NotNull List<QuestCondition> getConditions() {
        return this.conditions.stream().map(QuestCondition.class::cast).toList();
    }
}
