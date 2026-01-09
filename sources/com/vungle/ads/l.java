package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
/* compiled from: Metrics.kt */
/* loaded from: classes2.dex */
public abstract class l extends r {
    private Long valueFirst;
    private Long valueSecond;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Sdk$SDKMetric.SDKMetricType metricType) {
        super(metricType);
        kotlin.jvm.internal.r.g(metricType, "metricType");
    }

    public final Long getValueFirst() {
        return this.valueFirst;
    }

    public final Long getValueSecond() {
        return this.valueSecond;
    }

    public final void setValueFirst(Long l10) {
        this.valueFirst = l10;
    }

    public final void setValueSecond(Long l10) {
        this.valueSecond = l10;
    }
}
