package com.achintya.automation.config;

import com.achintya.automation.constants.FrameworkConstants;
import com.achintya.automation.exceptions.ConfigurationException;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private final Properties properties;
    private static ConfigReader instance;

    private ConfigReader() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(FrameworkConstants.CONFIG_FILE_PATH)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new ConfigurationException("unable to load configuration file.", e);
        }
    }

    public static ConfigReader getInstance() {
        if(instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    public String getBrowser() {
        return getProperty("browser");
    }

    public String getUrl() {
        return getProperty("url");
    }

    public String getUsername() {
        return getProperty("username");
    }

    public String getPassword() {
        return getProperty("password");
    }

    public String getProperty(String key) {
        String value =  properties.getProperty(key);
        if(value == null || value.isBlank()) {
            throw new ConfigurationException(key + " not found in config.properties");
        }
        return value;
    }
}
