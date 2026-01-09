package com.microsoft.identity.common.internal.providers.oauth2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.internal.telemetry.events.UiStartEvent;
import com.microsoft.identity.common.internal.util.ProcessUtil;
import com.microsoft.identity.common.java.configuration.LibraryConfiguration;
import com.microsoft.identity.common.java.telemetry.Telemetry;
import com.microsoft.identity.common.java.ui.AuthorizationAgent;
import com.microsoft.identity.common.logging.DiagnosticContext;
import java.util.HashMap;
/* loaded from: classes4.dex */
public class AuthorizationActivityFactory {
    public static Intent getAuthorizationActivityIntent(Context context, Intent intent, String str, String str2, HashMap<String, String> hashMap, AuthorizationAgent authorizationAgent, boolean z10, boolean z11) {
        Intent intent2;
        LibraryConfiguration libraryConfiguration = LibraryConfiguration.getInstance();
        if (ProcessUtil.isBrokerProcess(context)) {
            intent2 = new Intent(context, BrokerAuthorizationActivity.class);
        } else if (libraryConfiguration.isAuthorizationInCurrentTask() && !authorizationAgent.equals(AuthorizationAgent.WEBVIEW)) {
            intent2 = new Intent(context, CurrentTaskAuthorizationActivity.class);
        } else {
            intent2 = new Intent(context, AuthorizationActivity.class);
        }
        intent2.putExtra(AuthenticationConstants.AuthorizationIntentKey.AUTH_INTENT, intent);
        intent2.putExtra(AuthenticationConstants.AuthorizationIntentKey.REQUEST_URL, str);
        intent2.putExtra(AuthenticationConstants.AuthorizationIntentKey.REDIRECT_URI, str2);
        intent2.putExtra(AuthenticationConstants.AuthorizationIntentKey.REQUEST_HEADERS, hashMap);
        intent2.putExtra(AuthenticationConstants.AuthorizationIntentKey.AUTHORIZATION_AGENT, authorizationAgent);
        intent2.putExtra(AuthenticationConstants.AuthorizationIntentKey.WEB_VIEW_ZOOM_CONTROLS_ENABLED, z11);
        intent2.putExtra(AuthenticationConstants.AuthorizationIntentKey.WEB_VIEW_ZOOM_ENABLED, z10);
        intent2.putExtra("correlation_id", DiagnosticContext.getRequestContext().get("correlation_id"));
        return intent2;
    }

    public static Fragment getAuthorizationFragmentFromStartIntent(Intent intent) {
        AuthorizationAgent authorizationAgent = (AuthorizationAgent) intent.getSerializableExtra(AuthenticationConstants.AuthorizationIntentKey.AUTHORIZATION_AGENT);
        Telemetry.emit(new UiStartEvent().putUserAgent(authorizationAgent));
        LibraryConfiguration libraryConfiguration = LibraryConfiguration.getInstance();
        if (authorizationAgent == AuthorizationAgent.WEBVIEW) {
            return new WebViewAuthorizationFragment();
        }
        if (libraryConfiguration.isAuthorizationInCurrentTask()) {
            return new CurrentTaskBrowserAuthorizationFragment();
        }
        return new BrowserAuthorizationFragment();
    }

    public static Fragment getAuthorizationFragmentFromStartIntentWithState(Intent intent, Bundle bundle) {
        Fragment authorizationFragmentFromStartIntent = getAuthorizationFragmentFromStartIntent(intent);
        if (authorizationFragmentFromStartIntent instanceof AuthorizationFragment) {
            ((AuthorizationFragment) authorizationFragmentFromStartIntent).setInstanceState(bundle);
        }
        return authorizationFragmentFromStartIntent;
    }
}
