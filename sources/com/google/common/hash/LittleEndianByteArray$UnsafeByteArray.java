package com.google.common.hash;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class LittleEndianByteArray$UnsafeByteArray {
    private static final int BYTE_ARRAY_BASE_OFFSET;
    private static final Unsafe theUnsafe;
    public static final LittleEndianByteArray$UnsafeByteArray UNSAFE_LITTLE_ENDIAN = new AnonymousClass1("UNSAFE_LITTLE_ENDIAN", 0);
    public static final LittleEndianByteArray$UnsafeByteArray UNSAFE_BIG_ENDIAN = new AnonymousClass2("UNSAFE_BIG_ENDIAN", 1);
    private static final /* synthetic */ LittleEndianByteArray$UnsafeByteArray[] $VALUES = $values();

    /* renamed from: com.google.common.hash.LittleEndianByteArray$UnsafeByteArray$1 */
    /* loaded from: classes3.dex */
    enum AnonymousClass1 extends LittleEndianByteArray$UnsafeByteArray {
        AnonymousClass1(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
        public long getLongLittleEndian(byte[] bArr, int i10) {
            return LittleEndianByteArray$UnsafeByteArray.theUnsafe.getLong(bArr, i10 + LittleEndianByteArray$UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET);
        }

        @Override // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
        public void putLongLittleEndian(byte[] bArr, int i10, long j10) {
            LittleEndianByteArray$UnsafeByteArray.theUnsafe.putLong(bArr, i10 + LittleEndianByteArray$UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET, j10);
        }
    }

    /* renamed from: com.google.common.hash.LittleEndianByteArray$UnsafeByteArray$2 */
    /* loaded from: classes3.dex */
    enum AnonymousClass2 extends LittleEndianByteArray$UnsafeByteArray {
        AnonymousClass2(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
        public long getLongLittleEndian(byte[] bArr, int i10) {
            return Long.reverseBytes(LittleEndianByteArray$UnsafeByteArray.theUnsafe.getLong(bArr, i10 + LittleEndianByteArray$UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET));
        }

        @Override // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
        public void putLongLittleEndian(byte[] bArr, int i10, long j10) {
            LittleEndianByteArray$UnsafeByteArray.theUnsafe.putLong(bArr, i10 + LittleEndianByteArray$UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET, Long.reverseBytes(j10));
        }
    }

    private static /* synthetic */ LittleEndianByteArray$UnsafeByteArray[] $values() {
        return new LittleEndianByteArray$UnsafeByteArray[]{UNSAFE_LITTLE_ENDIAN, UNSAFE_BIG_ENDIAN};
    }

    static {
        Unsafe unsafe = getUnsafe();
        theUnsafe = unsafe;
        BYTE_ARRAY_BASE_OFFSET = unsafe.arrayBaseOffset(byte[].class);
        if (unsafe.arrayIndexScale(byte[].class) == 1) {
            return;
        }
        throw new AssertionError();
    }

    private LittleEndianByteArray$UnsafeByteArray(String str, int i10) {
        super(str, i10);
    }

    private static Unsafe getUnsafe() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new h());
        }
    }

    public static /* synthetic */ Unsafe lambda$getUnsafe$0() {
        Field[] declaredFields;
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    public static LittleEndianByteArray$UnsafeByteArray valueOf(String str) {
        return (LittleEndianByteArray$UnsafeByteArray) Enum.valueOf(LittleEndianByteArray$UnsafeByteArray.class, str);
    }

    public static LittleEndianByteArray$UnsafeByteArray[] values() {
        return (LittleEndianByteArray$UnsafeByteArray[]) $VALUES.clone();
    }

    public abstract /* synthetic */ long getLongLittleEndian(byte[] bArr, int i10);

    public abstract /* synthetic */ void putLongLittleEndian(byte[] bArr, int i10, long j10);
}
