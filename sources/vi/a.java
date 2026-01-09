package vi;

import java.util.Arrays;
/* compiled from: Apdu.java */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final byte f53915a;

    /* renamed from: b  reason: collision with root package name */
    private final byte f53916b;

    /* renamed from: c  reason: collision with root package name */
    private final byte f53917c;

    /* renamed from: d  reason: collision with root package name */
    private final byte f53918d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f53919e;

    private a(byte b10, byte b11, byte b12, byte b13, byte[] bArr) {
        this.f53915a = b10;
        this.f53916b = b11;
        this.f53917c = b12;
        this.f53918d = b13;
        this.f53919e = bArr == null ? new byte[0] : bArr;
    }

    private static byte f(int i10, String str) {
        if (i10 <= 255 && i10 >= -128) {
            return (byte) i10;
        }
        throw new IllegalArgumentException("Invalid value for " + str + ", must fit in a byte");
    }

    public byte a() {
        return this.f53915a;
    }

    public byte[] b() {
        byte[] bArr = this.f53919e;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public byte c() {
        return this.f53916b;
    }

    public byte d() {
        return this.f53917c;
    }

    public byte e() {
        return this.f53918d;
    }

    public a(int i10, int i11, int i12, int i13, byte[] bArr) {
        this(f(i10, "CLA"), f(i11, "INS"), f(i12, "P1"), f(i13, "P2"), bArr);
    }
}
