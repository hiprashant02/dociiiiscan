package com.google.zxing.qrcode.decoder;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
abstract class DataMask {
    private static final /* synthetic */ DataMask[] $VALUES;
    public static final DataMask DATA_MASK_000;
    public static final DataMask DATA_MASK_001;
    public static final DataMask DATA_MASK_010;
    public static final DataMask DATA_MASK_011;
    public static final DataMask DATA_MASK_100;
    public static final DataMask DATA_MASK_101;
    public static final DataMask DATA_MASK_110;
    public static final DataMask DATA_MASK_111;

    /* renamed from: com.google.zxing.qrcode.decoder.DataMask$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass1 extends DataMask {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i10, int i11) {
            if (((i10 + i11) & 1) == 0) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.google.zxing.qrcode.decoder.DataMask$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass2 extends DataMask {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i10, int i11) {
            if ((i10 & 1) == 0) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.google.zxing.qrcode.decoder.DataMask$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass3 extends DataMask {
        AnonymousClass3(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i10, int i11) {
            if (i11 % 3 == 0) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.google.zxing.qrcode.decoder.DataMask$4  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass4 extends DataMask {
        AnonymousClass4(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i10, int i11) {
            if ((i10 + i11) % 3 == 0) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.google.zxing.qrcode.decoder.DataMask$5  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass5 extends DataMask {
        AnonymousClass5(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i10, int i11) {
            if ((((i10 / 2) + (i11 / 3)) & 1) == 0) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.google.zxing.qrcode.decoder.DataMask$6  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass6 extends DataMask {
        AnonymousClass6(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i10, int i11) {
            if ((i10 * i11) % 6 == 0) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.google.zxing.qrcode.decoder.DataMask$7  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass7 extends DataMask {
        AnonymousClass7(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i10, int i11) {
            if ((i10 * i11) % 6 < 3) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.google.zxing.qrcode.decoder.DataMask$8  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass8 extends DataMask {
        AnonymousClass8(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        boolean isMasked(int i10, int i11) {
            if (((i10 + i11 + ((i10 * i11) % 3)) & 1) == 0) {
                return true;
            }
            return false;
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("DATA_MASK_000", 0);
        DATA_MASK_000 = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("DATA_MASK_001", 1);
        DATA_MASK_001 = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3("DATA_MASK_010", 2);
        DATA_MASK_010 = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4("DATA_MASK_011", 3);
        DATA_MASK_011 = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5("DATA_MASK_100", 4);
        DATA_MASK_100 = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6("DATA_MASK_101", 5);
        DATA_MASK_101 = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7("DATA_MASK_110", 6);
        DATA_MASK_110 = anonymousClass7;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8("DATA_MASK_111", 7);
        DATA_MASK_111 = anonymousClass8;
        $VALUES = new DataMask[]{anonymousClass1, anonymousClass2, anonymousClass3, anonymousClass4, anonymousClass5, anonymousClass6, anonymousClass7, anonymousClass8};
    }

    private DataMask(String str, int i10) {
    }

    public static DataMask valueOf(String str) {
        return (DataMask) Enum.valueOf(DataMask.class, str);
    }

    public static DataMask[] values() {
        return (DataMask[]) $VALUES.clone();
    }

    abstract boolean isMasked(int i10, int i11);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void unmaskBitMatrix(he.b bVar, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            for (int i12 = 0; i12 < i10; i12++) {
                if (isMasked(i11, i12)) {
                    bVar.d(i12, i11);
                }
            }
        }
    }

    /* synthetic */ DataMask(String str, int i10, AnonymousClass1 anonymousClass1) {
        this(str, i10);
    }
}
