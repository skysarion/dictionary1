package dictionary.service.impl;

public class NumericDictionary extends AbstractDictionary {

    @Override
    protected boolean isValidKey(String key) {
        return key.matches("\\d{5}");
    }
}