package com.google.common.hash;

import com.google.common.primitives.Longs;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
abstract class LittleEndianByteArray$JavaLittleEndianBytes {
    public static final LittleEndianByteArray$JavaLittleEndianBytes INSTANCE = new AnonymousClass1("INSTANCE", 0);
    private static final /* synthetic */ LittleEndianByteArray$JavaLittleEndianBytes[] $VALUES = $values();

    /* renamed from: com.google.common.hash.LittleEndianByteArray$JavaLittleEndianBytes$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass1 extends LittleEndianByteArray$JavaLittleEndianBytes {
        AnonymousClass1(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.hash.LittleEndianByteArray$JavaLittleEndianBytes
        public long getLongLittleEndian(byte[] bArr, int i10) {
            return Longs.b(bArr[i10 + 7], bArr[i10 + 6], bArr[i10 + 5], bArr[i10 + 4], bArr[i10 + 3], bArr[i10 + 2], bArr[i10 + 1], bArr[i10]);
        }

        @Override // com.google.common.hash.LittleEndianByteArray$JavaLittleEndianBytes
        public void putLongLittleEndian(byte[] bArr, int i10, long j10) {
            long j11 = 255;
            for (int i11 = 0; i11 < 8; i11++) {
                bArr[i10 + i11] = (byte) ((j10 & j11) >> (i11 * 8));
                j11 <<= 8;
            }
        }
    }

    private static /* synthetic */ LittleEndianByteArray$JavaLittleEndianBytes[] $values() {
        return new LittleEndianByteArray$JavaLittleEndianBytes[]{INSTANCE};
    }

    private LittleEndianByteArray$JavaLittleEndianBytes(String str, int i10) {
    }

    public static LittleEndianByteArray$JavaLittleEndianBytes valueOf(String str) {
        return (LittleEndianByteArray$JavaLittleEndianBytes) Enum.valueOf(LittleEndianByteArray$JavaLittleEndianBytes.class, str);
    }

    public static LittleEndianByteArray$JavaLittleEndianBytes[] values() {
        return (LittleEndianByteArray$JavaLittleEndianBytes[]) $VALUES.clone();
    }

    public abstract /* synthetic */ long getLongLittleEndian(byte[] bArr, int i10);

    public abstract /* synthetic */ void putLongLittleEndian(byte[] bArr, int i10, long j10);
}
