package com.ironsource;

import android.view.Choreographer;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class y10 implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wl f28450a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f28451b;

    public /* synthetic */ y10(wl wlVar, Runnable runnable) {
        this.f28450a = wlVar;
        this.f28451b = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        wl.a(this.f28450a, this.f28451b, j10);
    }
}
