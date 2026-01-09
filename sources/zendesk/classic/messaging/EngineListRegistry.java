package zendesk.classic.messaging;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
/* loaded from: classes5.dex */
public enum EngineListRegistry {
    INSTANCE;
    
    private final Map<String, List<c>> enginesRegistry = new HashMap();

    EngineListRegistry() {
    }

    public String register(List<c> list) {
        String uuid = UUID.randomUUID().toString();
        this.enginesRegistry.put(uuid, list);
        return uuid;
    }

    public List<c> retrieveEngineList(String str) {
        return this.enginesRegistry.remove(str);
    }
}
