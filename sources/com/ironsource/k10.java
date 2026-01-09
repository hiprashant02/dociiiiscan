package com.ironsource;

import android.content.Context;
import com.ironsource.vl;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class k10 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayInitRequest f24988a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ lr f24989b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f24990c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ib f24991d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ LevelPlayInitListener f24992e;

    public /* synthetic */ k10(LevelPlayInitRequest levelPlayInitRequest, lr lrVar, Context context, ib ibVar, LevelPlayInitListener levelPlayInitListener) {
        this.f24988a = levelPlayInitRequest;
        this.f24989b = lrVar;
        this.f24990c = context;
        this.f24991d = ibVar;
        this.f24992e = levelPlayInitListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vl.a.a(this.f24988a, this.f24989b, this.f24990c, this.f24991d, this.f24992e);
    }
}
