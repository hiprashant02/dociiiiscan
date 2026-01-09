package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Sdk$SDKMetric.SDKMetricType f40990a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f40991b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.util.n f40992c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f40993d;

    public /* synthetic */ d(Sdk$SDKMetric.SDKMetricType sDKMetricType, long j10, com.vungle.ads.internal.util.n nVar, String str) {
        this.f40990a = sDKMetricType;
        this.f40991b = j10;
        this.f40992c = nVar;
        this.f40993d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnalyticsClient.m14logMetric$lambda3(this.f40990a, this.f40991b, this.f40992c, this.f40993d);
    }
}
