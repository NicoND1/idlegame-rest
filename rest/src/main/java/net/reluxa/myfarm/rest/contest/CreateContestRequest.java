package net.reluxa.myfarm.rest.contest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.reluxa.myfarm.contest.ContestStakeDto;

import java.util.Date;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateContestRequest {
    private Date timeToEnd;
    private ContestStakeDto stake;
}
