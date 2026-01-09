package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class kx implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f25081a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ el f25082b;

    public /* synthetic */ kx(LevelPlayAdInfo levelPlayAdInfo, el elVar) {
        this.f25081a = levelPlayAdInfo;
        this.f25082b = elVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        el.d(this.f25081a, this.f25082b);
    }
}
