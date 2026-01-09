package com.vungle.ads.internal.session;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f41071a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f41072b;

    public /* synthetic */ b(d dVar, String str) {
        this.f41071a = dVar;
        this.f41072b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.m83writeUnclosedAdToFile$lambda5(this.f41071a, this.f41072b);
    }
}
