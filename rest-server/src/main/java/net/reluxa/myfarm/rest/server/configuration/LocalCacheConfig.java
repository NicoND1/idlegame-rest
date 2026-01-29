package net.reluxa.myfarm.rest.server.configuration;

import org.springframework.cache.CacheManager;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author Nico_ND1
 */
@Configuration
public class LocalCacheConfig {
    @Bean("localCache")
    public CacheManager localCacheManager() {
        return new ConcurrentMapCacheManager();
    }
}
