package config;

import java.util.Properties;

public class AppConfig {
    private static AppConfig instance;
    private Properties settings = new Properties();

    private AppConfig() {}

    public static synchronized AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public void setValue(String key, String value) {
        settings.setProperty(key, value);
    }

    public String getValue(String key) {
        return settings.getProperty(key);
    }
}