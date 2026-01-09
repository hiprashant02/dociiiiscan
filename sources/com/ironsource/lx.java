package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class lx implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f25228a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ el f25229b;

    public /* synthetic */ lx(LevelPlayAdInfo levelPlayAdInfo, el elVar) {
        this.f25228a = levelPlayAdInfo;
        this.f25229b = elVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        el.a(this.f25228a, this.f25229b);
    }
}
