package com.google.protobuf;

import com.google.protobuf.c0;
/* loaded from: classes2.dex */
public enum DescriptorProtos$MethodOptions$IdempotencyLevel implements c0.c {
    IDEMPOTENCY_UNKNOWN(0),
    NO_SIDE_EFFECTS(1),
    IDEMPOTENT(2);
    
    public static final int IDEMPOTENCY_UNKNOWN_VALUE = 0;
    public static final int IDEMPOTENT_VALUE = 2;
    public static final int NO_SIDE_EFFECTS_VALUE = 1;
    private static final c0.d<DescriptorProtos$MethodOptions$IdempotencyLevel> internalValueMap = new a();
    private final int value;

    /* loaded from: classes2.dex */
    class a implements c0.d<DescriptorProtos$MethodOptions$IdempotencyLevel> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.protobuf.c0.d
        public DescriptorProtos$MethodOptions$IdempotencyLevel findValueByNumber(int i10) {
            return DescriptorProtos$MethodOptions$IdempotencyLevel.forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    private static final class b implements c0.e {
        static final c0.e INSTANCE = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (DescriptorProtos$MethodOptions$IdempotencyLevel.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    DescriptorProtos$MethodOptions$IdempotencyLevel(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$MethodOptions$IdempotencyLevel forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return null;
                }
                return IDEMPOTENT;
            }
            return NO_SIDE_EFFECTS;
        }
        return IDEMPOTENCY_UNKNOWN;
    }

    public static c0.d<DescriptorProtos$MethodOptions$IdempotencyLevel> internalGetValueMap() {
        return internalValueMap;
    }

    public static c0.e internalGetVerifier() {
        return b.INSTANCE;
    }

    @Override // com.google.protobuf.c0.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$MethodOptions$IdempotencyLevel valueOf(int i10) {
        return forNumber(i10);
    }
}
