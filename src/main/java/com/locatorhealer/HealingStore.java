package com.locatorhealer;

import java.io.*;
import java.util.*;
import com.fasterxml.jackson.databind.ObjectMapper;

public class HealingStore {
    private static final String FILE_PATH = "healingMap.json";
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static void saveMapping(String oldLocator, String newLocator) {
        try {
            Map<String, String> map = loadAll();
            map.put(oldLocator, newLocator);
            MAPPER.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_PATH), map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Map<String, String> loadAll() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new HashMap<>();
            return MAPPER.readValue(file, Map.class);
        } catch (IOException e) {
            return new HashMap<>();
        }
    }
}
