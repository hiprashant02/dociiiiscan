package com.vungle.ads.internal.load;

import com.vungle.ads.internal.load.i;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f41026a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Throwable f41027b;

    public /* synthetic */ h(i iVar, Throwable th2) {
        this.f41026a = iVar;
        this.f41027b = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i.a.a(this.f41026a, this.f41027b);
    }
}
