package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class yx implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdError f28575a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ el f28576b;

    public /* synthetic */ yx(LevelPlayAdError levelPlayAdError, el elVar) {
        this.f28575a = levelPlayAdError;
        this.f28576b = elVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        el.a(this.f28575a, this.f28576b);
    }
}
