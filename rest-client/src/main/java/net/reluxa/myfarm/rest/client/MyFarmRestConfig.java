package net.reluxa.myfarm.rest.client;

import lombok.Getter;
import net.maybemc.meybee.api.json.Config;
import net.maybemc.meybee.api.json.DefaultConfig;

/**
 * @author Nico_ND1
 */
@Getter
@Config(filePath = "*/myfarm/rest-connection")
public class MyFarmRestConfig implements DefaultConfig {
    private String baseUrl;

    @Override
    public void setDefaultValues() {
        this.baseUrl = "http://127.0.0.1:42069/api/v1/";
    }
}
