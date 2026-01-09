package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class sx implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f27667a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ el f27668b;

    public /* synthetic */ sx(LevelPlayAdInfo levelPlayAdInfo, el elVar) {
        this.f27667a = levelPlayAdInfo;
        this.f27668b = elVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        el.e(this.f27667a, this.f27668b);
    }
}
