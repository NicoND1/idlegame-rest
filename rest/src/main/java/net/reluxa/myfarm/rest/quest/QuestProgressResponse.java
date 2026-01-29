package net.reluxa.myfarm.rest.quest;

import net.reluxa.myfarm.rest.response.ResourceTransferResponse;
import net.reluxa.myfarm.rest.response.Response;

/**
 * @author Nico_ND1
 */
public interface QuestProgressResponse<T> extends Response<T>, ResourceTransferResponse<T> {
    boolean isCompleted();
}
