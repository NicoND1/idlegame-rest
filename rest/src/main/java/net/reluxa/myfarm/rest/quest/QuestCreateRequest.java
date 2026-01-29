package net.reluxa.myfarm.rest.quest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.quest.QuestProgressDto;
import net.reluxa.myfarm.quest.QuestType;
import net.reluxa.myfarm.resource.ResourceStakeDto;
import org.jetbrains.annotations.Nullable;

import java.util.Date;
import java.util.List;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestCreateRequest {
    private String name;
    private QuestType type;
    private @Nullable Date timeScheduledDeletion;
    private List<QuestProgressDto> progress;
    private ResourceStakeDto stake;
    private @Nullable Double expReward;
}
