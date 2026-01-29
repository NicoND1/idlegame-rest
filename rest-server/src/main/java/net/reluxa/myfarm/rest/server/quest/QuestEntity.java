package net.reluxa.myfarm.rest.server.quest;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.quest.Quest;
import net.reluxa.myfarm.quest.QuestProgress;
import net.reluxa.myfarm.quest.QuestStatus;
import net.reluxa.myfarm.quest.QuestType;
import net.reluxa.myfarm.rest.server.resource.ResourceStakeEntity;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table(name = "quest")
@Data
@NoArgsConstructor
public class QuestEntity implements Quest, Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private Date timeCreated;

    @Version
    @Column(nullable = false)
    private Integer version;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private QuestType type;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private QuestStatus status;

    @Column
    private Date timeScheduledDeletion;

    @OneToMany(mappedBy = "quest", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuestProgressEntity> progress;

    @OneToOne
    private ResourceStakeEntity stake;

    @Column
    private Double expReward;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quest_profile_id", nullable = false)
    private QuestProfileEntity questProfile;

    @Override
    public @NotNull List<QuestProgress> getProgress() {
        return this.progress.stream().map(QuestProgress.class::cast).toList();
    }

    public @NotNull List<QuestProgressEntity> getProgressEntities() {
        return this.progress;
    }
}
