package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class cx implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cj f23910a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IronSourceError f23911b;

    public /* synthetic */ cx(cj cjVar, IronSourceError ironSourceError) {
        this.f23910a = cjVar;
        this.f23911b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cj.a(this.f23910a, this.f23911b);
    }
}
