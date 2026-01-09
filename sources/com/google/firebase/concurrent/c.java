package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements p.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f18491a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f18492b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f18493c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f18494d;

    public /* synthetic */ c(o oVar, Callable callable, long j10, TimeUnit timeUnit) {
        this.f18491a = oVar;
        this.f18492b = callable;
        this.f18493c = j10;
        this.f18494d = timeUnit;
    }

    @Override // com.google.firebase.concurrent.p.c
    public final ScheduledFuture a(p.b bVar) {
        return o.g(this.f18491a, this.f18492b, this.f18493c, this.f18494d, bVar);
    }
}
