package net.reluxa.myfarm.rest.client.quest;

import net.reluxa.myfarm.quest.template.QuestTemplateDto;
import net.reluxa.myfarm.rest.client.AbstractRestConsumer;
import org.jetbrains.annotations.NotNull;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

/**
 * @author Nico_ND1
 */
public class QuestTemplateRestConsumerImpl extends AbstractRestConsumer implements QuestTemplateRestConsumer {
    public QuestTemplateRestConsumerImpl(@NotNull WebClient client) {
        super(client);
    }

    @Override
    public @NotNull Flux<QuestTemplateDto> findAll() {
        return client()
            .get()
            .uri("/quests/templates")
            .retrieve()
            .bodyToFlux(QuestTemplateDto.class);
    }
}
