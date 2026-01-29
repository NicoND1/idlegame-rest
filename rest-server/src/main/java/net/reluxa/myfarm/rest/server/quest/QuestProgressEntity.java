package net.reluxa.myfarm.rest.server.quest;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.quest.QuestProgress;

import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "quest_progress")
@Data
@NoArgsConstructor
public class QuestProgressEntity implements QuestProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private Date timeCreated;

    @Version
    @Column(nullable = false)
    private Integer version;

    @Column(nullable = false, name = "quest_key")
    private String key;

    @Column(nullable = false)
    private double currentValue;

    @Column(nullable = false)
    private double targetValue;

    @ManyToOne
    @JoinColumn(name = "quest_entity_id", nullable = false)
    private QuestEntity quest;
}
