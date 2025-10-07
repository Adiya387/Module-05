package module05Prac.gameproto;

import java.util.HashMap;
import java.util.Map;

public class CharacterRegistry {
    private final Map<String, Character> registry = new HashMap<>();

    public void register(String key, Character prototype) { registry.put(key, prototype); }

    public Character create(String key) {
        Character p = registry.get(key);
        if (p == null) throw new IllegalArgumentException("Нет прототипа: " + key);
        return p.clone();
    }
}
