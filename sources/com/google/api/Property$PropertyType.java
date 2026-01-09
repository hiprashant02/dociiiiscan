package com.google.api;

import com.google.protobuf.c0;
/* loaded from: classes3.dex */
public enum Property$PropertyType implements c0.c {
    UNSPECIFIED(0),
    INT64(1),
    BOOL(2),
    STRING(3),
    DOUBLE(4),
    UNRECOGNIZED(-1);
    
    public static final int BOOL_VALUE = 2;
    public static final int DOUBLE_VALUE = 4;
    public static final int INT64_VALUE = 1;
    public static final int STRING_VALUE = 3;
    public static final int UNSPECIFIED_VALUE = 0;
    private static final c0.d<Property$PropertyType> internalValueMap = new a();
    private final int value;

    /* loaded from: classes3.dex */
    class a implements c0.d<Property$PropertyType> {
        a() {
        }

        @Override // com.google.protobuf.c0.d
        /* renamed from: a */
        public Property$PropertyType findValueByNumber(int i10) {
            return Property$PropertyType.forNumber(i10);
        }
    }

    /* loaded from: classes3.dex */
    private static final class b implements c0.e {

        /* renamed from: a  reason: collision with root package name */
        static final c0.e f18133a = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (Property$PropertyType.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    Property$PropertyType(int i10) {
        this.value = i10;
    }

    public static Property$PropertyType forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            return null;
                        }
                        return DOUBLE;
                    }
                    return STRING;
                }
                return BOOL;
            }
            return INT64;
        }
        return UNSPECIFIED;
    }

    public static c0.d<Property$PropertyType> internalGetValueMap() {
        return internalValueMap;
    }

    public static c0.e internalGetVerifier() {
        return b.f18133a;
    }

    @Override // com.google.protobuf.c0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static Property$PropertyType valueOf(int i10) {
        return forNumber(i10);
    }
}
