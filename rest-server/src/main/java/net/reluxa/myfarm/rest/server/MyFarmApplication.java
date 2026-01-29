package net.reluxa.myfarm.rest.server;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * @author Nico_ND1
 */
@SpringBootApplication
@EnableJpaRepositories
@EnableCaching
public class MyFarmApplication {
}
