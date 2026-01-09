package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class fx implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IronSourceError f24425a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e7 f24426b;

    public /* synthetic */ fx(IronSourceError ironSourceError, e7 e7Var) {
        this.f24425a = ironSourceError;
        this.f24426b = e7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e7.c(this.f24425a, this.f24426b);
    }
}
