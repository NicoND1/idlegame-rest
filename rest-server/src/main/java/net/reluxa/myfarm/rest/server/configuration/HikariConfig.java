package net.reluxa.myfarm.rest.server.configuration;

import net.maybemc.meybee.api.Meybee;
import net.maybemc.meybee.api.database.Database;
import net.maybemc.meybee.api.database.DatabaseProvider;
import net.maybemc.meybee.common.database.HikariDatabase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;

/**
 * @author Nico_ND1
 */
@Configuration
@DependsOn("myFarmMeybee")
public class HikariConfig {
    @Bean
    @Profile("production")
    public DataSource dataSource() {
        Database myfarm = Meybee.getInstance().getProvider(DatabaseProvider.class).getDatabase("myfarm");
        if (myfarm instanceof HikariDatabase hikariDatabase) {
            return hikariDatabase.getDataSource();
        }
        throw new IllegalStateException("Meybee database is not a HikariDatabase");
    }
}
