package com.ironsource;

import android.content.Context;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class g10 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f24443a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayInitRequest f24444b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LevelPlayInitListener f24445c;

    public /* synthetic */ g10(Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener) {
        this.f24443a = context;
        this.f24444b = levelPlayInitRequest;
        this.f24445c = levelPlayInitListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vl.b(this.f24443a, this.f24444b, this.f24445c);
    }
}
