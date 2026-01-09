package com.ironsource;

import android.webkit.JavascriptInterface;
/* loaded from: classes4.dex */
public class yg {

    /* renamed from: a  reason: collision with root package name */
    private bh f28521a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public yg(bh bhVar) {
        this.f28521a = bhVar;
    }

    @JavascriptInterface
    public void receiveMessageFromExternal(String str) {
        this.f28521a.handleMessageFromAd(str);
    }
}
