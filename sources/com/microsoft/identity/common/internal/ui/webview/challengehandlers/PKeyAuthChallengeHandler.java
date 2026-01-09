package com.microsoft.identity.common.internal.ui.webview.challengehandlers;

import android.webkit.WebView;
import com.microsoft.identity.common.java.challengehandlers.PKeyAuthChallenge;
import com.microsoft.identity.common.java.ui.webview.authorization.IAuthorizationCompletionCallback;
import com.microsoft.identity.common.logging.Logger;
import java.util.Map;
/* loaded from: classes4.dex */
public final class PKeyAuthChallengeHandler implements IChallengeHandler<PKeyAuthChallenge, Void> {
    private static final String TAG = "PKeyAuthChallengeHandler";
    private final IAuthorizationCompletionCallback mChallengeCallback;
    private final WebView mWebView;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.challengehandlers.PKeyAuthChallengeHandler$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Map val$header;
        final /* synthetic */ String val$methodTag;
        final /* synthetic */ PKeyAuthChallenge val$pKeyAuthChallenge;

        AnonymousClass1(PKeyAuthChallenge pKeyAuthChallenge, String str, Map map) {
            this.val$pKeyAuthChallenge = pKeyAuthChallenge;
            this.val$methodTag = str;
            this.val$header = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            String submitUrl = this.val$pKeyAuthChallenge.getSubmitUrl();
            Logger.info(this.val$methodTag, "Respond to pkeyAuth challenge");
            String str = this.val$methodTag;
            Logger.infoPII(str, "Challenge submit url:" + this.val$pKeyAuthChallenge.getSubmitUrl());
            PKeyAuthChallengeHandler.this.mWebView.loadUrl(submitUrl, this.val$header);
        }
    }

    public PKeyAuthChallengeHandler(WebView webView, IAuthorizationCompletionCallback iAuthorizationCompletionCallback) {
        this.mWebView = webView;
        this.mChallengeCallback = iAuthorizationCompletionCallback;
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.challengehandlers.IChallengeHandler
    public Void processChallenge(PKeyAuthChallenge pKeyAuthChallenge) {
        boolean z10;
        Error error;
        String str = TAG + ":processChallenge";
        this.mWebView.stopLoading();
        this.mChallengeCallback.setPKeyAuthStatus(true);
        try {
            this.mWebView.post(new AnonymousClass1(pKeyAuthChallenge, str, pKeyAuthChallenge.getChallengeHeader()));
            return null;
        } finally {
            if (!z10) {
            }
        }
    }
}
