package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements p.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f18508a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f18509b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f18510c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f18511d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f18512e;

    public /* synthetic */ h(o oVar, Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        this.f18508a = oVar;
        this.f18509b = runnable;
        this.f18510c = j10;
        this.f18511d = j11;
        this.f18512e = timeUnit;
    }

    @Override // com.google.firebase.concurrent.p.c
    public final ScheduledFuture a(p.b bVar) {
        ScheduledFuture u10;
        u10 = this.f18508a.u(this.f18509b, this.f18510c, this.f18511d, this.f18512e, bVar);
        return u10;
    }
}
