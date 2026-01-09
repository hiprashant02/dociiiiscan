package org.tensorflow;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.HashMap;
/* loaded from: classes5.dex */
public final class Tensor<T> implements AutoCloseable {

    /* renamed from: d  reason: collision with root package name */
    private static HashMap<Class<?>, DataType> f49964d;

    /* renamed from: a  reason: collision with root package name */
    private long f49965a;

    /* renamed from: b  reason: collision with root package name */
    private DataType f49966b;

    /* renamed from: c  reason: collision with root package name */
    private long[] f49967c = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f49968a;

        static {
            int[] iArr = new int[DataType.values().length];
            f49968a = iArr;
            try {
                iArr[DataType.FLOAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49968a[DataType.INT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f49968a[DataType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f49968a[DataType.INT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f49968a[DataType.BOOL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f49968a[DataType.UINT8.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f49968a[DataType.STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        HashMap<Class<?>, DataType> hashMap = new HashMap<>();
        f49964d = hashMap;
        Class<?> cls = Integer.TYPE;
        DataType dataType = DataType.INT32;
        hashMap.put(cls, dataType);
        f49964d.put(Integer.class, dataType);
        HashMap<Class<?>, DataType> hashMap2 = f49964d;
        Class<?> cls2 = Long.TYPE;
        DataType dataType2 = DataType.INT64;
        hashMap2.put(cls2, dataType2);
        f49964d.put(Long.class, dataType2);
        HashMap<Class<?>, DataType> hashMap3 = f49964d;
        Class<?> cls3 = Float.TYPE;
        DataType dataType3 = DataType.FLOAT;
        hashMap3.put(cls3, dataType3);
        f49964d.put(Float.class, dataType3);
        HashMap<Class<?>, DataType> hashMap4 = f49964d;
        Class<?> cls4 = Double.TYPE;
        DataType dataType4 = DataType.DOUBLE;
        hashMap4.put(cls4, dataType4);
        f49964d.put(Double.class, dataType4);
        HashMap<Class<?>, DataType> hashMap5 = f49964d;
        Class<?> cls5 = Byte.TYPE;
        DataType dataType5 = DataType.STRING;
        hashMap5.put(cls5, dataType5);
        f49964d.put(Byte.class, dataType5);
        HashMap<Class<?>, DataType> hashMap6 = f49964d;
        Class<?> cls6 = Boolean.TYPE;
        DataType dataType6 = DataType.BOOL;
        hashMap6.put(cls6, dataType6);
        f49964d.put(Boolean.class, dataType6);
        TensorFlow.a();
    }

    private Tensor(DataType dataType) {
        this.f49966b = dataType;
    }

    private static native long allocate(int i10, long[] jArr, long j10);

    private static native long allocateNonScalarBytes(long[] jArr, Object[] objArr);

    private static native long allocateScalarBytes(byte[] bArr);

    private static <T> Tensor<T> b(DataType dataType, long[] jArr, int i10) {
        int u10 = u(jArr);
        if (dataType != DataType.STRING) {
            if (i10 == u10) {
                i10 = n(dataType) * u10;
            } else {
                throw s(i10, jArr);
            }
        }
        Tensor<T> tensor = new Tensor<>(dataType);
        ((Tensor) tensor).f49967c = Arrays.copyOf(jArr, jArr.length);
        ((Tensor) tensor).f49965a = allocate(((Tensor) tensor).f49966b.c(), ((Tensor) tensor).f49967c, i10);
        return tensor;
    }

    private static native ByteBuffer buffer(long j10);

    private ByteBuffer c() {
        return buffer(this.f49965a).order(ByteOrder.nativeOrder());
    }

    public static <T> Tensor<T> d(Class<T> cls, long[] jArr, ByteBuffer byteBuffer) {
        return (Tensor<T>) f(DataType.fromClass(cls), jArr, byteBuffer);
    }

    private static native void delete(long j10);

    private static native int dtype(long j10);

    private static Tensor<?> f(DataType dataType, long[] jArr, ByteBuffer byteBuffer) {
        int remaining;
        if (dataType != DataType.STRING) {
            int n10 = n(dataType);
            if (byteBuffer.remaining() % n10 == 0) {
                remaining = byteBuffer.remaining() / n10;
            } else {
                throw new IllegalArgumentException(String.format("ByteBuffer with %d bytes is not compatible with a %s Tensor (%d bytes/element)", Integer.valueOf(byteBuffer.remaining()), dataType.toString(), Integer.valueOf(n10)));
            }
        } else {
            remaining = byteBuffer.remaining();
        }
        Tensor<?> b10 = b(dataType, jArr, remaining);
        b10.c().put(byteBuffer);
        return b10;
    }

    public static Tensor<Float> k(long[] jArr, FloatBuffer floatBuffer) {
        Tensor<Float> b10 = b(DataType.FLOAT, jArr, floatBuffer.remaining());
        b10.c().asFloatBuffer().put(floatBuffer);
        return b10;
    }

    private static int n(DataType dataType) {
        switch (a.f49968a[dataType.ordinal()]) {
            case 1:
            case 2:
                return 4;
            case 3:
            case 4:
                return 8;
            case 5:
            case 6:
                return 1;
            case 7:
                throw new IllegalArgumentException("STRING tensors do not have a fixed element size");
            default:
                throw new IllegalArgumentException("DataType " + dataType + " is not supported yet");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Tensor<?> q(long j10) {
        Tensor<?> tensor = new Tensor<>(DataType.fromC(dtype(j10)));
        ((Tensor) tensor).f49967c = shape(j10);
        ((Tensor) tensor).f49965a = j10;
        return tensor;
    }

    private static native void readNDArray(long j10, Object obj);

    private static IllegalArgumentException s(int i10, long[] jArr) {
        return new IllegalArgumentException(String.format("buffer with %d elements is not compatible with a Tensor with shape %s", Integer.valueOf(i10), Arrays.toString(jArr)));
    }

    private static native boolean scalarBoolean(long j10);

    private static native byte[] scalarBytes(long j10);

    private static native double scalarDouble(long j10);

    private static native float scalarFloat(long j10);

    private static native int scalarInt(long j10);

    private static native long scalarLong(long j10);

    private static native void setValue(long j10, Object obj);

    private static native long[] shape(long j10);

    private static IllegalArgumentException t(Buffer buffer, DataType dataType) {
        return new IllegalArgumentException(String.format("cannot use %s with Tensor of type %s", buffer.getClass().getName(), dataType));
    }

    private static int u(long[] jArr) {
        int i10 = 1;
        for (long j10 : jArr) {
            i10 *= (int) j10;
        }
        return i10;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        long j10 = this.f49965a;
        if (j10 != 0) {
            delete(j10);
            this.f49965a = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long r() {
        return this.f49965a;
    }

    public String toString() {
        return String.format("%s tensor with shape %s", this.f49966b.toString(), Arrays.toString(v()));
    }

    public long[] v() {
        return this.f49967c;
    }

    public void w(FloatBuffer floatBuffer) {
        DataType dataType = this.f49966b;
        if (dataType == DataType.FLOAT) {
            floatBuffer.put(c().asFloatBuffer());
            return;
        }
        throw t(floatBuffer, dataType);
    }
}
