package modul05Laba.prototype;

import java.util.HashMap;
import java.util.Map;

public class DocumentManager {
    private final Map<String, Document> registry = new HashMap<>();

    public void register(String key, Document prototype) {
        registry.put(key, prototype);
    }

    public Document createFrom(String key) {
        Document proto = registry.get(key);
        if (proto == null) throw new IllegalArgumentException("No prototype for key: " + key);
        return proto.clone();
    }
}
