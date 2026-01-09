package com.ironsource;

import com.unity3d.mediation.rewarded.LevelPlayReward;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class wy implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hl f28317a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayReward f28318b;

    public /* synthetic */ wy(hl hlVar, LevelPlayReward levelPlayReward) {
        this.f28317a = hlVar;
        this.f28318b = levelPlayReward;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hl.a(this.f28317a, this.f28318b);
    }
}
