package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
/* compiled from: Metrics.kt */
/* loaded from: classes2.dex */
public final class a0 extends r {
    private Long value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Sdk$SDKMetric.SDKMetricType metricType) {
        super(metricType);
        kotlin.jvm.internal.r.g(metricType, "metricType");
    }

    public final void addValue(long j10) {
        long j11;
        Long l10 = this.value;
        if (l10 != null) {
            j11 = l10.longValue();
        } else {
            j11 = 0;
        }
        this.value = Long.valueOf(j11 + j10);
    }

    /* renamed from: getValue  reason: collision with other method in class */
    public final Long m15getValue() {
        return this.value;
    }

    public final void markTime() {
        this.value = Long.valueOf(System.currentTimeMillis());
    }

    public final void setValue(Long l10) {
        this.value = l10;
    }

    @Override // com.vungle.ads.r
    public long getValue() {
        Long l10 = this.value;
        if (l10 != null) {
            return l10.longValue();
        }
        return 0L;
    }
}
