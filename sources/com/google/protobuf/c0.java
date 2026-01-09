package com.google.protobuf;

import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
/* compiled from: Internal.java */
/* loaded from: classes2.dex */
public final class c0 {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final ByteBuffer EMPTY_BYTE_BUFFER;
    public static final l EMPTY_CODED_INPUT_STREAM;
    static final Charset US_ASCII = Charset.forName("US-ASCII");
    static final Charset UTF_8 = Charset.forName("UTF-8");
    static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface a extends i<Boolean> {
        void addBoolean(boolean z10);

        boolean getBoolean(int i10);

        @Override // com.google.protobuf.c0.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.c0.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.c0.i, com.google.protobuf.c0.g
        a mutableCopyWithCapacity(int i10);

        boolean setBoolean(int i10, boolean z10);
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface b extends i<Double> {
        void addDouble(double d10);

        double getDouble(int i10);

        @Override // com.google.protobuf.c0.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.c0.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.c0.i, com.google.protobuf.c0.g
        b mutableCopyWithCapacity(int i10);

        double setDouble(int i10, double d10);
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface c {
        int getNumber();
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface d<T extends c> {
        T findValueByNumber(int i10);
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface e {
        boolean isInRange(int i10);
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface f extends i<Float> {
        void addFloat(float f10);

        float getFloat(int i10);

        @Override // com.google.protobuf.c0.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.c0.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.c0.i, com.google.protobuf.c0.g
        f mutableCopyWithCapacity(int i10);

        float setFloat(int i10, float f10);
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface g extends i<Integer> {
        void addInt(int i10);

        int getInt(int i10);

        @Override // com.google.protobuf.c0.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.c0.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.c0.i, com.google.protobuf.c0.g
        g mutableCopyWithCapacity(int i10);

        int setInt(int i10, int i11);
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface h extends i<Long> {
        void addLong(long j10);

        long getLong(int i10);

        @Override // com.google.protobuf.c0.i
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.c0.i
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.c0.i, com.google.protobuf.c0.g
        h mutableCopyWithCapacity(int i10);

        long setLong(int i10, long j10);
    }

    /* compiled from: Internal.java */
    /* loaded from: classes2.dex */
    public interface i<E> extends List<E>, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        i<E> mutableCopyWithCapacity(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_BYTE_BUFFER = ByteBuffer.wrap(bArr);
        EMPTY_CODED_INPUT_STREAM = l.newInstance(bArr);
    }

    private c0() {
    }

    public static byte[] byteArrayDefaultValue(String str) {
        return str.getBytes(ISO_8859_1);
    }

    public static ByteBuffer byteBufferDefaultValue(String str) {
        return ByteBuffer.wrap(byteArrayDefaultValue(str));
    }

    public static k bytesDefaultValue(String str) {
        return k.copyFrom(str.getBytes(ISO_8859_1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T checkNotNull(T t10) {
        t10.getClass();
        return t10;
    }

    public static ByteBuffer copyByteBuffer(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.clear();
        ByteBuffer allocate = ByteBuffer.allocate(duplicate.capacity());
        allocate.put(duplicate);
        allocate.clear();
        return allocate;
    }

    public static boolean equals(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean equalsByteBuffer(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (byteBuffer.capacity() != byteBuffer2.capacity()) {
            return false;
        }
        ByteBuffer duplicate = byteBuffer.duplicate();
        e0.clear(duplicate);
        ByteBuffer duplicate2 = byteBuffer2.duplicate();
        e0.clear(duplicate2);
        return duplicate.equals(duplicate2);
    }

    public static <T extends t0> T getDefaultInstance(Class<T> cls) {
        try {
            Method method = cls.getMethod("getDefaultInstance", new Class[0]);
            return (T) method.invoke(method, new Object[0]);
        } catch (Exception e10) {
            throw new RuntimeException("Failed to get default instance for " + cls, e10);
        }
    }

    public static int hashBoolean(boolean z10) {
        if (z10) {
            return 1231;
        }
        return 1237;
    }

    public static int hashCode(List<byte[]> list) {
        int i10 = 1;
        for (byte[] bArr : list) {
            i10 = (i10 * 31) + hashCode(bArr);
        }
        return i10;
    }

    public static int hashCodeByteBuffer(List<ByteBuffer> list) {
        int i10 = 1;
        for (ByteBuffer byteBuffer : list) {
            i10 = (i10 * 31) + hashCodeByteBuffer(byteBuffer);
        }
        return i10;
    }

    public static int hashEnum(c cVar) {
        return cVar.getNumber();
    }

    public static int hashEnumList(List<? extends c> list) {
        int i10 = 1;
        for (c cVar : list) {
            i10 = (i10 * 31) + hashEnum(cVar);
        }
        return i10;
    }

    public static int hashLong(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static boolean isValidUtf8(k kVar) {
        return kVar.isValidUtf8();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object mergeMessage(Object obj, Object obj2) {
        return ((t0) obj).toBuilder().mergeFrom((t0) obj2).buildPartial();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int partialHash(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static String stringDefaultValue(String str) {
        return new String(str.getBytes(ISO_8859_1), UTF_8);
    }

    public static byte[] toByteArray(String str) {
        return str.getBytes(UTF_8);
    }

    public static String toStringUtf8(byte[] bArr) {
        return new String(bArr, UTF_8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T checkNotNull(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return y1.isValidUtf8(bArr);
    }

    public static int hashCode(byte[] bArr) {
        return hashCode(bArr, 0, bArr.length);
    }

    public static int hashCodeByteBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int partialHash = partialHash(byteBuffer.capacity(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            if (partialHash == 0) {
                return 1;
            }
            return partialHash;
        }
        int capacity = byteBuffer.capacity() <= 4096 ? byteBuffer.capacity() : 4096;
        byte[] bArr = new byte[capacity];
        ByteBuffer duplicate = byteBuffer.duplicate();
        e0.clear(duplicate);
        int capacity2 = byteBuffer.capacity();
        while (duplicate.remaining() > 0) {
            int remaining = duplicate.remaining() <= capacity ? duplicate.remaining() : capacity;
            duplicate.get(bArr, 0, remaining);
            capacity2 = partialHash(capacity2, bArr, 0, remaining);
        }
        if (capacity2 == 0) {
            return 1;
        }
        return capacity2;
    }

    static int hashCode(byte[] bArr, int i10, int i11) {
        int partialHash = partialHash(i11, bArr, i10, i11);
        if (partialHash == 0) {
            return 1;
        }
        return partialHash;
    }

    public static boolean equalsByteBuffer(List<ByteBuffer> list, List<ByteBuffer> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!equalsByteBuffer(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }
}
