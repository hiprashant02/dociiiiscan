package com.ironsource;

import com.ironsource.vl;
import com.unity3d.mediation.LevelPlayInitListener;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class l10 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayInitListener f25093a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ib f25094b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ nr f25095c;

    public /* synthetic */ l10(LevelPlayInitListener levelPlayInitListener, ib ibVar, nr nrVar) {
        this.f25093a = levelPlayInitListener;
        this.f25094b = ibVar;
        this.f25095c = nrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vl.b.a(this.f25093a, this.f25094b, this.f25095c);
    }
}
