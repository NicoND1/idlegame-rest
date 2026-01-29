package net.reluxa.myfarm.rest.response;

import net.maybemc.meybee.api.Meybee;
import net.maybemc.meybee.api.json.GsonProvider;

/**
 * @author Nico_ND1
 */
public class ResponseModule {
    public static void configureGson() {
        GsonProvider gsonProvider = Meybee.getInstance().getProvider(GsonProvider.class);
        gsonProvider.registerConsumer(gsonBuilder -> {
            gsonBuilder
                .registerTypeAdapter(Response.class, new ResponseGson<>(ResponseDto.class))
                .registerTypeAdapter(ProfileResponse.class, new ResponseGson<>(ProfileResponseDto.class))
                .registerTypeAdapter(ResourceTransferResponse.class, new ResponseGson<>(ResourceTransferResponseDto.class))
                .registerTypeAdapter(ProfileAndResourceTransferResponse.class, new ResponseGson<>(ProfileAndResourceTransferResponseDto.class));
        });
    }
}
