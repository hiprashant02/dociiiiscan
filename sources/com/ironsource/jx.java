package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class jx implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f24977a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ el f24978b;

    public /* synthetic */ jx(LevelPlayAdInfo levelPlayAdInfo, el elVar) {
        this.f24977a = levelPlayAdInfo;
        this.f24978b = elVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        el.c(this.f24977a, this.f24978b);
    }
}
