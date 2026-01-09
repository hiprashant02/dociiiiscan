package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class hy implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IronSourceError f24723a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ gj f24724b;

    public /* synthetic */ hy(IronSourceError ironSourceError, gj gjVar) {
        this.f24723a = ironSourceError;
        this.f24724b = gjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gj.b(this.f24723a, this.f24724b);
    }
}
