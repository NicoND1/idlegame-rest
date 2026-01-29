package net.reluxa.myfarm.rest.client;

import lombok.extern.log4j.Log4j2;
import net.maybemc.meybee.api.Meybee;
import net.reluxa.myfarm.rest.EntityNotFoundException;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;

import java.lang.reflect.InvocationTargetException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author Nico_ND1
 */
@Log4j2
public class MyFarmRestClient implements RestClient {
    private final WebClient webClient;
    private final List<RestConsumer> restConsumers;

    public MyFarmRestClient(MyFarmRestConfig config) {
        this.webClient = WebClient.builder()
            .baseUrl(config.getBaseUrl())
            .exchangeStrategies(ExchangeStrategies.builder()
                .codecs(codecs -> codecs.defaultCodecs().maxInMemorySize(-1))
                .build())
            .clientConnector(new ReactorClientHttpConnector(HttpClient.create().responseTimeout(Duration.ofSeconds(5))))
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
            .defaultStatusHandler(
                HttpStatus.NOT_FOUND::equals,
                response -> Mono.error(new EntityNotFoundException())
            )
            .build();

        log.info("Created MyFarmRestClient for base-url={}.", config.getBaseUrl());
        this.restConsumers = new ArrayList<>();

        Meybee.getInstance().registerProvider(RestClient.class, this);
    }

    public @NotNull WebClient getWebClient() {
        return webClient;
    }

    @Override
    public <C extends RestConsumer> @NotNull C consumer(@NotNull Class<C> consumerClass) {
        return Objects.requireNonNull(this.restConsumers.stream()
            .filter(restConsumer -> consumerClass.isInstance(consumerClass))
            .map(consumerClass::cast)
            .findFirst()
            .orElseGet(() -> {
                C consumer = createConsumer(consumerClass);
                this.restConsumers.add(consumer);
                return consumer;
            }));
    }

    private <C extends RestConsumer> C createConsumer(@NotNull Class<C> consumerClass) {
        String className = consumerClass.getSimpleName();
        try {
            if (consumerClass.isInterface()) {
                consumerClass = (Class<C>) Class.forName(consumerClass.getName() + "Impl");
            }
            return consumerClass.getConstructor(WebClient.class).newInstance(this.webClient);
        } catch (InvocationTargetException | InstantiationException | IllegalAccessException |
                 NoSuchMethodException e) {
            throw new RuntimeException("Could not create consumer for class " + className, e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Could not infer implementation of consumer for class " + className, e);
        }
    }
}
