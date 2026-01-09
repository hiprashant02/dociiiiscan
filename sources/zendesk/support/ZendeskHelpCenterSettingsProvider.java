package zendesk.support;

import aj.a;
import aj.f;
import com.zendesk.logger.Logger;
import java.util.Locale;
import zendesk.core.SettingsPack;
import zendesk.core.SettingsProvider;
import zendesk.core.ZendeskLocaleConverter;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ZendeskHelpCenterSettingsProvider implements HelpCenterSettingsProvider {
    private static final String HELP_CENTER_KEY = "help_center";
    private static final String LOG_TAG = "HelpCenterSettingsProvider";
    private final Locale deviceLocale;
    private final ZendeskLocaleConverter localeConverter;
    private final SettingsProvider sdkSettingsProvider;

    /* renamed from: zendesk.support.ZendeskHelpCenterSettingsProvider$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 extends f<SettingsPack<HelpCenterSettings>> {
        final /* synthetic */ f val$callback;

        AnonymousClass1(f fVar) {
            this.val$callback = fVar;
        }

        @Override // aj.f
        public void onError(a aVar) {
            if (this.val$callback != null) {
                Logger.b(ZendeskHelpCenterSettingsProvider.LOG_TAG, "Returning default Help Center Settings.", new Object[0]);
                this.val$callback.onSuccess(HelpCenterSettings.defaultSettings());
            }
        }

        @Override // aj.f
        public void onSuccess(SettingsPack<HelpCenterSettings> settingsPack) {
            ZendeskHelpCenterSettingsProvider.this.logIfLocaleNotAvailable(settingsPack.getSettings());
            Logger.b(ZendeskHelpCenterSettingsProvider.LOG_TAG, "Successfully retrieved Help Center Settings", new Object[0]);
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(settingsPack.getSettings());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskHelpCenterSettingsProvider(SettingsProvider settingsProvider, ZendeskLocaleConverter zendeskLocaleConverter, Locale locale) {
        this.sdkSettingsProvider = settingsProvider;
        this.localeConverter = zendeskLocaleConverter;
        this.deviceLocale = locale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logIfLocaleNotAvailable(HelpCenterSettings helpCenterSettings) {
        if (helpCenterSettings != null && helpCenterSettings.getLocale() != null) {
            String locale = helpCenterSettings.getLocale();
            String helpCenterLocaleString = this.localeConverter.toHelpCenterLocaleString(this.deviceLocale);
            if (!helpCenterLocaleString.equals(locale)) {
                Logger.k(LOG_TAG, "No support for %s, Help Center is %s in your application settings", helpCenterLocaleString, Boolean.valueOf(helpCenterSettings.isEnabled()));
            }
        }
    }

    @Override // zendesk.support.HelpCenterSettingsProvider
    public void getSettings(f<HelpCenterSettings> fVar) {
        this.sdkSettingsProvider.getSettingsForSdk(HELP_CENTER_KEY, HelpCenterSettings.class, new AnonymousClass1(fVar));
    }
}
