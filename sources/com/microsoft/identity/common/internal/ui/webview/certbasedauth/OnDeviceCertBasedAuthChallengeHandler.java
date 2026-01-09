package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.security.KeyChain;
import android.security.KeyChainAliasCallback;
import android.security.KeyChainException;
import android.webkit.ClientCertRequest;
import com.microsoft.identity.common.java.opentelemetry.ICertBasedAuthTelemetryHelper;
import com.microsoft.identity.common.logging.Logger;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
/* loaded from: classes4.dex */
public class OnDeviceCertBasedAuthChallengeHandler extends AbstractCertBasedAuthChallengeHandler {
    private static final String ACCEPTABLE_ISSUER = "CN=MS-Organization-Access";
    private static final String TAG = "OnDeviceCertBasedAuthChallengeHandler";
    private final Activity mActivity;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.OnDeviceCertBasedAuthChallengeHandler$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements KeyChainAliasCallback {
        final /* synthetic */ String val$methodTag;
        final /* synthetic */ ClientCertRequest val$request;

        AnonymousClass1(String str, ClientCertRequest clientCertRequest) {
            this.val$methodTag = str;
            this.val$request = clientCertRequest;
        }

        @Override // android.security.KeyChainAliasCallback
        public void alias(String str) {
            if (str == null) {
                Logger.info(this.val$methodTag, "No certificate chosen by user, cancelling the TLS request.");
                OnDeviceCertBasedAuthChallengeHandler.this.mTelemetryHelper.setResultFailure("No certificate chosen by user, cancelling the TLS request.");
                this.val$request.cancel();
                return;
            }
            try {
                X509Certificate[] certificateChain = KeyChain.getCertificateChain(OnDeviceCertBasedAuthChallengeHandler.this.mActivity.getApplicationContext(), str);
                PrivateKey privateKey = KeyChain.getPrivateKey(OnDeviceCertBasedAuthChallengeHandler.this.mActivity, str);
                Logger.info(this.val$methodTag, "Certificate is chosen by user, proceed with TLS request.");
                OnDeviceCertBasedAuthChallengeHandler.this.mIsCertBasedAuthProceeding = true;
                this.val$request.proceed(privateKey, certificateChain);
            } catch (KeyChainException e10) {
                Logger.errorPII(this.val$methodTag, "KeyChain exception", e10);
                OnDeviceCertBasedAuthChallengeHandler.this.mTelemetryHelper.setResultFailure(e10);
                OnDeviceCertBasedAuthChallengeHandler.this.mTelemetryHelper.setResultFailure("ClientCertRequest unexpectedly cancelled.");
                this.val$request.cancel();
            } catch (InterruptedException e11) {
                Logger.errorPII(this.val$methodTag, "InterruptedException exception", e11);
                OnDeviceCertBasedAuthChallengeHandler.this.mTelemetryHelper.setResultFailure(e11);
                OnDeviceCertBasedAuthChallengeHandler.this.mTelemetryHelper.setResultFailure("ClientCertRequest unexpectedly cancelled.");
                this.val$request.cancel();
            }
        }
    }

    public OnDeviceCertBasedAuthChallengeHandler(Activity activity, ICertBasedAuthTelemetryHelper iCertBasedAuthTelemetryHelper) {
        this.mActivity = activity;
        this.mTelemetryHelper = iCertBasedAuthTelemetryHelper;
        iCertBasedAuthTelemetryHelper.setCertBasedAuthChallengeHandler(TAG);
        this.mIsCertBasedAuthProceeding = false;
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.challengehandlers.IChallengeHandler
    public Void processChallenge(ClientCertRequest clientCertRequest) {
        String str = TAG + ":processChallenge";
        Principal[] principals = clientCertRequest.getPrincipals();
        if (principals != null) {
            for (Principal principal : principals) {
                if (principal.getName().contains(ACCEPTABLE_ISSUER)) {
                    Logger.info(str, "Cancelling the TLS request, not respond to TLS challenge triggered by device authentication.");
                    this.mTelemetryHelper.setResultFailure("Cancelling the TLS request, not respond to TLS challenge triggered by device authentication.");
                    clientCertRequest.cancel();
                    return null;
                }
            }
        }
        KeyChain.choosePrivateKeyAlias(this.mActivity, new AnonymousClass1(str, clientCertRequest), clientCertRequest.getKeyTypes(), clientCertRequest.getPrincipals(), clientCertRequest.getHost(), clientCertRequest.getPort(), null);
        return null;
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractCertBasedAuthChallengeHandler
    public void cleanUp() {
    }
}
