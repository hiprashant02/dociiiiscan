package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class s00 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rq f26974a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IronSourceError f26975b;

    public /* synthetic */ s00(rq rqVar, IronSourceError ironSourceError) {
        this.f26974a = rqVar;
        this.f26975b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rq.c(this.f26974a, this.f26975b);
    }
}
