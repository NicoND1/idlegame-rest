package net.reluxa.myfarm.rest.server.quest.helper;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.quest.helper.QuestHelperContext;

import java.util.UUID;

@Data
@NoArgsConstructor
@Entity
@Table(name = "quest_helper_context")
public class QuestHelperContextEntity implements QuestHelperContext {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(targetEntity = QuestHelperTypeDefinitionEntity.class)
    @JoinColumn(name = "helper_type_id", nullable = false)
    private QuestHelperTypeDefinitionEntity helperType;

    @Column
    private UUID questActionId;

    @Column
    private String targetRegionName;

    @Column
    private String messageKey;
}
