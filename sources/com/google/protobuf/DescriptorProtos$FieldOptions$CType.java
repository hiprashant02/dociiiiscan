package com.google.protobuf;

import com.google.protobuf.c0;
/* loaded from: classes2.dex */
public enum DescriptorProtos$FieldOptions$CType implements c0.c {
    STRING(0),
    CORD(1),
    STRING_PIECE(2);
    
    public static final int CORD_VALUE = 1;
    public static final int STRING_PIECE_VALUE = 2;
    public static final int STRING_VALUE = 0;
    private static final c0.d<DescriptorProtos$FieldOptions$CType> internalValueMap = new a();
    private final int value;

    /* loaded from: classes2.dex */
    class a implements c0.d<DescriptorProtos$FieldOptions$CType> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.protobuf.c0.d
        public DescriptorProtos$FieldOptions$CType findValueByNumber(int i10) {
            return DescriptorProtos$FieldOptions$CType.forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    private static final class b implements c0.e {
        static final c0.e INSTANCE = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (DescriptorProtos$FieldOptions$CType.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    DescriptorProtos$FieldOptions$CType(int i10) {
        this.value = i10;
    }

    public static DescriptorProtos$FieldOptions$CType forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return null;
                }
                return STRING_PIECE;
            }
            return CORD;
        }
        return STRING;
    }

    public static c0.d<DescriptorProtos$FieldOptions$CType> internalGetValueMap() {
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
    public static DescriptorProtos$FieldOptions$CType valueOf(int i10) {
        return forNumber(i10);
    }
}
