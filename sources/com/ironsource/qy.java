package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class qy implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hl f26907a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f26908b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdError f26909c;

    public /* synthetic */ qy(hl hlVar, long j10, LevelPlayAdError levelPlayAdError) {
        this.f26907a = hlVar;
        this.f26908b = j10;
        this.f26909c = levelPlayAdError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hl.a(this.f26907a, this.f26908b, this.f26909c);
    }
}
