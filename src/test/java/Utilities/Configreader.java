package Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configreader {

	private static Properties properties;

    public static void loadProperties() {

        properties = new Properties();

        try (FileInputStream file = new FileInputStream("src/test/resources/config.properties")) 
        {
            properties.load(file);
        } 
        
        catch (IOException e) {
            throw new RuntimeException(
                "Unable to load config.properties", e);
        }

    }
    
    public static String getProperty(String key) {

        if (properties == null) {
            loadProperties();
     
        }

        String value = properties.getProperty(key);

        if (value == null) {
            throw new RuntimeException(
                "Property not found: " + key);
        }

        return value.trim();
    }
    
}
