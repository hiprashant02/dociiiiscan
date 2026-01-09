package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f18495a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p.b f18496b;

    public /* synthetic */ d(Runnable runnable, p.b bVar) {
        this.f18495a = runnable;
        this.f18496b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o.m(this.f18495a, this.f18496b);
    }
}
