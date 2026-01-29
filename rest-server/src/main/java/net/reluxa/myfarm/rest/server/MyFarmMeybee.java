package net.reluxa.myfarm.rest.server;

import lombok.extern.log4j.Log4j2;
import net.maybemc.meybee.api.Meybee;
import net.maybemc.meybee.api.MeybeeInstanceHolder;
import net.maybemc.meybee.api.database.DatabaseProvider;
import net.maybemc.meybee.api.json.GsonProvider;
import net.maybemc.meybee.api.protocol.Packet;
import net.maybemc.meybee.api.protocol.PacketRegistry;
import net.maybemc.meybee.api.protocol.PacketSender;
import net.maybemc.meybee.api.protocol.ProtocolConfig;
import net.maybemc.meybee.api.protocol.client.PacketClient;
import net.maybemc.meybee.common.CommonMeybee;
import net.maybemc.meybee.common.database.HikariDatabaseProvider;
import net.reluxa.myfarm.MyFarmPackets;
import net.reluxa.myfarm.rest.server.profile.service.DefaultProfileConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;
import java.io.IOException;

/**
 * @author Nico_ND1
 */
@Log4j2
@Configuration
public class MyFarmMeybee extends CommonMeybee {
    @Value("${myfarm.meybee.protocol.enabled:false}")
    private String packetEnabled;
    @Value("${myfarm.meybee.profile.config.enabled:false}")
    private String profileConfigEnabled;

    public MyFarmMeybee() {
        if (Meybee.getInstance() == null) {
            MeybeeInstanceHolder.setMeybee(this);
        }

        boot();
    }

    private void boot() {
        try {
            this.registerProvider(GsonProvider.class, new GsonProvider());

            File meybeeFile = new File("meybee");
            DatabaseProvider databaseProvider = new HikariDatabaseProvider(new File(meybeeFile, "database"));
            databaseProvider.loadDatabases();
            this.registerProvider(DatabaseProvider.class, databaseProvider);
        } catch (Throwable e) {
            log.error("Failed to boot MyFarmMeybee", e);
        }
    }

    @Bean
    public DefaultProfileConfig profileConfig() {
        if ("true".equals(this.profileConfigEnabled)) {
            return loadProfileConfig();
        }

        DefaultProfileConfig config = new DefaultProfileConfig();
        config.setDefaultValues();
        return config;
    }

    private DefaultProfileConfig loadProfileConfig() {
        try {
            return Meybee.getInstance().getProvider(GsonProvider.class).preLoadAndGetConfig(DefaultProfileConfig.class);
        } catch (IOException | InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Bean
    public PacketSender packetSender() {
        if ("true".equals(this.packetEnabled)) {
            return createPacketClient();
        }

        log.info("Packet client is disabled");
        return new PacketSender() {
            @Override
            public PacketRegistry getPacketRegistry() {
                throw new IllegalStateException();
            }

            @Override
            public void addGroup(String s) {
                throw new IllegalStateException();
            }

            @Override
            public boolean hasGroup(String s) {
                return false;
            }

            @Override
            public void sendPacket(Packet packet) {
                // nothing
            }
        };
    }

    private PacketClient createPacketClient() {
        log.info("Starting packet client server");

        PacketRegistry packetRegistry = new PacketRegistry();
        packetRegistry.registerDefaultPackets();
        packetRegistry.registerDefaultTranslators();
        MyFarmPackets.register(packetRegistry);

        ProtocolConfig protocolConfig;
        try {
            protocolConfig = Meybee.getInstance().getProvider(GsonProvider.class).preLoadAndGetConfig(ProtocolConfig.class);
        } catch (IOException | InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        PacketClient packetClient = new PacketClient("myfarm", protocolConfig.getHost(), protocolConfig.getPort(), packetRegistry);
        packetClient.start();

        Meybee.getInstance().registerProvider(packetClient);
        return packetClient;
    }
}
