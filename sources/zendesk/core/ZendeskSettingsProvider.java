package zendesk.core;

import aj.a;
import aj.d;
import aj.f;
import android.content.Context;
import com.google.gson.i;
import com.zendesk.logger.Logger;
import dp.x;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ZendeskSettingsProvider implements SettingsProvider, SdkSettingsProviderInternal {
    private static final String LOG_TAG = "ZendeskSdkSettingsProvi";
    static final int SDK_SETTINGS_MAX_AGE_HOURS = 1;
    private final ActionHandlerRegistry actionHandlerRegistry;
    private final String applicationId;
    private final Context context;
    private final CoreSettingsStorage coreSettingsStorage;
    private final Serializer serializer;
    private final SdkSettingsService settingsService;
    private final SettingsStorage settingsStorage;
    private final ZendeskLocaleConverter zendeskLocaleConverter;

    /* renamed from: zendesk.core.ZendeskSettingsProvider$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 extends f<Map<String, i>> {
        final /* synthetic */ f val$callback;

        AnonymousClass1(f fVar) {
            this.val$callback = fVar;
        }

        @Override // aj.f
        public void onError(a aVar) {
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(ZendeskSettingsProvider.this.coreSettingsStorage.getCoreSettings());
            }
        }

        @Override // aj.f
        public void onSuccess(Map<String, i> map) {
            ZendeskSettingsProvider.this.actionHandlerRegistry.updateSettings(map);
            ZendeskSettingsProvider.this.settingsStorage.storeRawSettings(map);
            if (this.val$callback != null) {
                this.val$callback.onSuccess(ZendeskSettingsProvider.this.extractCoreSettings(map));
            }
        }
    }

    /* renamed from: zendesk.core.ZendeskSettingsProvider$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 extends f<Map<String, i>> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ String val$key;
        final /* synthetic */ Class val$sdkSettingsClass;

        AnonymousClass2(f fVar, String str, Class cls) {
            this.val$callback = fVar;
            this.val$key = str;
            this.val$sdkSettingsClass = cls;
        }

        @Override // aj.f
        public void onError(a aVar) {
            if (this.val$callback == null) {
                return;
            }
            if (ZendeskSettingsProvider.this.settingsStorage.hasStoredSettings()) {
                this.val$callback.onSuccess(new SettingsPack(ZendeskSettingsProvider.this.coreSettingsStorage.getCoreSettings(), (Settings) ZendeskSettingsProvider.this.settingsStorage.getSettings(this.val$key, this.val$sdkSettingsClass)));
                return;
            }
            this.val$callback.onError(aVar);
        }

        @Override // aj.f
        public void onSuccess(Map<String, i> map) {
            ZendeskSettingsProvider.this.actionHandlerRegistry.updateSettings(map);
            ZendeskSettingsProvider.this.settingsStorage.storeRawSettings(map);
            if (this.val$callback != null) {
                this.val$callback.onSuccess(new SettingsPack(ZendeskSettingsProvider.this.extractCoreSettings(map), (Settings) ZendeskSettingsProvider.this.serializer.deserialize(map.get(this.val$key), this.val$sdkSettingsClass)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskSettingsProvider(SdkSettingsService sdkSettingsService, SettingsStorage settingsStorage, CoreSettingsStorage coreSettingsStorage, ActionHandlerRegistry actionHandlerRegistry, Serializer serializer, ZendeskLocaleConverter zendeskLocaleConverter, String str, Context context) {
        this.settingsService = sdkSettingsService;
        this.settingsStorage = settingsStorage;
        this.coreSettingsStorage = coreSettingsStorage;
        this.actionHandlerRegistry = actionHandlerRegistry;
        this.serializer = serializer;
        this.zendeskLocaleConverter = zendeskLocaleConverter;
        this.applicationId = str;
        this.context = context;
    }

    private void getSettingsInternal(Locale locale, f<Map<String, i>> fVar) {
        this.settingsService.getSettings(this.zendeskLocaleConverter.toHelpCenterLocaleString(locale), this.applicationId).f(new d(fVar));
    }

    CoreSettings extractCoreSettings(Map<String, i> map) {
        i iVar;
        if (map == null) {
            iVar = null;
        } else {
            iVar = map.get("core");
        }
        CoreSettings coreSettings = (CoreSettings) this.serializer.deserialize(iVar, CoreSettings.class);
        if (coreSettings != null) {
            return coreSettings;
        }
        return ZendeskCoreSettingsStorage.DEFAULT_CORE_SETTINGS;
    }

    @Override // zendesk.core.SdkSettingsProviderInternal
    public BlipsSettings getBlipsSettings() {
        return this.coreSettingsStorage.getBlipsSettings();
    }

    @Override // zendesk.core.SettingsProvider
    public void getCoreSettings(f<CoreSettings> fVar) {
        if (!this.settingsStorage.areSettingsUpToDate(1L, TimeUnit.HOURS)) {
            getSettingsInternal(DeviceInfo.getCurrentLocale(this.context), new AnonymousClass1(fVar));
        } else if (fVar != null) {
            fVar.onSuccess(this.coreSettingsStorage.getCoreSettings());
        }
    }

    @Override // zendesk.core.SettingsProvider
    public <E extends Settings> void getSettingsForSdk(String str, Class<E> cls, f<SettingsPack<E>> fVar) {
        if (this.settingsStorage.areSettingsUpToDate(1L, TimeUnit.HOURS)) {
            if (fVar != null) {
                fVar.onSuccess(new SettingsPack<>(this.coreSettingsStorage.getCoreSettings(), (Settings) this.settingsStorage.getSettings(str, cls)));
                this.actionHandlerRegistry.updateSettings(this.settingsStorage.getRawSettings());
                return;
            }
            return;
        }
        getSettingsInternal(DeviceInfo.getCurrentLocale(this.context), new AnonymousClass2(fVar, str, cls));
    }

    @Override // zendesk.core.SdkSettingsProviderInternal
    public CoreSettings getCoreSettings() {
        if (this.settingsStorage.areSettingsUpToDate(1L, TimeUnit.HOURS)) {
            return this.coreSettingsStorage.getCoreSettings();
        }
        Map<String, i> settingsInternal = getSettingsInternal(DeviceInfo.getCurrentLocale(this.context));
        if (settingsInternal.isEmpty()) {
            return new CoreSettings(new Date(0L), null);
        }
        this.actionHandlerRegistry.updateSettings(settingsInternal);
        this.settingsStorage.storeRawSettings(settingsInternal);
        return extractCoreSettings(settingsInternal);
    }

    private Map<String, i> getSettingsInternal(Locale locale) {
        try {
            x<Map<String, i>> execute = this.settingsService.getSettings(this.zendeskLocaleConverter.toHelpCenterLocaleString(locale), this.applicationId).execute();
            if (execute.a() != null) {
                return new HashMap(execute.a());
            }
            return new HashMap(0);
        } catch (IOException unused) {
            Logger.e(LOG_TAG, "Settings retrieval failed, returning empty map.", new Object[0]);
            return new HashMap(0);
        }
    }
}
