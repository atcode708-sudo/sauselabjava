package utils;

import org.json.JSONObject;
import java.nio.file.*;

public class JsonUtils {

    public static JSONObject read(String path) {
        try {
            return new JSONObject(
                new String(Files.readAllBytes(Paths.get(path)))
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}