package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class tz implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ nq f27865a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IronSourceError f27866b;

    public /* synthetic */ tz(nq nqVar, IronSourceError ironSourceError) {
        this.f27865a = nqVar;
        this.f27866b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nq.a(this.f27865a, this.f27866b);
    }
}
