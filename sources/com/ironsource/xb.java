package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
/* loaded from: classes4.dex */
public final class xb implements cm {

    /* renamed from: a  reason: collision with root package name */
    private final InterstitialAdRequest f28371a;

    /* renamed from: b  reason: collision with root package name */
    private final gj f28372b;

    /* renamed from: c  reason: collision with root package name */
    private final q3 f28373c;

    /* renamed from: d  reason: collision with root package name */
    private final IronSourceError f28374d;

    public xb(InterstitialAdRequest adRequest, gj adLoadTaskListener, q3 analytics, IronSourceError error) {
        kotlin.jvm.internal.r.g(adRequest, "adRequest");
        kotlin.jvm.internal.r.g(adLoadTaskListener, "adLoadTaskListener");
        kotlin.jvm.internal.r.g(analytics, "analytics");
        kotlin.jvm.internal.r.g(error, "error");
        this.f28371a = adRequest;
        this.f28372b = adLoadTaskListener;
        this.f28373c = analytics;
        this.f28374d = error;
    }

    public final IronSourceError a() {
        return this.f28374d;
    }

    @Override // com.ironsource.cm
    public void start() {
        tb tbVar = new tb(this.f28373c, this.f28371a.getAdId$mediationsdk_release(), this.f28371a.getProviderName$mediationsdk_release());
        tbVar.a();
        tbVar.a(this.f28374d);
        this.f28372b.onAdLoadFailed(this.f28374d);
    }
}
