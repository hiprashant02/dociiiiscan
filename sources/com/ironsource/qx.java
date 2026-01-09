package com.ironsource;

import com.unity3d.mediation.LevelPlayAdSize;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class qx implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ el f26905a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdSize f26906b;

    public /* synthetic */ qx(el elVar, LevelPlayAdSize levelPlayAdSize) {
        this.f26905a = elVar;
        this.f26906b = levelPlayAdSize;
    }

    @Override // java.lang.Runnable
    public final void run() {
        el.b(this.f26905a, this.f26906b);
    }
}
