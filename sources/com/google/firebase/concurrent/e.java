package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f18497a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p.b f18498b;

    public /* synthetic */ e(Runnable runnable, p.b bVar) {
        this.f18497a = runnable;
        this.f18498b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o.x(this.f18497a, this.f18498b);
    }
}
