package com.microsoft.identity.common.internal.providers.oauth2;

import android.os.Bundle;
import android.view.View;
import androidx.activity.h;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j;
import androidx.fragment.app.w;
import com.microsoft.identity.common.internal.telemetry.events.UiEndEvent;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.logging.RequestContext;
import com.microsoft.identity.common.java.providers.RawAuthorizationResult;
import com.microsoft.identity.common.java.telemetry.Telemetry;
import com.microsoft.identity.common.java.util.ported.LocalBroadcaster;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
import com.microsoft.identity.common.logging.DiagnosticContext;
import com.microsoft.identity.common.logging.Logger;
/* loaded from: classes4.dex */
public abstract class AuthorizationFragment extends Fragment {
    private static final String TAG = "AuthorizationFragment";
    protected boolean mAuthResultSent = false;
    private final LocalBroadcaster.IReceiverCallback mCancelRequestReceiver = new AnonymousClass1();
    private Bundle mInstanceState;

    /* renamed from: com.microsoft.identity.common.internal.providers.oauth2.AuthorizationFragment$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements LocalBroadcaster.IReceiverCallback {
        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.java.util.ported.LocalBroadcaster.IReceiverCallback
        public void onReceive(PropertyBag propertyBag) {
            AuthorizationFragment.this.cancelAuthorization(((Boolean) propertyBag.getOrDefault(AuthenticationConstants.LocalBroadcasterAliases.CANCEL_AUTHORIZATION_REQUEST, Boolean.FALSE)).booleanValue());
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.providers.oauth2.AuthorizationFragment$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 extends h {
        AnonymousClass2(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.h
        public void handleOnBackPressed() {
            AuthorizationFragment.this.handleBackButtonPressed();
        }
    }

    private static void setDiagnosticContextForNewThread(String str) {
        RequestContext requestContext = new RequestContext();
        requestContext.put("correlation_id", str);
        DiagnosticContext.setRequestContext(requestContext);
        Logger.verbose(TAG + ":setDiagnosticContextForAuthorizationActivity", "Initializing diagnostic context for AuthorizationActivity");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void cancelAuthorization(boolean z10) {
        String str = TAG + ":cancelAuthorization";
        if (z10) {
            Logger.info(str, "Received Authorization flow cancelled by the user");
            sendResult(RawAuthorizationResult.ResultCode.CANCELLED);
        } else {
            Logger.info(str, "Received Authorization flow cancel request from SDK");
            sendResult(RawAuthorizationResult.ResultCode.SDK_CANCELLED);
        }
        Telemetry.emit(new UiEndEvent().isUserCancelled());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void extractState(Bundle bundle) {
        setDiagnosticContextForNewThread(bundle.getString("correlation_id"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void finish() {
        LocalBroadcaster.INSTANCE.unregisterCallback(AuthenticationConstants.LocalBroadcasterAliases.CANCEL_AUTHORIZATION_REQUEST);
        j activity = getActivity();
        if (activity instanceof AuthorizationActivity) {
            activity.finish();
            return;
        }
        try {
            w fragmentManager = getFragmentManager();
            if (fragmentManager != null) {
                fragmentManager.q().x(4099).r(this).k();
            }
        } catch (Exception e10) {
            Logger.error(TAG + "#finish", "Logged as error to capture 'cause'; Exception occurred when removing ourselves from provided FragmentManager", e10);
        }
    }

    public void handleBackButtonPressed() {
        cancelAuthorization(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str = TAG + ":onCreate";
        super.onCreate(bundle);
        LocalBroadcaster.INSTANCE.registerCallback(AuthenticationConstants.LocalBroadcasterAliases.CANCEL_AUTHORIZATION_REQUEST, this.mCancelRequestReceiver);
        if (bundle == null && this.mInstanceState == null) {
            Logger.warn(str, "No stored state. Unable to handle response");
            finish();
        } else if (bundle == null) {
            Logger.verbose(str, "Extract state from the intent bundle.");
            extractState(this.mInstanceState);
        } else {
            Logger.verbose(str, "Extract state from the saved bundle.");
            extractState(bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String str = TAG + ":onDestroy";
        Logger.info(str, "");
        if (!this.mAuthResultSent) {
            Logger.info(str, "Hosting Activity is destroyed before Auth request is completed, sending request cancel");
            Telemetry.emit(new UiEndEvent().isUserCancelled());
            sendResult(RawAuthorizationResult.ResultCode.SDK_CANCELLED);
        }
        LocalBroadcaster.INSTANCE.unregisterCallback(AuthenticationConstants.LocalBroadcasterAliases.CANCEL_AUTHORIZATION_REQUEST);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        String str = TAG + ":onStop";
        j activity = getActivity();
        if (!this.mAuthResultSent && (activity == null || activity.isFinishing())) {
            Logger.info(str, "Hosting Activity is destroyed before Auth request is completed, sending request cancel");
            Telemetry.emit(new UiEndEvent().isUserCancelled());
            sendResult(RawAuthorizationResult.ResultCode.SDK_CANCELLED);
        }
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        requireActivity().getOnBackPressedDispatcher().b(getViewLifecycleOwner(), new AnonymousClass2(true));
    }

    void sendResult(RawAuthorizationResult.ResultCode resultCode) {
        sendResult(RawAuthorizationResult.fromResultCode(resultCode));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setInstanceState(Bundle bundle) {
        this.mInstanceState = bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void sendResult(RawAuthorizationResult rawAuthorizationResult) {
        Logger.info(TAG + ":sendResult", "Sending result from Authorization Activity, resultCode: " + rawAuthorizationResult.getResultCode());
        PropertyBag propertyBag = RawAuthorizationResult.toPropertyBag(rawAuthorizationResult);
        propertyBag.put(AuthenticationConstants.LocalBroadcasterFields.REQUEST_CODE, 1001);
        LocalBroadcaster.INSTANCE.broadcast(AuthenticationConstants.LocalBroadcasterAliases.RETURN_AUTHORIZATION_REQUEST_RESULT, propertyBag);
        this.mAuthResultSent = true;
    }
}
