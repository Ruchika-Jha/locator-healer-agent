package com.locatorhealer;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class HealingConfig {
    private static final Properties props = new Properties();

    static {
        try {
            String rootPath = System.getProperty("user.dir");
            FileInputStream fis = new FileInputStream(rootPath + "/healer.properties");
            props.load(fis);
        } catch (IOException e) {
            System.out.println("[LocatorHealer] healer.properties not found in project root. Using defaults.");
        }
    }

    public static double getSimilarityThreshold() {
        return Double.parseDouble(props.getProperty("similarity.threshold", "0.75"));
    }

    public static int getMaxHealingAttempts() {
        return Integer.parseInt(props.getProperty("max.healing.attempts", "3"));
    }

    public static boolean isAutoUpdateEnabled() {
        return Boolean.parseBoolean(props.getProperty("auto.update.locators", "true"));
    }

    public static boolean isHealingLogsEnabled() {
        return Boolean.parseBoolean(props.getProperty("healing.logs.enabled", "true"));
    }

    public static String getHealedLocatorsFile() {
        return props.getProperty("healed.locators.file", "healed_locators.json");
    }
}
