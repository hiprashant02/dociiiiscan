package com.google.protobuf;

import com.google.protobuf.c0;
/* loaded from: classes2.dex */
public enum DescriptorProtos$FieldOptions$JSType implements c0.c {
    JS_NORMAL(0),
    JS_STRING(1),
    JS_NUMBER(2);
    
    public static final int JS_NORMAL_VALUE = 0;
    public static final int JS_NUMBER_VALUE = 2;
    public static final int JS_STRING_VALUE = 1;
    private static final c0.d<DescriptorProtos$FieldOptions$JSType> internalValueMap = new a();
    private final int value;

    /* loaded from: classes2.dex */
    class a implements c0.d<DescriptorProtos$FieldOptions$JSType> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.protobuf.c0.d
        public DescriptorProtos$FieldOptions$JSType findValueByNumber(int i10) {
            return DescriptorProtos$FieldOptions$JSType.forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    private static final class b implements c0.e {
        static final c0.e INSTANCE = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (DescriptorProtos$FieldOptions$JSType.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    DescriptorProtos$FieldOptions$JSType(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FieldOptions$JSType forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return null;
                }
                return JS_NUMBER;
            }
            return JS_STRING;
        }
        return JS_NORMAL;
    }

    public static c0.d<DescriptorProtos$FieldOptions$JSType> internalGetValueMap() {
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
    public static DescriptorProtos$FieldOptions$JSType valueOf(int i10) {
        return forNumber(i10);
    }
}
