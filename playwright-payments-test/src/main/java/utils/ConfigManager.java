package utils;

import io.github.cdimascio.dotenv.Dotenv;

public class ConfigManager {

    private static final Dotenv dotenv = Dotenv.configure()
            .directory("src/test/resources/config")
            .load();

    public static String get(String key) {
        return dotenv.get(key);
    }
}