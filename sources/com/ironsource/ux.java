package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class ux implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f28003a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ el f28004b;

    public /* synthetic */ ux(LevelPlayAdInfo levelPlayAdInfo, el elVar) {
        this.f28003a = levelPlayAdInfo;
        this.f28004b = elVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        el.b(this.f28003a, this.f28004b);
    }
}
