package net.reluxa.myfarm.rest.client;

import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public interface RestClient {
    @NotNull <C extends RestConsumer> C consumer(@NotNull Class<C> consumerClass);
}
