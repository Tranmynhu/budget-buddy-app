package org.example.budgetbuddy.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ApplicationPropertiesUtils {
    private static final Properties prop = new Properties();

    static {
        try (InputStream input = ApplicationPropertiesUtils.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                System.out.println("Sorry, unable to find application.properties");
            } else {
                prop.load(input);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static String getProperty(final String key) {
        return prop.getProperty(key);
    }
}
