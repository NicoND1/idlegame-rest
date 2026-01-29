package net.reluxa.myfarm.rest.server.quest;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.quest.Quest;
import net.reluxa.myfarm.quest.QuestProfile;
import net.reluxa.myfarm.rest.server.actor.ActorEntity;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Nico_ND1
 */
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "quest_profile")
@Data
@NoArgsConstructor
public class QuestProfileEntity extends ActorEntity implements QuestProfile, Serializable {
    @Version
    @Column(nullable = false)
    private Integer version;

    @OneToMany(mappedBy = "questProfile", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuestEntity> quests;

    @Column
    private Boolean tutorialWanted;

    @Column(nullable = false)
    private boolean tutorialFinished;

    @Column(nullable = false)
    private boolean storyFinished;

    @Column(nullable = false)
    private boolean tipsEnabled;

    @Override
    public @NotNull List<Quest> getQuests() {
        return this.quests.stream().map(Quest.class::cast).collect(Collectors.toList());
    }

    public @NotNull List<QuestEntity> getQuestEntities() {
        return this.quests;
    }
}
