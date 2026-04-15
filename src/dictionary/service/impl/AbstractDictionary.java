package dictionary.service.impl;

import dictionary.model.DictionaryEntry;
import dictionary.service.DictionaryService;

import java.io.*;
import java.util.*;

public abstract class AbstractDictionary implements DictionaryService {
    protected Map<String, String> map = new HashMap<>();

    protected abstract boolean isValidKey(String key);

    @Override
    public void add(String key, String value) {
        if (!isValidKey(key)) {
            throw new IllegalArgumentException("Неверный формат ключа");
        }
        map.put(key, value);
    }

    @Override
    public void remove(String key) {
        map.remove(key);
    }

    @Override
    public DictionaryEntry find(String key) {
        if (map.containsKey(key)) {
            return new DictionaryEntry(key, map.get(key));
        }
        return null;
    }

    @Override
    public List<DictionaryEntry> getAll() {
        List<DictionaryEntry> list = new ArrayList<>();
        for (var entry : map.entrySet()) {
            list.add(new DictionaryEntry(entry.getKey(), entry.getValue()));
        }
        return list;
    }

    @Override
    public void loadFromFile(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("=");
                add(parts[0], parts[1]);
            }
        } catch (Exception e) {
            System.out.println("Ошибка загрузки файла");
        }
    }

    @Override
    public void saveToFile(String path) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (var entry : map.entrySet()) {
                bw.write(entry.getKey() + "=" + entry.getValue());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Ошибка сохранения файла");
        }
    }
}