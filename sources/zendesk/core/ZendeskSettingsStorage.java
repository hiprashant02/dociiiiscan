package zendesk.core;

import bj.g;
import com.google.gson.i;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
class ZendeskSettingsStorage implements SettingsStorage {
    private static final String LAST_UPDATE = "last_settings_update";
    private static final String RAWSETTTINGS_KEYSET = "rawsettings_keyset";
    private final BaseStorage settingsStorage;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskSettingsStorage(BaseStorage baseStorage) {
        this.settingsStorage = baseStorage;
    }

    @Override // zendesk.core.SettingsStorage
    public boolean areSettingsUpToDate(long j10, TimeUnit timeUnit) {
        Long l10;
        synchronized (this.settingsStorage) {
            l10 = (Long) this.settingsStorage.get(LAST_UPDATE, Long.class);
        }
        if (l10 == null || l10.longValue() == -1) {
            return false;
        }
        if (System.currentTimeMillis() - l10.longValue() >= TimeUnit.MILLISECONDS.convert(j10, timeUnit)) {
            return false;
        }
        return true;
    }

    @Override // zendesk.core.SettingsStorage
    public void clear() {
        synchronized (this.settingsStorage) {
            this.settingsStorage.clear();
        }
    }

    @Override // zendesk.core.SettingsStorage
    public Map<String, i> getRawSettings() {
        HashMap hashMap;
        synchronized (this.settingsStorage) {
            hashMap = new HashMap();
            Set<String> set = (Set) this.settingsStorage.get(RAWSETTTINGS_KEYSET, Set.class);
            if (set != null) {
                for (String str : set) {
                    if (str != null) {
                        hashMap.put(str, (i) this.settingsStorage.get(str, i.class));
                    }
                }
            }
        }
        return hashMap;
    }

    @Override // zendesk.core.SettingsStorage
    public <E> E getSettings(String str, Class<E> cls) {
        E e10;
        synchronized (this.settingsStorage) {
            e10 = (E) this.settingsStorage.get(str, cls);
        }
        return e10;
    }

    @Override // zendesk.core.SettingsStorage
    public boolean hasStoredSettings() {
        boolean b10;
        synchronized (this.settingsStorage) {
            b10 = g.b(this.settingsStorage.get(LAST_UPDATE));
        }
        return b10;
    }

    @Override // zendesk.core.SettingsStorage
    public void storeRawSettings(Map<String, i> map) {
        synchronized (this.settingsStorage) {
            this.settingsStorage.put(LAST_UPDATE, Long.valueOf(System.currentTimeMillis()));
            for (Map.Entry<String, i> entry : map.entrySet()) {
                this.settingsStorage.put(entry.getKey(), entry.getValue());
            }
            this.settingsStorage.put(RAWSETTTINGS_KEYSET, map.keySet());
        }
    }
}
