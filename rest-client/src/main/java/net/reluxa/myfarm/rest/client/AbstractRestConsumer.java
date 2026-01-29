package net.reluxa.myfarm.rest.client;

import org.jetbrains.annotations.NotNull;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.lang.reflect.InvocationTargetException;

/**
 * @author Nico_ND1
 */
public class AbstractRestConsumer implements RestConsumer {
    private final WebClient client;

    public AbstractRestConsumer(@NotNull WebClient client) {
        this.client = client;
    }

    @Override
    public @NotNull WebClient client() {
        return this.client;
    }

    protected @NotNull Mono<? extends Throwable> error(@NotNull Class<? extends Throwable> clazz) {
        Throwable throwable;
        try {
            throwable = clazz.getConstructor().newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException |
                 NoSuchMethodException e) {
            return Mono.error(new RuntimeException("Couldn't create throwable for " + clazz.getName(), e));
        }
        return Mono.error(throwable);
    }
}
