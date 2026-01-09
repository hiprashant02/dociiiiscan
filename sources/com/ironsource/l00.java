package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class l00 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pq f25088a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IronSourceError f25089b;

    public /* synthetic */ l00(pq pqVar, IronSourceError ironSourceError) {
        this.f25088a = pqVar;
        this.f25089b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pq.c(this.f25088a, this.f25089b);
    }
}
