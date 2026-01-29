package net.reluxa.myfarm.rest.server.quest.helper;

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
import net.reluxa.myfarm.quest.helper.QuestHelperType;
import net.reluxa.myfarm.quest.helper.QuestHelperTypeDefinition;

import java.util.UUID;

@Data
@NoArgsConstructor
@Entity
@Table(name = "quest_helper_type")
public class QuestHelperTypeDefinitionEntity implements QuestHelperTypeDefinition {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestHelperType typeName;

    @Column(nullable = false)
    private boolean targetRegionName;

    @Column(nullable = false)
    private boolean messageKey;
}
