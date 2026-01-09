package com.google.firebase.concurrent;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f18484a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f18485b;

    public /* synthetic */ a(b bVar, Runnable runnable) {
        this.f18484a = bVar;
        this.f18485b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.a(this.f18484a, this.f18485b);
    }
}
