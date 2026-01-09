package com.ironsource;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a20 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wl f23236a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f23237b;

    public /* synthetic */ a20(wl wlVar, Runnable runnable) {
        this.f23236a = wlVar;
        this.f23237b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wl.c(this.f23236a, this.f23237b);
    }
}
