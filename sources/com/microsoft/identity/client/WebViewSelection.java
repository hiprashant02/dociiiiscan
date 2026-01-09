package com.microsoft.identity.client;
/* loaded from: classes4.dex */
public enum WebViewSelection {
    EMBEDDED_WEBVIEW(1),
    SYSTEM_BROWSER(2);
    
    private int mId;

    WebViewSelection(int i10) {
        this.mId = i10;
    }

    public int getId() {
        return this.mId;
    }
}
