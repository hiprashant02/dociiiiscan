package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f18527a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p.b f18528b;

    public /* synthetic */ n(Runnable runnable, p.b bVar) {
        this.f18527a = runnable;
        this.f18528b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o.s(this.f18527a, this.f18528b);
    }
}
