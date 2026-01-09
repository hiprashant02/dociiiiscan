package com.google.api;

import com.google.protobuf.c0;
/* loaded from: classes3.dex */
public enum LabelDescriptor$ValueType implements c0.c {
    STRING(0),
    BOOL(1),
    INT64(2),
    UNRECOGNIZED(-1);
    
    public static final int BOOL_VALUE = 1;
    public static final int INT64_VALUE = 2;
    public static final int STRING_VALUE = 0;
    private static final c0.d<LabelDescriptor$ValueType> internalValueMap = new a();
    private final int value;

    /* loaded from: classes3.dex */
    class a implements c0.d<LabelDescriptor$ValueType> {
        a() {
        }

        @Override // com.google.protobuf.c0.d
        /* renamed from: a */
        public LabelDescriptor$ValueType findValueByNumber(int i10) {
            return LabelDescriptor$ValueType.forNumber(i10);
        }
    }

    /* loaded from: classes3.dex */
    private static final class b implements c0.e {

        /* renamed from: a  reason: collision with root package name */
        static final c0.e f18129a = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (LabelDescriptor$ValueType.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    LabelDescriptor$ValueType(int i10) {
        this.value = i10;
    }

    public static LabelDescriptor$ValueType forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return null;
                }
                return INT64;
            }
            return BOOL;
        }
        return STRING;
    }

    public static c0.d<LabelDescriptor$ValueType> internalGetValueMap() {
        return internalValueMap;
    }

    public static c0.e internalGetVerifier() {
        return b.f18129a;
    }

    @Override // com.google.protobuf.c0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static LabelDescriptor$ValueType valueOf(int i10) {
        return forNumber(i10);
    }
}
