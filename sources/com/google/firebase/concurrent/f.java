package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements p.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f18499a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f18500b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f18501c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f18502d;

    public /* synthetic */ f(o oVar, Runnable runnable, long j10, TimeUnit timeUnit) {
        this.f18499a = oVar;
        this.f18500b = runnable;
        this.f18501c = j10;
        this.f18502d = timeUnit;
    }

    @Override // com.google.firebase.concurrent.p.c
    public final ScheduledFuture a(p.b bVar) {
        ScheduledFuture o10;
        o10 = this.f18499a.o(this.f18500b, this.f18501c, this.f18502d, bVar);
        return o10;
    }
}
