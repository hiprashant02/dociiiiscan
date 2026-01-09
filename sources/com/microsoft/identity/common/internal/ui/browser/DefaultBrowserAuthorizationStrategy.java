package com.microsoft.identity.common.internal.ui.browser;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
/* loaded from: classes4.dex */
public class DefaultBrowserAuthorizationStrategy<GenericOAuth2Strategy extends OAuth2Strategy, GenericAuthorizationRequest extends AuthorizationRequest> extends BrowserAuthorizationStrategy<GenericOAuth2Strategy, GenericAuthorizationRequest> {
    private final boolean mIsRequestFromBroker;

    public DefaultBrowserAuthorizationStrategy(Context context, Activity activity, Fragment fragment, boolean z10) {
        super(context, activity, fragment);
        this.mIsRequestFromBroker = z10;
    }

    @Override // com.microsoft.identity.common.internal.ui.browser.BrowserAuthorizationStrategy
    protected void setIntentFlag(Intent intent) {
        if (this.mIsRequestFromBroker) {
            intent.setFlags(268468224);
        } else {
            intent.setFlags(268435456);
        }
    }
}
