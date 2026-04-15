package dictionary.service;

import dictionary.model.DictionaryEntry;
import java.util.List;

public interface DictionaryService {
    void loadFromFile(String path);
    void saveToFile(String path);

    void add(String key, String value);
    void remove(String key);
    DictionaryEntry find(String key);

    List<DictionaryEntry> getAll();
}