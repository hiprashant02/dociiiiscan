package com.vungle.ads.internal.ui;

import android.webkit.WebView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f41076a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebView f41077b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f41078c;

    public /* synthetic */ g(j jVar, WebView webView, String str) {
        this.f41076a = jVar;
        this.f41077b = webView;
        this.f41078c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.m95shouldOverrideUrlLoading$lambda6$lambda1$lambda0(this.f41076a, this.f41077b, this.f41078c);
    }
}
