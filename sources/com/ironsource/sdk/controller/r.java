package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    private s f27380a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f27381b = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(s sVar) {
        this.f27380a = sVar;
    }

    @JavascriptInterface
    public String getTokenForMessaging() {
        if (this.f27381b) {
            return "";
        }
        this.f27381b = true;
        return this.f27380a.b();
    }
}
