package com.vungle.ads.internal.network;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f41048a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f41049b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f41050c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f41051d;

    public /* synthetic */ g(h hVar, f fVar, String str, boolean z10) {
        this.f41048a = hVar;
        this.f41049b = fVar;
        this.f41050c = str;
        this.f41051d = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.f41048a, this.f41049b, this.f41050c, this.f41051d);
    }
}
