package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f18522a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f18523b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p.b f18524c;

    public /* synthetic */ l(o oVar, Callable callable, p.b bVar) {
        this.f18522a = oVar;
        this.f18523b = callable;
        this.f18524c = bVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Future q10;
        q10 = this.f18522a.q(this.f18523b, this.f18524c);
        return q10;
    }
}
