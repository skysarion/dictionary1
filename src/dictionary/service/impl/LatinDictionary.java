package dictionary.service.impl;

public class LatinDictionary extends AbstractDictionary {

    @Override
    protected boolean isValidKey(String key) {
        return key.matches("[a-zA-Z]{4}");
    }
}