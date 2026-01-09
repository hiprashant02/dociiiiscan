package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class xx implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f28432a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f28433b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ el f28434c;

    public /* synthetic */ xx(boolean z10, LevelPlayAdInfo levelPlayAdInfo, el elVar) {
        this.f28432a = z10;
        this.f28433b = levelPlayAdInfo;
        this.f28434c = elVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        el.a(this.f28432a, this.f28433b, this.f28434c);
    }
}
