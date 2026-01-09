package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.rewarded.RewardedAdRequest;
/* loaded from: classes4.dex */
public final class yb implements cm {

    /* renamed from: a  reason: collision with root package name */
    private final RewardedAdRequest f28508a;

    /* renamed from: b  reason: collision with root package name */
    private final rq f28509b;

    /* renamed from: c  reason: collision with root package name */
    private final q3 f28510c;

    /* renamed from: d  reason: collision with root package name */
    private final IronSourceError f28511d;

    public yb(RewardedAdRequest adRequest, rq adLoadTaskListener, q3 analytics, IronSourceError error) {
        kotlin.jvm.internal.r.g(adRequest, "adRequest");
        kotlin.jvm.internal.r.g(adLoadTaskListener, "adLoadTaskListener");
        kotlin.jvm.internal.r.g(analytics, "analytics");
        kotlin.jvm.internal.r.g(error, "error");
        this.f28508a = adRequest;
        this.f28509b = adLoadTaskListener;
        this.f28510c = analytics;
        this.f28511d = error;
    }

    public final IronSourceError a() {
        return this.f28511d;
    }

    @Override // com.ironsource.cm
    public void start() {
        tb tbVar = new tb(this.f28510c, this.f28508a.getAdId$mediationsdk_release(), this.f28508a.getProviderName$mediationsdk_release());
        tbVar.a();
        tbVar.a(this.f28511d);
        this.f28509b.onAdLoadFailed(this.f28511d);
    }
}
