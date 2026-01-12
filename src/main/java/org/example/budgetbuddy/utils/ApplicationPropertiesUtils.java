package org.example.budgetbuddy.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ApplicationPropertiesUtils {
    private static final Properties prop = new Properties();

    static {
        InputStream input = ApplicationPropertiesUtils.class.getClassLoader().getResourceAsStream("application.properties");
        if (input == null) {
            throw new RuntimeException("Sorry, unable to find application.properties");
        }

        try {
            prop.load(input);
            input.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getProperty(final String key) {
        return prop.getProperty(key);
    }
}
