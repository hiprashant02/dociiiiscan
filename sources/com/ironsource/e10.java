package com.ironsource;

import com.unity3d.ironsourceads.InitListener;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class e10 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ nr f24055a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InitListener f24056b;

    public /* synthetic */ e10(nr nrVar, InitListener initListener) {
        this.f24055a = nrVar;
        this.f24056b = initListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vj.a(this.f24055a, this.f24056b);
    }
}
