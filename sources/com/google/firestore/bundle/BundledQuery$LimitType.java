package com.google.firestore.bundle;

import com.google.protobuf.c0;
/* loaded from: classes2.dex */
public enum BundledQuery$LimitType implements c0.c {
    FIRST(0),
    LAST(1),
    UNRECOGNIZED(-1);
    
    public static final int FIRST_VALUE = 0;
    public static final int LAST_VALUE = 1;
    private static final c0.d<BundledQuery$LimitType> internalValueMap = new a();
    private final int value;

    /* loaded from: classes2.dex */
    class a implements c0.d<BundledQuery$LimitType> {
        a() {
        }

        @Override // com.google.protobuf.c0.d
        /* renamed from: a */
        public BundledQuery$LimitType findValueByNumber(int i10) {
            return BundledQuery$LimitType.forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    private static final class b implements c0.e {

        /* renamed from: a  reason: collision with root package name */
        static final c0.e f19837a = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (BundledQuery$LimitType.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    BundledQuery$LimitType(int i10) {
        this.value = i10;
    }

    public static BundledQuery$LimitType forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return null;
            }
            return LAST;
        }
        return FIRST;
    }

    public static c0.d<BundledQuery$LimitType> internalGetValueMap() {
        return internalValueMap;
    }

    public static c0.e internalGetVerifier() {
        return b.f19837a;
    }

    @Override // com.google.protobuf.c0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static BundledQuery$LimitType valueOf(int i10) {
        return forNumber(i10);
    }
}
