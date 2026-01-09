package com.ironsource;

import android.content.Context;
import com.ironsource.vl;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class m10 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayInitRequest f25246a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ lr f25247b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f25248c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ib f25249d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ LevelPlayInitListener f25250e;

    public /* synthetic */ m10(LevelPlayInitRequest levelPlayInitRequest, lr lrVar, Context context, ib ibVar, LevelPlayInitListener levelPlayInitListener) {
        this.f25246a = levelPlayInitRequest;
        this.f25247b = lrVar;
        this.f25248c = context;
        this.f25249d = ibVar;
        this.f25250e = levelPlayInitListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vl.b.a(this.f25246a, this.f25247b, this.f25248c, this.f25249d, this.f25250e);
    }
}
