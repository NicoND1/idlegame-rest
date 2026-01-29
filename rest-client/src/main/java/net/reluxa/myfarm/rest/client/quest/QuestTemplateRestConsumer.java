package net.reluxa.myfarm.rest.client.quest;

import net.reluxa.myfarm.quest.template.QuestTemplateDto;
import org.jetbrains.annotations.NotNull;
import reactor.core.publisher.Flux;

/**
 * @author Nico_ND1
 */
public interface QuestTemplateRestConsumer {
    @NotNull Flux<QuestTemplateDto> findAll();
}
