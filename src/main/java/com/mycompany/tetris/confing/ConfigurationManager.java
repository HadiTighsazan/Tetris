package com.mycompany.tetris.confing;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


public class ConfigurationManager {
    private static ConfigurationManager instance;
    private ConfigData config;
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final File configFile = new File("config.json");

    private ConfigurationManager() {
        loadConfig();
    }


    public static synchronized ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }

    private void loadConfig() {
        if (configFile.exists()) {
            try (FileReader reader = new FileReader(configFile)) {
                config = gson.fromJson(reader, ConfigData.class);
            } catch (IOException e) {
                throw new RuntimeException("Failed to read config.json", e);
            }
        } else {
            config = ConfigData.defaultConfig();
            saveConfig();
        }
    }


    public synchronized void saveConfig() {
        try (FileWriter writer = new FileWriter(configFile)) {
            gson.toJson(config, writer);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write config.json", e);
        }
    }

    public ConfigData getConfig() {
        return config;
    }
}
