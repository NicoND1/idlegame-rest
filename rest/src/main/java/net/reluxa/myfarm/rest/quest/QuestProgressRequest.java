package net.reluxa.myfarm.rest.quest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestProgressRequest {
    private boolean automaticCollect;
    private boolean automaticDeleteOnComplete;
    private Map<String, Double> progressIncreaseValues;
    private Map<String, Double> progressSetValues;
}
