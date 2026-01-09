package com.microsoft.identity.common.internal.providers.oauth2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.IAuthorizationStrategy;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
import java.lang.ref.WeakReference;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class AndroidAuthorizationStrategy<GenericOAuth2Strategy extends OAuth2Strategy, GenericAuthorizationRequest extends AuthorizationRequest> implements IAuthorizationStrategy<GenericOAuth2Strategy, GenericAuthorizationRequest> {
    private final WeakReference<Activity> mReferencedActivity;
    private final WeakReference<Context> mReferencedApplicationContext;
    private final WeakReference<Fragment> mReferencedFragment;

    public AndroidAuthorizationStrategy(@NonNull Context context, @NonNull Activity activity, Fragment fragment) {
        if (context != null) {
            if (activity != null) {
                this.mReferencedApplicationContext = new WeakReference<>(context);
                this.mReferencedActivity = new WeakReference<>(activity);
                this.mReferencedFragment = new WeakReference<>(fragment);
                return;
            }
            throw new NullPointerException("activity is marked non-null but is null");
        }
        throw new NullPointerException("applicationContext is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getApplicationContext() {
        return this.mReferencedApplicationContext.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void launchIntent(@NonNull Intent intent) {
        if (intent != null) {
            Fragment fragment = this.mReferencedFragment.get();
            if (fragment != null) {
                Fragment authorizationFragmentFromStartIntent = AuthorizationActivityFactory.getAuthorizationFragmentFromStartIntent(intent);
                w fragmentManager = fragment.getFragmentManager();
                if (fragmentManager != null) {
                    fragmentManager.q().x(4099).c(fragment.getId(), authorizationFragmentFromStartIntent, Fragment.class.getName()).i();
                    return;
                }
                throw new ClientException("unknown_error", "Fragment Manager is null");
            }
            Activity activity = this.mReferencedActivity.get();
            if (activity != null) {
                activity.startActivity(intent);
                return;
            }
            throw new ClientException("unknown_error", "Referenced activity is null");
        }
        throw new NullPointerException("intent is marked non-null but is null");
    }
}
