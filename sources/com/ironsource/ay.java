package com.ironsource;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class ay implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fn f23381a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdapterNativeAdData f23382b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AdapterNativeAdViewBinder f23383c;

    public /* synthetic */ ay(fn fnVar, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        this.f23381a = fnVar;
        this.f23382b = adapterNativeAdData;
        this.f23383c = adapterNativeAdViewBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fn.a(this.f23381a, this.f23382b, this.f23383c);
    }
}
