package oo;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: oo.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0656a<T> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        private final T[] f49686a;

        /* renamed from: b  reason: collision with root package name */
        private int f49687b = 0;

        public C0656a(T[] tArr) {
            this.f49686a = tArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f49687b < this.f49686a.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            int i10 = this.f49687b;
            T[] tArr = this.f49686a;
            if (i10 != tArr.length) {
                this.f49687b = i10 + 1;
                return tArr[i10];
            }
            throw new NoSuchElementException("Out of elements: " + this.f49687b);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Cannot remove element from an Array.");
        }
    }

    public static boolean a(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    public static boolean b(char[] cArr, char[] cArr2) {
        return Arrays.equals(cArr, cArr2);
    }

    public static boolean c(int[] iArr, int[] iArr2) {
        return Arrays.equals(iArr, iArr2);
    }

    public static boolean d(short[] sArr, short[] sArr2) {
        return Arrays.equals(sArr, sArr2);
    }

    public static byte[] e(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static int[] f(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        return (int[]) iArr.clone();
    }

    public static long[] g(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        return (long[]) jArr.clone();
    }

    public static short[] h(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        return (short[]) sArr.clone();
    }

    public static byte[] i(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return e(bArr2);
        }
        if (bArr2 == null) {
            return e(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] j(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return i(bArr2, bArr3);
        }
        if (bArr2 == null) {
            return i(bArr, bArr3);
        }
        if (bArr3 == null) {
            return i(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        int length = bArr.length + 0;
        System.arraycopy(bArr2, 0, bArr4, length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, length + bArr2.length, bArr3.length);
        return bArr4;
    }

    public static byte[] k(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr == null) {
            return j(bArr2, bArr3, bArr4);
        }
        if (bArr2 == null) {
            return j(bArr, bArr3, bArr4);
        }
        if (bArr3 == null) {
            return j(bArr, bArr2, bArr4);
        }
        if (bArr4 == null) {
            return j(bArr, bArr2, bArr3);
        }
        byte[] bArr5 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        int length = bArr.length + 0;
        System.arraycopy(bArr2, 0, bArr5, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr5, length2, bArr3.length);
        System.arraycopy(bArr4, 0, bArr5, length2 + bArr3.length, bArr4.length);
        return bArr5;
    }

    public static boolean l(byte[] bArr, byte[] bArr2) {
        int length;
        if (bArr == null || bArr2 == null) {
            return false;
        }
        if (bArr == bArr2) {
            return true;
        }
        if (bArr.length < bArr2.length) {
            length = bArr.length;
        } else {
            length = bArr2.length;
        }
        int length2 = bArr.length ^ bArr2.length;
        for (int i10 = 0; i10 != length; i10++) {
            length2 |= bArr[i10] ^ bArr2[i10];
        }
        while (length < bArr2.length) {
            byte b10 = bArr2[length];
            length2 |= b10 ^ (~b10);
            length++;
        }
        if (length2 != 0) {
            return false;
        }
        return true;
    }

    public static byte[] m(byte[] bArr, int i10, int i11) {
        int o10 = o(i10, i11);
        byte[] bArr2 = new byte[o10];
        System.arraycopy(bArr, i10, bArr2, 0, Math.min(bArr.length - i10, o10));
        return bArr2;
    }

    public static void n(byte[] bArr, byte b10) {
        Arrays.fill(bArr, b10);
    }

    private static int o(int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 >= 0) {
            return i12;
        }
        StringBuffer stringBuffer = new StringBuffer(i10);
        stringBuffer.append(" > ");
        stringBuffer.append(i11);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public static int p(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length >= 0) {
                i10 = (i10 * 257) ^ bArr[length];
            } else {
                return i10;
            }
        }
    }

    public static int q(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            return 0;
        }
        int i12 = i11 + 1;
        while (true) {
            i11--;
            if (i11 >= 0) {
                i12 = (i12 * 257) ^ bArr[i10 + i11];
            } else {
                return i12;
            }
        }
    }

    public static int r(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length >= 0) {
                i10 = (i10 * 257) ^ cArr[length];
            } else {
                return i10;
            }
        }
    }

    public static int s(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length >= 0) {
                i10 = (i10 * 257) ^ iArr[length];
            } else {
                return i10;
            }
        }
    }

    public static int t(short[] sArr) {
        if (sArr == null) {
            return 0;
        }
        int length = sArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length >= 0) {
                i10 = (i10 * 257) ^ (sArr[length] & 255);
            } else {
                return i10;
            }
        }
    }

    public static int u(short[][] sArr) {
        int i10 = 0;
        for (int i11 = 0; i11 != sArr.length; i11++) {
            i10 = (i10 * 257) + t(sArr[i11]);
        }
        return i10;
    }

    public static int v(short[][][] sArr) {
        int i10 = 0;
        for (int i11 = 0; i11 != sArr.length; i11++) {
            i10 = (i10 * 257) + u(sArr[i11]);
        }
        return i10;
    }

    public static boolean w(Object[] objArr) {
        if (objArr == null) {
            return true;
        }
        for (Object obj : objArr) {
            if (obj == null) {
                return true;
            }
        }
        return false;
    }

    public static byte[] x(byte[] bArr, byte b10) {
        if (bArr == null) {
            return new byte[]{b10};
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, length);
        bArr2[0] = b10;
        return bArr2;
    }
}
