package module05homework.singleton;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ConfigurationManager {

    private static ConfigurationManager instance;

    private Map<String, String> settings = new HashMap<>();

    private ConfigurationManager() {}


    public static synchronized ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }

    public void loadSettings(String fileName) {
        try (InputStream input = new FileInputStream(fileName)) {
            Properties prop = new Properties();
            prop.load(input);
            for (String key : prop.stringPropertyNames()) {
                settings.put(key, prop.getProperty(key));
            }
            System.out.println("Настройки успешно загружены из файла: " + fileName);
        } catch (IOException e) {
            System.out.println("Ошибка загрузки настроек: " + e.getMessage());
        }
    }

    public void saveSettings(String fileName) {
        try (OutputStream output = new FileOutputStream(fileName)) {
            Properties prop = new Properties();
            prop.putAll(settings);
            prop.store(output, "Application Settings");
            System.out.println("Настройки сохранены в файл: " + fileName);
        } catch (IOException e) {
            System.out.println("Ошибка сохранения настроек: " + e.getMessage());
        }
    }

    public void setSetting(String key, String value) {
        settings.put(key, value);
    }

    public String getSetting(String key) {
        return settings.get(key);
    }

    public void printAllSettings() {
        System.out.println("=== Текущие настройки ===");
        for (Map.Entry<String, String> entry : settings.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
