package zendesk.core;

import com.google.gson.i;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public interface SettingsStorage {
    boolean areSettingsUpToDate(long j10, TimeUnit timeUnit);

    void clear();

    Map<String, i> getRawSettings();

    <E> E getSettings(String str, Class<E> cls);

    boolean hasStoredSettings();

    void storeRawSettings(Map<String, i> map);
}
