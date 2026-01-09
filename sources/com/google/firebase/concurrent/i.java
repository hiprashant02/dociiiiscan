package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f18513a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f18514b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p.b f18515c;

    public /* synthetic */ i(o oVar, Runnable runnable, p.b bVar) {
        this.f18513a = oVar;
        this.f18514b = runnable;
        this.f18515c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18513a.t(this.f18514b, this.f18515c);
    }
}
