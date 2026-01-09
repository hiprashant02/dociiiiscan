package com.lowagie.text.pdf;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.OutputStream;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
/* compiled from: ByteBuffer.java */
/* loaded from: classes4.dex */
public class e extends OutputStream {

    /* renamed from: c  reason: collision with root package name */
    private static int f29437c;

    /* renamed from: d  reason: collision with root package name */
    private static byte[][] f29438d = new byte[0];

    /* renamed from: e  reason: collision with root package name */
    private static final char[] f29439e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

    /* renamed from: f  reason: collision with root package name */
    private static final byte[] f29440f = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: g  reason: collision with root package name */
    public static boolean f29441g = false;

    /* renamed from: h  reason: collision with root package name */
    private static final DecimalFormatSymbols f29442h = new DecimalFormatSymbols(Locale.US);

    /* renamed from: a  reason: collision with root package name */
    protected int f29443a;

    /* renamed from: b  reason: collision with root package name */
    protected byte[] f29444b;

    public e() {
        this(128);
    }

    public static String v(double d10) {
        return w(d10, null);
    }

    public static String w(double d10, e eVar) {
        boolean z10;
        byte[] bArr;
        double d11 = d10;
        if (f29441g) {
            String format = new DecimalFormat("0.######", f29442h).format(d11);
            if (eVar == null) {
                return format;
            }
            eVar.q(format);
            return null;
        } else if (Math.abs(d10) < 1.5E-5d) {
            if (eVar != null) {
                eVar.b((byte) 48);
                return null;
            }
            return "0";
        } else {
            int i10 = 0;
            if (d11 < 0.0d) {
                d11 = -d11;
                z10 = true;
            } else {
                z10 = false;
            }
            int i11 = 100000;
            if (d11 < 1.0d) {
                double d12 = d11 + 5.0E-6d;
                if (d12 >= 1.0d) {
                    if (!z10) {
                        if (eVar != null) {
                            eVar.b((byte) 49);
                            return null;
                        }
                        return "1";
                    } else if (eVar != null) {
                        eVar.b((byte) 45);
                        eVar.b((byte) 49);
                        return null;
                    } else {
                        return "-1";
                    }
                } else if (eVar != null) {
                    int i12 = (int) (d12 * 100000.0d);
                    if (z10) {
                        eVar.b((byte) 45);
                    }
                    eVar.b((byte) 48);
                    eVar.b((byte) 46);
                    eVar.b((byte) ((i12 / 10000) + 48));
                    if (i12 % 10000 != 0) {
                        eVar.b((byte) (((i12 / 1000) % 10) + 48));
                        if (i12 % 1000 != 0) {
                            eVar.b((byte) (((i12 / 100) % 10) + 48));
                            if (i12 % 100 != 0) {
                                eVar.b((byte) (((i12 / 10) % 10) + 48));
                                int i13 = i12 % 10;
                                if (i13 != 0) {
                                    eVar.b((byte) (i13 + 48));
                                }
                            }
                        }
                    }
                    return null;
                } else {
                    int i14 = (int) (d12 * 100000);
                    StringBuilder sb2 = new StringBuilder();
                    if (z10) {
                        sb2.append('-');
                    }
                    sb2.append("0.");
                    while (true) {
                        i11 /= 10;
                        if (i14 >= i11) {
                            break;
                        }
                        sb2.append('0');
                    }
                    sb2.append(i14);
                    int length = sb2.length() - 1;
                    while (sb2.charAt(length) == '0') {
                        length--;
                    }
                    sb2.setLength(length + 1);
                    return sb2.toString();
                }
            } else if (d11 <= 32767.0d) {
                int i15 = (int) ((d11 + 0.005d) * 100.0d);
                int i16 = f29437c;
                if (i15 < i16 && (bArr = f29438d[i15]) != null) {
                    if (eVar != null) {
                        if (z10) {
                            eVar.b((byte) 45);
                        }
                        eVar.r(f29438d[i15]);
                        return null;
                    }
                    String d13 = h1.d(bArr, null);
                    if (z10) {
                        return CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + d13;
                    }
                    return d13;
                } else if (eVar != null) {
                    if (i15 < i16) {
                        int i17 = i15 >= 1000000 ? 5 : i15 >= 100000 ? 4 : i15 >= 10000 ? 3 : i15 >= 1000 ? 2 : i15 >= 100 ? 1 : 0;
                        int i18 = i15 % 100;
                        if (i18 != 0) {
                            i17 += 2;
                        }
                        int i19 = i15 % 10;
                        if (i19 != 0) {
                            i17++;
                        }
                        byte[] bArr2 = new byte[i17];
                        if (i15 >= 1000000) {
                            bArr2[0] = f29440f[i15 / 1000000];
                            i10 = 1;
                        }
                        if (i15 >= 100000) {
                            bArr2[i10] = f29440f[(i15 / 100000) % 10];
                            i10++;
                        }
                        if (i15 >= 10000) {
                            bArr2[i10] = f29440f[(i15 / 10000) % 10];
                            i10++;
                        }
                        if (i15 >= 1000) {
                            bArr2[i10] = f29440f[(i15 / 1000) % 10];
                            i10++;
                        }
                        if (i15 >= 100) {
                            bArr2[i10] = f29440f[(i15 / 100) % 10];
                            i10++;
                        }
                        if (i18 != 0) {
                            int i20 = i10 + 1;
                            bArr2[i10] = 46;
                            int i21 = i20 + 1;
                            byte[] bArr3 = f29440f;
                            bArr2[i20] = bArr3[(i15 / 10) % 10];
                            if (i19 != 0) {
                                bArr2[i21] = bArr3[i19];
                            }
                        }
                        f29438d[i15] = bArr2;
                    }
                    if (z10) {
                        eVar.b((byte) 45);
                    }
                    if (i15 >= 1000000) {
                        eVar.b(f29440f[i15 / 1000000]);
                    }
                    if (i15 >= 100000) {
                        eVar.b(f29440f[(i15 / 100000) % 10]);
                    }
                    if (i15 >= 10000) {
                        eVar.b(f29440f[(i15 / 10000) % 10]);
                    }
                    if (i15 >= 1000) {
                        eVar.b(f29440f[(i15 / 1000) % 10]);
                    }
                    if (i15 >= 100) {
                        eVar.b(f29440f[(i15 / 100) % 10]);
                    }
                    if (i15 % 100 != 0) {
                        eVar.b((byte) 46);
                        byte[] bArr4 = f29440f;
                        eVar.b(bArr4[(i15 / 10) % 10]);
                        int i22 = i15 % 10;
                        if (i22 != 0) {
                            eVar.b(bArr4[i22]);
                            return null;
                        }
                        return null;
                    }
                    return null;
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    if (z10) {
                        sb3.append('-');
                    }
                    if (i15 >= 1000000) {
                        sb3.append(f29439e[i15 / 1000000]);
                    }
                    if (i15 >= 100000) {
                        sb3.append(f29439e[(i15 / 100000) % 10]);
                    }
                    if (i15 >= 10000) {
                        sb3.append(f29439e[(i15 / 10000) % 10]);
                    }
                    if (i15 >= 1000) {
                        sb3.append(f29439e[(i15 / 1000) % 10]);
                    }
                    if (i15 >= 100) {
                        sb3.append(f29439e[(i15 / 100) % 10]);
                    }
                    if (i15 % 100 != 0) {
                        sb3.append('.');
                        char[] cArr = f29439e;
                        sb3.append(cArr[(i15 / 10) % 10]);
                        int i23 = i15 % 10;
                        if (i23 != 0) {
                            sb3.append(cArr[i23]);
                        }
                    }
                    return sb3.toString();
                }
            } else {
                StringBuilder sb4 = new StringBuilder();
                if (z10) {
                    sb4.append('-');
                }
                sb4.append((long) (d11 + 0.5d));
                return sb4.toString();
            }
        }
    }

    public int T() {
        return this.f29443a;
    }

    public byte[] V() {
        int i10 = this.f29443a;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f29444b, 0, bArr, 0, i10);
        return bArr;
    }

    public void a0(OutputStream outputStream) {
        outputStream.write(this.f29444b, 0, this.f29443a);
    }

    public e b(byte b10) {
        return u(b10);
    }

    public e c(char c10) {
        return u(c10);
    }

    public e d(double d10) {
        q(w(d10, this));
        return this;
    }

    public e f(float f10) {
        return d(f10);
    }

    public e k(int i10) {
        return q(String.valueOf(i10));
    }

    public e n(e eVar) {
        return s(eVar.f29444b, 0, eVar.f29443a);
    }

    public e q(String str) {
        if (str != null) {
            return r(com.lowagie.text.h.a(str));
        }
        return this;
    }

    public e r(byte[] bArr) {
        return s(bArr, 0, bArr.length);
    }

    public void reset() {
        this.f29443a = 0;
    }

    public e s(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 >= 0 && i10 <= bArr.length && i11 >= 0 && (i12 = i10 + i11) <= bArr.length && i12 >= 0 && i11 != 0) {
            int i13 = this.f29443a + i11;
            byte[] bArr2 = this.f29444b;
            if (i13 > bArr2.length) {
                byte[] bArr3 = new byte[Math.max(bArr2.length << 1, i13)];
                System.arraycopy(this.f29444b, 0, bArr3, 0, this.f29443a);
                this.f29444b = bArr3;
            }
            System.arraycopy(bArr, i10, this.f29444b, this.f29443a, i11);
            this.f29443a = i13;
        }
        return this;
    }

    public e t(byte b10) {
        byte[] bArr = f29440f;
        b(bArr[(b10 >> 4) & 15]);
        return b(bArr[b10 & 15]);
    }

    public String toString() {
        return new String(this.f29444b, 0, this.f29443a);
    }

    public e u(int i10) {
        int i11 = this.f29443a + 1;
        byte[] bArr = this.f29444b;
        if (i11 > bArr.length) {
            byte[] bArr2 = new byte[Math.max(bArr.length << 1, i11)];
            System.arraycopy(this.f29444b, 0, bArr2, 0, this.f29443a);
            this.f29444b = bArr2;
        }
        this.f29444b[this.f29443a] = (byte) i10;
        this.f29443a = i11;
        return this;
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        b((byte) i10);
    }

    public byte[] x() {
        return this.f29444b;
    }

    public void y(int i10) {
        if (i10 <= this.f29443a && i10 >= 0) {
            this.f29443a = i10;
            return;
        }
        throw new IndexOutOfBoundsException(p003if.a.a("the.new.size.must.be.positive.and.lt.eq.of.the.current.size"));
    }

    public e(int i10) {
        this.f29444b = new byte[i10 < 1 ? 128 : i10];
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        s(bArr, i10, i11);
    }
}
