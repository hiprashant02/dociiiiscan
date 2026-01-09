package com.inmobi.media;

import android.content.Context;
/* loaded from: classes4.dex */
public final class Hd {

    /* renamed from: a  reason: collision with root package name */
    public final C0973l9 f21545a;

    /* renamed from: b  reason: collision with root package name */
    public final C0996n2 f21546b;

    /* renamed from: c  reason: collision with root package name */
    public Gd f21547c;

    public Hd(C0973l9 mNetworkRequest, C0996n2 mWebViewClient) {
        kotlin.jvm.internal.r.g(mNetworkRequest, "mNetworkRequest");
        kotlin.jvm.internal.r.g(mWebViewClient, "mWebViewClient");
        this.f21545a = mNetworkRequest;
        this.f21546b = mWebViewClient;
    }

    public final void a() {
        try {
            Context d10 = Kb.d();
            if (d10 != null) {
                Gd gd2 = new Gd(d10);
                gd2.setWebViewClient(this.f21546b);
                gd2.getSettings().setJavaScriptEnabled(true);
                gd2.getSettings().setCacheMode(2);
                this.f21547c = gd2;
            }
            Gd gd3 = this.f21547c;
            if (gd3 != null) {
                String d11 = this.f21545a.d();
                C0973l9 c0973l9 = this.f21545a;
                boolean z10 = C1033p9.f22826a;
                C1033p9.a(c0973l9.f22669i);
                gd3.loadUrl(d11, c0973l9.f22669i);
            }
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("Hd", "TAG");
        }
    }
}
