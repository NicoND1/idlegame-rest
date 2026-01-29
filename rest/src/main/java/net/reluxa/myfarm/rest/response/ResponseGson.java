package net.reluxa.myfarm.rest.response;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import lombok.AllArgsConstructor;

import java.lang.reflect.Type;

/**
 * @author Nico_ND1
 */
@AllArgsConstructor
public class ResponseGson<T extends Response<T>> implements JsonDeserializer<Response<T>>, JsonSerializer<T> {
    private final Class<T> responseClass;

    @Override
    public Response<T> deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return jsonDeserializationContext.deserialize(jsonElement, this.responseClass);
    }

    @Override
    public JsonElement serialize(T t, Type type, JsonSerializationContext jsonSerializationContext) {
        return jsonSerializationContext.serialize(t, this.responseClass);
    }
}
