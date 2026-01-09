package com.vungle.ads.internal.ui;

import android.os.Handler;
import android.webkit.WebView;
import com.vungle.ads.internal.ui.view.d;
import kotlinx.serialization.json.u;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.a f41082a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f41083b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ u f41084c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Handler f41085d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ j f41086e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ WebView f41087f;

    public /* synthetic */ i(d.a aVar, String str, u uVar, Handler handler, j jVar, WebView webView) {
        this.f41082a = aVar;
        this.f41083b = str;
        this.f41084c = uVar;
        this.f41085d = handler;
        this.f41086e = jVar;
        this.f41087f = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.m96shouldOverrideUrlLoading$lambda6$lambda5$lambda4(this.f41082a, this.f41083b, this.f41084c, this.f41085d, this.f41086e, this.f41087f);
    }
}
