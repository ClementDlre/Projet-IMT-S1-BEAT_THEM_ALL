package fr.imt.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import fr.imt.Main;
import fr.imt.map.Map;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class Json {
    public static String loadJSONFromResources(String fileName) {
        try (InputStream inputStream = Json.class.getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                System.err.println("File not found: " + fileName);
                return null;
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Map getMapFromJson(int i) {
        String jsonFileName = "map_" + i + ".json";
        String jsonContent = loadJSONFromResources(jsonFileName);

        if (jsonContent != null) {
            ObjectMapper objectMapper = new ObjectMapper();
            try {
                Map map = objectMapper.readValue(jsonContent, Map.class);
                return map;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.err.println("Failed to load JSON file.");
        }
        return null;
    }
}
