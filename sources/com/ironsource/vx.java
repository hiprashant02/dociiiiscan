package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class vx implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f28170a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdError f28171b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ el f28172c;

    public /* synthetic */ vx(LevelPlayAdInfo levelPlayAdInfo, LevelPlayAdError levelPlayAdError, el elVar) {
        this.f28170a = levelPlayAdInfo;
        this.f28171b = levelPlayAdError;
        this.f28172c = elVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        el.a(this.f28170a, this.f28171b, this.f28172c);
    }
}
