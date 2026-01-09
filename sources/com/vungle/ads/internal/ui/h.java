package com.vungle.ads.internal.ui;

import android.os.Handler;
import android.webkit.WebView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f41079a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Handler f41080b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WebView f41081c;

    public /* synthetic */ h(j jVar, Handler handler, WebView webView) {
        this.f41079a = jVar;
        this.f41080b = handler;
        this.f41081c = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.m94shouldOverrideUrlLoading$lambda6$lambda1(this.f41079a, this.f41080b, this.f41081c);
    }
}
