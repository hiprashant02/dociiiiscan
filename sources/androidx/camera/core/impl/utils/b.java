package androidx.camera.core.impl.utils;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
/* compiled from: ExifAttribute.java */
/* loaded from: classes.dex */
final class b {

    /* renamed from: e  reason: collision with root package name */
    static final Charset f3071e = StandardCharsets.US_ASCII;

    /* renamed from: f  reason: collision with root package name */
    static final String[] f3072f = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: g  reason: collision with root package name */
    static final int[] f3073g = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: h  reason: collision with root package name */
    static final byte[] f3074h = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: a  reason: collision with root package name */
    public final int f3075a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3076b;

    /* renamed from: c  reason: collision with root package name */
    public final long f3077c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f3078d;

    b(int i10, int i11, byte[] bArr) {
        this(i10, i11, -1L, bArr);
    }

    public static b a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new b(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(f3071e);
        return new b(1, bytes.length, bytes);
    }

    public static b b(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[f3073g[12] * dArr.length]);
        wrap.order(byteOrder);
        for (double d10 : dArr) {
            wrap.putDouble(d10);
        }
        return new b(12, dArr.length, wrap.array());
    }

    public static b c(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[f3073g[9] * iArr.length]);
        wrap.order(byteOrder);
        for (int i10 : iArr) {
            wrap.putInt(i10);
        }
        return new b(9, iArr.length, wrap.array());
    }

    public static b d(e[] eVarArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[f3073g[10] * eVarArr.length]);
        wrap.order(byteOrder);
        for (e eVar : eVarArr) {
            wrap.putInt((int) eVar.b());
            wrap.putInt((int) eVar.a());
        }
        return new b(10, eVarArr.length, wrap.array());
    }

    public static b e(String str) {
        byte[] bytes = (str + (char) 0).getBytes(f3071e);
        return new b(2, bytes.length, bytes);
    }

    public static b f(long j10, ByteOrder byteOrder) {
        return g(new long[]{j10}, byteOrder);
    }

    public static b g(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[f3073g[4] * jArr.length]);
        wrap.order(byteOrder);
        for (long j10 : jArr) {
            wrap.putInt((int) j10);
        }
        return new b(4, jArr.length, wrap.array());
    }

    public static b h(e[] eVarArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[f3073g[5] * eVarArr.length]);
        wrap.order(byteOrder);
        for (e eVar : eVarArr) {
            wrap.putInt((int) eVar.b());
            wrap.putInt((int) eVar.a());
        }
        return new b(5, eVarArr.length, wrap.array());
    }

    public static b i(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[f3073g[3] * iArr.length]);
        wrap.order(byteOrder);
        for (int i10 : iArr) {
            wrap.putShort((short) i10);
        }
        return new b(3, iArr.length, wrap.array());
    }

    public int j() {
        return f3073g[this.f3075a] * this.f3076b;
    }

    public String toString() {
        return "(" + f3072f[this.f3075a] + ", data length:" + this.f3078d.length + ")";
    }

    b(int i10, int i11, long j10, byte[] bArr) {
        this.f3075a = i10;
        this.f3076b = i11;
        this.f3077c = j10;
        this.f3078d = bArr;
    }
}
