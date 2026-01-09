package zendesk.core;

import zendesk.core.Settings;
/* loaded from: classes5.dex */
public class SettingsPack<E extends Settings> {
    private CoreSettings coreSettings;
    private E settings;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SettingsPack(CoreSettings coreSettings, E e10) {
        this.coreSettings = coreSettings;
        this.settings = e10;
    }

    public CoreSettings getCoreSettings() {
        return this.coreSettings;
    }

    public E getSettings() {
        return this.settings;
    }
}
