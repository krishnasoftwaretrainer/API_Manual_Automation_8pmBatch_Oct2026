package config;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
public class ConfigReader {

    private static Properties properties;

    // Load properties file
    static {

        properties = new Properties();

        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {

                throw new RuntimeException(
                        "config.properties file not found in src/test/resources");
            }

            properties.load(input);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to load config.properties file", e);
        }
    }

    // Read property value using key
    public static String getProperty(String key) {

        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {

            throw new RuntimeException(
                    "Property not found or empty: " + key);
        }

        return value.trim();
    }
}


