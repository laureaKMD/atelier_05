package persistence;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import model.Ouvrier;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class OuvrierRepository {
    private final String filePath;
    private final Gson gson;

    public OuvrierRepository(String filePath) {
        this.filePath = filePath;
        GsonBuilder builder = new GsonBuilder().setPrettyPrinting();
        builder.registerTypeAdapter(Ouvrier.class, new OuvrierAdapter());
        this.gson = builder.create();
    }

    public List<Ouvrier> loadAll() {
        try {
            if (!Files.exists(Paths.get(filePath))) {
                return new ArrayList<>();
            }
            try (Reader reader = new FileReader(filePath)) {
                Type listType = new TypeToken<List<Ouvrier>>() {}.getType();
                List<Ouvrier> list = gson.fromJson(reader, listType);
                return list != null ? list : new ArrayList<>();
            }
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public boolean saveAll(List<Ouvrier> ouvriers) {
        try (Writer writer = new FileWriter(filePath)) {
            gson.toJson(ouvriers, writer);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
