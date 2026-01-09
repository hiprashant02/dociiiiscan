package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f18519a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f18520b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p.b f18521c;

    public /* synthetic */ k(o oVar, Runnable runnable, p.b bVar) {
        this.f18519a = oVar;
        this.f18520b = runnable;
        this.f18521c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18519a.n(this.f18520b, this.f18521c);
    }
}
