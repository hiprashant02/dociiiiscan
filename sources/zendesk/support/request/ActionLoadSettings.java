package zendesk.support.request;

import aj.a;
import aj.f;
import bj.g;
import com.zendesk.logger.Logger;
import zendesk.core.AnonymousIdentity;
import zendesk.core.AuthenticationProvider;
import zendesk.core.Identity;
import zendesk.support.SupportSdkSettings;
import zendesk.support.SupportSettingsProvider;
import zendesk.support.request.AsyncMiddleware;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.GetState;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ActionLoadSettings implements AsyncMiddleware.AsyncAction {
    private final ActionFactory actionFactory;
    private final AuthenticationProvider authProvider;
    private final SupportSettingsProvider settingsProvider;

    /* renamed from: zendesk.support.request.ActionLoadSettings$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 extends f<SupportSdkSettings> {
        final /* synthetic */ AsyncMiddleware.Callback val$callback;
        final /* synthetic */ Dispatcher val$dispatcher;

        AnonymousClass1(Dispatcher dispatcher, AsyncMiddleware.Callback callback) {
            this.val$dispatcher = dispatcher;
            this.val$callback = callback;
        }

        @Override // aj.f
        public void onError(a aVar) {
            Logger.k("RequestActivity", "Error loading settings. Error: '%s'", aVar.getReason());
            this.val$dispatcher.dispatch(ActionLoadSettings.this.actionFactory.loadSettingsError(aVar));
            this.val$callback.done();
        }

        @Override // aj.f
        public void onSuccess(SupportSdkSettings supportSdkSettings) {
            this.val$dispatcher.dispatch(ActionLoadSettings.this.actionFactory.loadSettingsSuccess(ActionLoadSettings.this.constructSettings(supportSdkSettings)));
            this.val$callback.done();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActionLoadSettings(ActionFactory actionFactory, SupportSettingsProvider supportSettingsProvider, AuthenticationProvider authenticationProvider) {
        this.actionFactory = actionFactory;
        this.settingsProvider = supportSettingsProvider;
        this.authProvider = authenticationProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StateSettings constructSettings(SupportSdkSettings supportSdkSettings) {
        Identity identity = this.authProvider.getIdentity();
        if (identity instanceof AnonymousIdentity) {
            AnonymousIdentity anonymousIdentity = (AnonymousIdentity) identity;
            return StateSettings.fromSupportSettings(supportSdkSettings, g.b(anonymousIdentity.getEmail()), g.b(anonymousIdentity.getName()));
        }
        return StateSettings.fromSupportSettings(supportSdkSettings, true, true);
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void actionQueued(Dispatcher dispatcher, GetState getState) {
        dispatcher.dispatch(this.actionFactory.loadSettings());
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void execute(Dispatcher dispatcher, GetState getState, AsyncMiddleware.Callback callback) {
        this.settingsProvider.getSettings(new AnonymousClass1(dispatcher, callback));
    }
}
