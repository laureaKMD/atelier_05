package persistence;

import com.google.gson.*;
import model.*;

import java.lang.reflect.Type;

/**
 * Sérialiseur / Désérialiseur pour gérer le polymorphisme de Ouvrier.
 * Ajoute un champ "type" lors de la sérialisation et l'utilise pour la désérialisation.
 */
public class OuvrierAdapter implements JsonSerializer<Ouvrier>, JsonDeserializer<Ouvrier> {

    private static final String TYPE_FIELD = "type";

    @Override
    public JsonElement serialize(Ouvrier src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject obj = context.serialize(src, src.getClass()).getAsJsonObject();
        if (src instanceof model.Macon) {
            obj.addProperty(TYPE_FIELD, "Macon");
        } else if (src instanceof model.Menuisier) {
            obj.addProperty(TYPE_FIELD, "Menuisier");
        } else if (src instanceof model.Electricien) {
            obj.addProperty(TYPE_FIELD, "Electricien");
        } else if (src instanceof model.Plombier) {
            obj.addProperty(TYPE_FIELD, "Plombier");
        } else {
            obj.addProperty(TYPE_FIELD, "Ouvrier");
        }
        return obj;
    }

    @Override
    public Ouvrier deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        JsonObject obj = json.getAsJsonObject();
        String type = obj.has(TYPE_FIELD) ? obj.get(TYPE_FIELD).getAsString() : "Ouvrier";
        switch (type) {
            case "Macon":
                return context.deserialize(obj, Macon.class);
            case "Menuisier":
                return context.deserialize(obj, Menuisier.class);
            case "Electricien":
                return context.deserialize(obj, Electricien.class);
            case "Plombier":
                return context.deserialize(obj, Plombier.class);
            default:
                return context.deserialize(obj, Ouvrier.class);
        }
    }
}
