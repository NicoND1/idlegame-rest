package net.reluxa.myfarm.rest.server;

import net.maybemc.meybee.api.Meybee;
import net.maybemc.moogle.Moogle;
import net.maybemc.moogle.MoogleInstanceMeybee;
import net.maybemc.moogle.collector.ScheduledMoogleCollector;
import net.maybemc.moogle.objects.service.ServiceUsageSnapshotDatabaseService;
import net.maybemc.moogle.objects.service.ServiceUsageSnapshotGenerator;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

/**
 * @author Nico_ND1
 */
@Configuration
public class MyFarmMoogle {
    @Bean
    @ConditionalOnProperty(value = "myfarm.moogle.enabled", havingValue = "true")
    public Moogle enableMoogle() {
        Moogle moogle = new MoogleInstanceMeybee();
        Meybee.getInstance().registerProvider(Moogle.class, moogle);

        moogle.registerService(new ServiceUsageSnapshotDatabaseService());
        moogle.registerCollector(new ScheduledMoogleCollector<>(10L, 10L, TimeUnit.SECONDS, new ServiceUsageSnapshotGenerator("MyFarm", 128)));
        return moogle;
    }
}
