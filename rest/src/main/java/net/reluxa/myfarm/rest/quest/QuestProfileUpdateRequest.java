package net.reluxa.myfarm.rest.quest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class QuestProfileUpdateRequest {
    private Boolean tutorialWanted;
    private Boolean tutorialFinished;
    private Boolean storyFinished;
}
