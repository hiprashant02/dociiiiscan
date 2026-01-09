package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class gz implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hl f24611a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f24612b;

    public /* synthetic */ gz(hl hlVar, LevelPlayAdInfo levelPlayAdInfo) {
        this.f24611a = hlVar;
        this.f24612b = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hl.a(this.f24611a, this.f24612b);
    }
}
