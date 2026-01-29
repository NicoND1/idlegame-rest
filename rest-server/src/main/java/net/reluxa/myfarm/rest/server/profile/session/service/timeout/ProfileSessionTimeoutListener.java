package net.reluxa.myfarm.rest.server.profile.session.service.timeout;

import lombok.extern.log4j.Log4j2;
import net.reluxa.myfarm.rest.server.profile.session.service.ProfileSessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.listener.PatternTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Service
@Profile("!dev")
@Log4j2
public class ProfileSessionTimeoutListener {
    private final ProfileSessionService sessionService;
    private final ProfileSessionTimeoutRepository timeoutRepository;

    @Autowired
    public ProfileSessionTimeoutListener(ProfileSessionService sessionService, ProfileSessionTimeoutRepository timeoutRepository) {
        this.sessionService = sessionService;
        this.timeoutRepository = timeoutRepository;
    }

    @Bean
    public RedisMessageListenerContainer sessionExpireListener(RedisConnectionFactory connectionFactory) {
        RedisMessageListenerContainer container = new RedisMessageListenerContainer();
        container.setConnectionFactory(connectionFactory);
        container.addMessageListener((message, pattern) -> {
            String expiredKey = message.toString();
            if (!expiredKey.startsWith(ProfileSessionTimeoutRepositoryImpl.sessionKeyPrefix())) {
                return;
            }

            UUID sessionId = UUID.fromString(expiredKey.split(":")[1]);
            if (!this.timeoutRepository.tryAcquireExpiryLock(sessionId)) {
                return;
            }

            Integer lastTick = this.timeoutRepository.findLastTick(sessionId).orElse(null);

            log.info("Session {} expired due to timeout with last tick {}", sessionId, lastTick);
            this.sessionService.delete(sessionId, lastTick);
        }, new PatternTopic("__keyevent@0__:expired"));
        return container;
    }
}
