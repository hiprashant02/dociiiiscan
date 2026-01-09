package com.vungle.ads.internal.ui;

import android.webkit.WebView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f41074a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebView f41075b;

    public /* synthetic */ f(j jVar, WebView webView) {
        this.f41074a = jVar;
        this.f41075b = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.c(this.f41074a, this.f41075b);
    }
}
