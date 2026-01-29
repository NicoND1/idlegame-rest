package net.reluxa.myfarm.rest.client;

import org.jetbrains.annotations.NotNull;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * @author Nico_ND1
 */
public interface RestConsumer {
    @NotNull WebClient client();
}
