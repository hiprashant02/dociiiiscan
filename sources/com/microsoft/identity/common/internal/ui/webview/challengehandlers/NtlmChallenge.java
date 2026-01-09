package com.microsoft.identity.common.internal.ui.webview.challengehandlers;

import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
/* loaded from: classes4.dex */
public class NtlmChallenge {
    private HttpAuthHandler mHandler;
    private String mHost;
    private String mRealm;
    private WebView mView;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NtlmChallenge(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.mHandler = httpAuthHandler;
        this.mView = webView;
        this.mHost = str;
        this.mRealm = str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HttpAuthHandler getHandler() {
        return this.mHandler;
    }

    String getHost() {
        return this.mHost;
    }

    String getRealm() {
        return this.mRealm;
    }

    WebView getView() {
        return this.mView;
    }
}
