package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
/* compiled from: Metrics.kt */
/* loaded from: classes2.dex */
public abstract class r {
    private String meta;
    private Sdk$SDKMetric.SDKMetricType metricType;

    public r(Sdk$SDKMetric.SDKMetricType metricType) {
        kotlin.jvm.internal.r.g(metricType, "metricType");
        this.metricType = metricType;
    }

    public final String getMeta() {
        return this.meta;
    }

    public final Sdk$SDKMetric.SDKMetricType getMetricType() {
        return this.metricType;
    }

    public abstract long getValue();

    public final void setMeta(String str) {
        this.meta = str;
    }

    public final void setMetricType(Sdk$SDKMetric.SDKMetricType sDKMetricType) {
        kotlin.jvm.internal.r.g(sDKMetricType, "<set-?>");
        this.metricType = sDKMetricType;
    }
}
