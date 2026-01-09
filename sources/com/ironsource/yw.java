package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class yw implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c7 f28573a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IronSourceError f28574b;

    public /* synthetic */ yw(c7 c7Var, IronSourceError ironSourceError) {
        this.f28573a = c7Var;
        this.f28574b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c7.c(this.f28573a, this.f28574b);
    }
}
