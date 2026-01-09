package com.ironsource;

import com.ironsource.j3;
import com.ironsource.m3;
import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes4.dex */
public final class vb implements cm {

    /* renamed from: a  reason: collision with root package name */
    private final IronSourceError f28065a;

    /* renamed from: b  reason: collision with root package name */
    private final e7 f28066b;

    /* renamed from: c  reason: collision with root package name */
    private final q3 f28067c;

    public vb(IronSourceError error, e7 adLoadTaskListener, q3 analytics) {
        kotlin.jvm.internal.r.g(error, "error");
        kotlin.jvm.internal.r.g(adLoadTaskListener, "adLoadTaskListener");
        kotlin.jvm.internal.r.g(analytics, "analytics");
        this.f28065a = error;
        this.f28066b = adLoadTaskListener;
        this.f28067c = analytics;
    }

    public final IronSourceError a() {
        return this.f28065a;
    }

    @Override // com.ironsource.cm
    public void start() {
        j3.c.a aVar = j3.c.f24894a;
        aVar.a().a(this.f28067c);
        aVar.a(new m3.j(this.f28065a.getErrorCode()), new m3.k(this.f28065a.getErrorMessage()), new m3.f(0L)).a(this.f28067c);
        this.f28066b.onAdLoadFailed(this.f28065a);
    }
}
