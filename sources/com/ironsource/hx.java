package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class hx implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ej f24721a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IronSourceError f24722b;

    public /* synthetic */ hx(ej ejVar, IronSourceError ironSourceError) {
        this.f24721a = ejVar;
        this.f24722b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ej.b(this.f24721a, this.f24722b);
    }
}
