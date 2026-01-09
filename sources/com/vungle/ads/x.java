package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
/* compiled from: Metrics.kt */
/* loaded from: classes2.dex */
public final class x extends b0 {
    private boolean alreadyLogged;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Sdk$SDKMetric.SDKMetricType metricType) {
        super(metricType);
        kotlin.jvm.internal.r.g(metricType, "metricType");
    }

    public final boolean alreadyMetered$vungle_ads_release() {
        if (getValueFirst() != null && getValueSecond() != null) {
            return true;
        }
        return false;
    }

    public final boolean isLogged() {
        return this.alreadyLogged;
    }

    @Override // com.vungle.ads.b0
    public void markEnd() {
        if (getValueSecond() == null) {
            super.markEnd();
        }
    }

    public final void markLogged() {
        this.alreadyLogged = true;
    }

    @Override // com.vungle.ads.b0
    public void markStart() {
        if (getValueFirst() == null) {
            super.markStart();
        }
    }
}
