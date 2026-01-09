package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements p.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f18503a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f18504b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f18505c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f18506d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f18507e;

    public /* synthetic */ g(o oVar, Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        this.f18503a = oVar;
        this.f18504b = runnable;
        this.f18505c = j10;
        this.f18506d = j11;
        this.f18507e = timeUnit;
    }

    @Override // com.google.firebase.concurrent.p.c
    public final ScheduledFuture a(p.b bVar) {
        ScheduledFuture w10;
        w10 = this.f18503a.w(this.f18504b, this.f18505c, this.f18506d, this.f18507e, bVar);
        return w10;
    }
}
