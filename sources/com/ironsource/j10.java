package com.ironsource;

import com.ironsource.vl;
import com.unity3d.mediation.LevelPlayInitListener;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class j10 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayInitListener f24876a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ib f24877b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ nr f24878c;

    public /* synthetic */ j10(LevelPlayInitListener levelPlayInitListener, ib ibVar, nr nrVar) {
        this.f24876a = levelPlayInitListener;
        this.f24877b = ibVar;
        this.f24878c = nrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vl.a.a(this.f24876a, this.f24877b, this.f24878c);
    }
}
