package com.google.api;

import com.google.protobuf.c0;
/* loaded from: classes3.dex */
public enum MetricDescriptor$ValueType implements c0.c {
    VALUE_TYPE_UNSPECIFIED(0),
    BOOL(1),
    INT64(2),
    DOUBLE(3),
    STRING(4),
    DISTRIBUTION(5),
    MONEY(6),
    UNRECOGNIZED(-1);
    
    public static final int BOOL_VALUE = 1;
    public static final int DISTRIBUTION_VALUE = 5;
    public static final int DOUBLE_VALUE = 3;
    public static final int INT64_VALUE = 2;
    public static final int MONEY_VALUE = 6;
    public static final int STRING_VALUE = 4;
    public static final int VALUE_TYPE_UNSPECIFIED_VALUE = 0;
    private static final c0.d<MetricDescriptor$ValueType> internalValueMap = new a();
    private final int value;

    /* loaded from: classes3.dex */
    class a implements c0.d<MetricDescriptor$ValueType> {
        a() {
        }

        @Override // com.google.protobuf.c0.d
        /* renamed from: a */
        public MetricDescriptor$ValueType findValueByNumber(int i10) {
            return MetricDescriptor$ValueType.forNumber(i10);
        }
    }

    /* loaded from: classes3.dex */
    private static final class b implements c0.e {

        /* renamed from: a  reason: collision with root package name */
        static final c0.e f18132a = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (MetricDescriptor$ValueType.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    MetricDescriptor$ValueType(int i10) {
        this.value = i10;
    }

    public static MetricDescriptor$ValueType forNumber(int i10) {
        switch (i10) {
            case 0:
                return VALUE_TYPE_UNSPECIFIED;
            case 1:
                return BOOL;
            case 2:
                return INT64;
            case 3:
                return DOUBLE;
            case 4:
                return STRING;
            case 5:
                return DISTRIBUTION;
            case 6:
                return MONEY;
            default:
                return null;
        }
    }

    public static c0.d<MetricDescriptor$ValueType> internalGetValueMap() {
        return internalValueMap;
    }

    public static c0.e internalGetVerifier() {
        return b.f18132a;
    }

    @Override // com.google.protobuf.c0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static MetricDescriptor$ValueType valueOf(int i10) {
        return forNumber(i10);
    }
}
