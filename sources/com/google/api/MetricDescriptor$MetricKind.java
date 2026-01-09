package com.google.api;

import com.google.protobuf.c0;
/* loaded from: classes3.dex */
public enum MetricDescriptor$MetricKind implements c0.c {
    METRIC_KIND_UNSPECIFIED(0),
    GAUGE(1),
    DELTA(2),
    CUMULATIVE(3),
    UNRECOGNIZED(-1);
    
    public static final int CUMULATIVE_VALUE = 3;
    public static final int DELTA_VALUE = 2;
    public static final int GAUGE_VALUE = 1;
    public static final int METRIC_KIND_UNSPECIFIED_VALUE = 0;
    private static final c0.d<MetricDescriptor$MetricKind> internalValueMap = new a();
    private final int value;

    /* loaded from: classes3.dex */
    class a implements c0.d<MetricDescriptor$MetricKind> {
        a() {
        }

        @Override // com.google.protobuf.c0.d
        /* renamed from: a */
        public MetricDescriptor$MetricKind findValueByNumber(int i10) {
            return MetricDescriptor$MetricKind.forNumber(i10);
        }
    }

    /* loaded from: classes3.dex */
    private static final class b implements c0.e {

        /* renamed from: a  reason: collision with root package name */
        static final c0.e f18131a = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (MetricDescriptor$MetricKind.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    MetricDescriptor$MetricKind(int i10) {
        this.value = i10;
    }

    public static MetricDescriptor$MetricKind forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return CUMULATIVE;
                }
                return DELTA;
            }
            return GAUGE;
        }
        return METRIC_KIND_UNSPECIFIED;
    }

    public static c0.d<MetricDescriptor$MetricKind> internalGetValueMap() {
        return internalValueMap;
    }

    public static c0.e internalGetVerifier() {
        return b.f18131a;
    }

    @Override // com.google.protobuf.c0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static MetricDescriptor$MetricKind valueOf(int i10) {
        return forNumber(i10);
    }
}
