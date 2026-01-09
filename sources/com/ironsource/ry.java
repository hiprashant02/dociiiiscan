package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class ry implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hl f26961a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f26962b;

    public /* synthetic */ ry(hl hlVar, LevelPlayAdInfo levelPlayAdInfo) {
        this.f26961a = hlVar;
        this.f26962b = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hl.c(this.f26961a, this.f26962b);
    }
}
