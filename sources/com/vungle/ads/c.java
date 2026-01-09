package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Sdk$SDKError.Reason f40987a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f40988b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.util.n f40989c;

    public /* synthetic */ c(Sdk$SDKError.Reason reason, String str, com.vungle.ads.internal.util.n nVar) {
        this.f40987a = reason;
        this.f40988b = str;
        this.f40989c = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnalyticsClient.m13logError$lambda2(this.f40987a, this.f40988b, this.f40989c);
    }
}
