package zendesk.core;

import aj.b;
import aj.d;
import aj.f;
import bj.g;
import com.zendesk.logger.Logger;
import dp.x;
import java.io.IOException;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ZendeskPushRegistrationProvider implements PushRegistrationProvider, PushRegistrationProviderInternal {
    private static final String LOG_TAG = "PushRegistrationProvider";
    private static final d.b<PushRegistrationResponseWrapper, String> PUSH_RESPONSE_EXTRACTOR = new AnonymousClass4();
    private final BlipsCoreProvider blipsProvider;
    private final IdentityManager identityManager;
    private final Locale locale;
    private final PushDeviceIdStorage pushIdStorage;
    private final PushRegistrationService pushService;
    private final SettingsProvider settingsProvider;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.core.ZendeskPushRegistrationProvider$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends PassThroughErrorZendeskCallback<CoreSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ String val$identifier;
        final /* synthetic */ TokenType val$tokenType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(f fVar, f fVar2, String str, TokenType tokenType) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$identifier = str;
            this.val$tokenType = tokenType;
        }

        @Override // zendesk.core.PassThroughErrorZendeskCallback, aj.f
        public void onSuccess(CoreSettings coreSettings) {
            AuthenticationType authentication = coreSettings.getAuthentication();
            if (authentication == null) {
                f fVar = this.val$callback;
                if (fVar != null) {
                    fVar.onError(new b("Authentication type is null."));
                    return;
                }
                return;
            }
            ZendeskPushRegistrationProvider zendeskPushRegistrationProvider = ZendeskPushRegistrationProvider.this;
            PushRegistrationRequest pushRegistrationRequest = zendeskPushRegistrationProvider.getPushRegistrationRequest(this.val$identifier, zendeskPushRegistrationProvider.locale, authentication, this.val$tokenType);
            if (ZendeskPushRegistrationProvider.this.hasNoStoredAccessToken()) {
                ZendeskPushRegistrationProvider.this.storePendingPushRegistrationRequest(pushRegistrationRequest, this.val$callback);
            } else {
                ZendeskPushRegistrationProvider.this.sendPushRegistrationRequest(pushRegistrationRequest, this.val$callback);
            }
        }
    }

    /* renamed from: zendesk.core.ZendeskPushRegistrationProvider$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 extends PassThroughErrorZendeskCallback<Void> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ Long val$userId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(f fVar, Long l10, f fVar2) {
            super(fVar);
            this.val$userId = l10;
            this.val$callback = fVar2;
        }

        @Override // zendesk.core.PassThroughErrorZendeskCallback, aj.f
        public void onSuccess(Void r32) {
            ZendeskPushRegistrationProvider.this.pushIdStorage.removeRegisteredDeviceId();
            ZendeskPushRegistrationProvider.this.blipsProvider.corePushDisabled(this.val$userId);
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(r32);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.core.ZendeskPushRegistrationProvider$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 extends PassThroughErrorZendeskCallback<String> {
        final /* synthetic */ f val$callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(f fVar, f fVar2) {
            super(fVar);
            this.val$callback = fVar2;
        }

        @Override // zendesk.core.PassThroughErrorZendeskCallback, aj.f
        public void onSuccess(String str) {
            ZendeskPushRegistrationProvider.this.onSuccessfulRegistration(str);
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(str);
            }
        }
    }

    /* renamed from: zendesk.core.ZendeskPushRegistrationProvider$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass4 implements d.b<PushRegistrationResponseWrapper, String> {
        AnonymousClass4() {
        }

        @Override // aj.d.b
        public String extract(PushRegistrationResponseWrapper pushRegistrationResponseWrapper) {
            return (pushRegistrationResponseWrapper == null || pushRegistrationResponseWrapper.getRegistrationResponse() == null || !g.b(pushRegistrationResponseWrapper.getRegistrationResponse().getIdentifier())) ? "" : pushRegistrationResponseWrapper.getRegistrationResponse().getIdentifier();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public enum TokenType {
        Identifier(null),
        UrbanAirshipChannelId("urban_airship_channel_id");
        
        final String name;

        TokenType(String str) {
            this.name = str;
        }

        String getName() {
            return this.name;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskPushRegistrationProvider(PushRegistrationService pushRegistrationService, IdentityManager identityManager, SettingsProvider settingsProvider, BlipsCoreProvider blipsCoreProvider, PushDeviceIdStorage pushDeviceIdStorage, Locale locale) {
        this.pushService = pushRegistrationService;
        this.identityManager = identityManager;
        this.settingsProvider = settingsProvider;
        this.blipsProvider = blipsCoreProvider;
        this.pushIdStorage = pushDeviceIdStorage;
        this.locale = locale;
    }

    private boolean checkForStoredPushRegistration(String str, f<String> fVar) {
        if (!g.b(str)) {
            if (fVar != null) {
                fVar.onError(new b("Invalid identifier provided."));
            }
            Logger.k(LOG_TAG, "Invalid identifier provided.", new Object[0]);
            return true;
        } else if (this.pushIdStorage.hasRegisteredDeviceId() && str.equals(this.pushIdStorage.getRegisteredDeviceId())) {
            if (fVar != null) {
                fVar.onSuccess(str);
            }
            Logger.b(LOG_TAG, "Skipping registration because device is already registered with this ID.", new Object[0]);
            return true;
        } else {
            if (this.pushIdStorage.hasRegisteredDeviceId()) {
                this.pushIdStorage.removeRegisteredDeviceId();
                Logger.b(LOG_TAG, "Removing stored push registration response because a new one has been provided.", new Object[0]);
            }
            return false;
        }
    }

    private void getAuthTypeAndRequest(String str, TokenType tokenType, f<String> fVar) {
        if (checkForStoredPushRegistration(str, fVar)) {
            return;
        }
        this.settingsProvider.getCoreSettings(new AnonymousClass1(fVar, fVar, str, tokenType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PushRegistrationRequest getPushRegistrationRequest(String str, Locale locale, AuthenticationType authenticationType, TokenType tokenType) {
        PushRegistrationRequest pushRegistrationRequest = new PushRegistrationRequest();
        pushRegistrationRequest.setIdentifier(str);
        pushRegistrationRequest.setLocale(bj.d.d(locale));
        if (tokenType == TokenType.UrbanAirshipChannelId) {
            pushRegistrationRequest.setTokenType(tokenType.name);
        }
        if (AuthenticationType.ANONYMOUS == authenticationType) {
            pushRegistrationRequest.setSdkGuid(this.identityManager.getSdkGuid());
        }
        return pushRegistrationRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasNoStoredAccessToken() {
        if (this.identityManager.getStoredAccessTokenAsBearerToken() == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSuccessfulRegistration(String str) {
        this.pushIdStorage.storeRegisteredDeviceId(str);
        this.pushIdStorage.removePushRegistrationRequest();
        this.blipsProvider.corePushEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPushRegistrationRequest(PushRegistrationRequest pushRegistrationRequest, f<String> fVar) {
        this.pushService.registerDevice(new PushRegistrationRequestWrapper(pushRegistrationRequest)).f(new d(new AnonymousClass3(fVar, fVar), PUSH_RESPONSE_EXTRACTOR));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storePendingPushRegistrationRequest(PushRegistrationRequest pushRegistrationRequest, f<String> fVar) {
        this.pushIdStorage.storePushRegistrationRequest(pushRegistrationRequest);
        if (fVar != null) {
            fVar.onSuccess(pushRegistrationRequest.getIdentifier());
        }
    }

    @Override // zendesk.core.PushRegistrationProvider
    public boolean isRegisteredForPush() {
        return this.pushIdStorage.hasRegisteredDeviceId();
    }

    @Override // zendesk.core.PushRegistrationProvider
    public void registerWithDeviceIdentifier(String str, f<String> fVar) {
        getAuthTypeAndRequest(str, TokenType.Identifier, fVar);
    }

    @Override // zendesk.core.PushRegistrationProvider
    public void registerWithUAChannelId(String str, f<String> fVar) {
        getAuthTypeAndRequest(str, TokenType.UrbanAirshipChannelId, fVar);
    }

    @Override // zendesk.core.PushRegistrationProvider
    public void unregisterDevice(f<Void> fVar) {
        String registeredDeviceId = this.pushIdStorage.getRegisteredDeviceId();
        Long userId = this.identityManager.getUserId();
        if (registeredDeviceId != null) {
            this.pushService.unregisterDevice(registeredDeviceId).f(new d(new AnonymousClass2(fVar, userId, fVar)));
        }
    }

    @Override // zendesk.core.PushRegistrationProviderInternal
    public String sendPushRegistrationRequest(PushRegistrationRequest pushRegistrationRequest) {
        try {
            x<PushRegistrationResponseWrapper> execute = this.pushService.registerDevice(new PushRegistrationRequestWrapper(pushRegistrationRequest)).execute();
            if (execute.a() == null || execute.a().getRegistrationResponse() == null) {
                return "";
            }
            String identifier = execute.a().getRegistrationResponse().getIdentifier();
            onSuccessfulRegistration(identifier);
            return identifier;
        } catch (IOException e10) {
            Logger.d(LOG_TAG, "Push registration request failed.", e10, new Object[0]);
            return "";
        }
    }
}
