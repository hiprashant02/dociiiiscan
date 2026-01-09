package zendesk.core;

import aj.f;
/* loaded from: classes5.dex */
public interface SettingsProvider {
    void getCoreSettings(f<CoreSettings> fVar);

    <E extends Settings> void getSettingsForSdk(String str, Class<E> cls, f<SettingsPack<E>> fVar);
}
