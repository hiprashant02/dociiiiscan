package org.bouncycastle.asn1;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes5.dex */
public class l extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    private final int f49781a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f49782b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[][] f49783c;

    public l(InputStream inputStream) {
        this(inputStream, n2.a(inputStream));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t f(int i10, i2 i2Var, byte[][] bArr) {
        switch (i10) {
            case 1:
                return d.r(n(i2Var, bArr));
            case 2:
                return m.r(i2Var.k());
            case 3:
                return c.r(i2Var.k());
            case 4:
                return r.r(i2Var.k());
            case 5:
                return n.r(i2Var.k());
            case 6:
                return q.s(n(i2Var, bArr), true);
            case 7:
                return p.r(i2Var.k());
            case 8:
            case 9:
            case 11:
            case 14:
            case 15:
            case 16:
            case 17:
            case 29:
            default:
                throw new IOException("unknown tag " + i10 + " encountered");
            case 10:
                return f.r(n(i2Var, bArr), true);
            case 12:
                return e0.r(i2Var.k());
            case 13:
                return v.r(i2Var.k(), false);
            case 18:
                return o.r(i2Var.k());
            case 19:
                return u.r(i2Var.k());
            case 20:
                return z.r(i2Var.k());
            case 21:
                return i0.r(i2Var.k());
            case 22:
                return k.r(i2Var.k());
            case 23:
                return d0.r(i2Var.k());
            case 24:
                return i.u(i2Var.k());
            case 25:
                return j.r(i2Var.k());
            case 26:
                return j0.r(i2Var.k());
            case 27:
                return h.r(i2Var.k());
            case 28:
                return f0.r(i2Var.k());
            case 30:
                return b.s(k(i2Var));
        }
    }

    private static char[] k(i2 i2Var) {
        int i10;
        int d10 = i2Var.d();
        if ((d10 & 1) == 0) {
            int i11 = d10 / 2;
            char[] cArr = new char[i11];
            byte[] bArr = new byte[8];
            int i12 = 0;
            int i13 = 0;
            while (d10 >= 8) {
                if (qo.a.d(i2Var, bArr, 0, 8) == 8) {
                    cArr[i13] = (char) ((bArr[0] << 8) | (bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                    cArr[i13 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                    cArr[i13 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                    cArr[i13 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                    i13 += 4;
                    d10 -= 8;
                } else {
                    throw new EOFException("EOF encountered in middle of BMPString");
                }
            }
            if (d10 > 0) {
                if (qo.a.d(i2Var, bArr, 0, d10) == d10) {
                    while (true) {
                        int i14 = i12 + 1;
                        int i15 = i14 + 1;
                        i10 = i13 + 1;
                        cArr[i13] = (char) ((bArr[i12] << 8) | (bArr[i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                        if (i15 >= d10) {
                            break;
                        }
                        i12 = i15;
                        i13 = i10;
                    }
                    i13 = i10;
                } else {
                    throw new EOFException("EOF encountered in middle of BMPString");
                }
            }
            if (i2Var.d() == 0 && i11 == i13) {
                return cArr;
            }
            throw new IllegalStateException();
        }
        throw new IOException("malformed BMPString encoding encountered");
    }

    private static byte[] n(i2 i2Var, byte[][] bArr) {
        int d10 = i2Var.d();
        if (d10 >= bArr.length) {
            return i2Var.k();
        }
        byte[] bArr2 = bArr[d10];
        if (bArr2 == null) {
            bArr2 = new byte[d10];
            bArr[d10] = bArr2;
        }
        i2Var.f(bArr2);
        return bArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int s(InputStream inputStream, int i10, boolean z10) {
        int read = inputStream.read();
        if ((read >>> 7) == 0) {
            return read;
        }
        if (128 == read) {
            return -1;
        }
        if (read >= 0) {
            if (255 != read) {
                int i11 = read & 127;
                int i12 = 0;
                int i13 = 0;
                do {
                    int read2 = inputStream.read();
                    if (read2 >= 0) {
                        if ((i12 >>> 23) == 0) {
                            i12 = (i12 << 8) + read2;
                            i13++;
                        } else {
                            throw new IOException("long form definite-length more than 31 bits");
                        }
                    } else {
                        throw new EOFException("EOF found reading length");
                    }
                } while (i13 < i11);
                if (i12 >= i10 && !z10) {
                    throw new IOException("corrupted stream - out of bounds length found: " + i12 + " >= " + i10);
                }
                return i12;
            }
            throw new IOException("invalid long form definite-length 0xFF");
        }
        throw new EOFException("EOF found when length expected");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int u(InputStream inputStream, int i10) {
        int i11 = i10 & 31;
        if (i11 == 31) {
            int read = inputStream.read();
            if (read < 31) {
                if (read < 0) {
                    throw new EOFException("EOF found inside tag value.");
                }
                throw new IOException("corrupted stream - high tag number < 31 found");
            }
            int i12 = read & 127;
            if (i12 != 0) {
                while ((read & 128) != 0) {
                    if ((i12 >>> 24) == 0) {
                        int i13 = i12 << 7;
                        int read2 = inputStream.read();
                        if (read2 >= 0) {
                            i12 = i13 | (read2 & 127);
                            read = read2;
                        } else {
                            throw new EOFException("EOF found inside tag value.");
                        }
                    } else {
                        throw new IOException("Tag number more than 31 bits");
                    }
                }
                return i12;
            }
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        return i11;
    }

    c b(e eVar) {
        int f10 = eVar.f();
        c[] cVarArr = new c[f10];
        for (int i10 = 0; i10 != f10; i10++) {
            ol.c d10 = eVar.d(i10);
            if (d10 instanceof c) {
                cVarArr[i10] = (c) d10;
            } else {
                throw new ASN1Exception("unknown object encountered in constructed BIT STRING: " + d10.getClass());
            }
        }
        return new m0(cVarArr);
    }

    r c(e eVar) {
        int f10 = eVar.f();
        r[] rVarArr = new r[f10];
        for (int i10 = 0; i10 != f10; i10++) {
            ol.c d10 = eVar.d(i10);
            if (d10 instanceof r) {
                rVarArr[i10] = (r) d10;
            } else {
                throw new ASN1Exception("unknown object encountered in constructed OCTET STRING: " + d10.getClass());
            }
        }
        return new p0(rVarArr);
    }

    protected t d(int i10, int i11, int i12) {
        i2 i2Var = new i2(this, i12, this.f49781a);
        if ((i10 & 224) == 0) {
            return f(i11, i2Var, this.f49783c);
        }
        int i13 = i10 & 192;
        boolean z10 = true;
        if (i13 != 0) {
            if ((i10 & 32) == 0) {
                z10 = false;
            }
            return v(i13, i11, z10, i2Var);
        } else if (i11 != 3) {
            if (i11 != 4) {
                if (i11 != 8) {
                    if (i11 != 16) {
                        if (i11 == 17) {
                            return a2.b(x(i2Var));
                        }
                        throw new IOException("unknown tag " + i11 + " encountered");
                    } else if (i2Var.d() < 1) {
                        return a2.f49714a;
                    } else {
                        if (this.f49782b) {
                            return new l2(i2Var.k());
                        }
                        return a2.a(x(i2Var));
                    }
                }
                return a2.a(x(i2Var)).y();
            }
            return c(x(i2Var));
        } else {
            return b(x(i2Var));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int q() {
        return this.f49781a;
    }

    protected int r() {
        return s(this, this.f49781a, false);
    }

    public t t() {
        int read = read();
        if (read <= 0) {
            if (read != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int u10 = u(this, read);
        int r10 = r();
        if (r10 >= 0) {
            try {
                return d(read, u10, r10);
            } catch (IllegalArgumentException e10) {
                throw new ASN1Exception("corrupted stream detected", e10);
            }
        } else if ((read & 32) != 0) {
            y yVar = new y(new j2(this, this.f49781a), this.f49781a, this.f49783c);
            int i10 = read & 192;
            if (i10 != 0) {
                return yVar.c(i10, u10);
            }
            if (u10 != 3) {
                if (u10 != 4) {
                    if (u10 != 8) {
                        if (u10 != 16) {
                            if (u10 == 17) {
                                return u0.e(yVar);
                            }
                            throw new IOException("unknown BER object encountered");
                        }
                        return s0.e(yVar);
                    }
                    return d1.e(yVar);
                }
                return q0.e(yVar);
            }
            return n0.e(yVar);
        } else {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
    }

    t v(int i10, int i11, boolean z10, i2 i2Var) {
        if (!z10) {
            return b0.u(i10, i11, i2Var.k());
        }
        return b0.s(i10, i11, x(i2Var));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e w() {
        t t10 = t();
        if (t10 == null) {
            return new e(0);
        }
        e eVar = new e();
        do {
            eVar.a(t10);
            t10 = t();
        } while (t10 != null);
        return eVar;
    }

    e x(i2 i2Var) {
        int d10 = i2Var.d();
        if (d10 < 1) {
            return new e(0);
        }
        return new l(i2Var, d10, this.f49782b, this.f49783c).w();
    }

    public l(InputStream inputStream, int i10) {
        this(inputStream, i10, false);
    }

    public l(InputStream inputStream, int i10, boolean z10) {
        this(inputStream, i10, z10, new byte[11]);
    }

    private l(InputStream inputStream, int i10, boolean z10, byte[][] bArr) {
        super(inputStream);
        this.f49781a = i10;
        this.f49782b = z10;
        this.f49783c = bArr;
    }

    public l(InputStream inputStream, boolean z10) {
        this(inputStream, n2.a(inputStream), z10);
    }

    public l(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public l(byte[] bArr, boolean z10) {
        this(new ByteArrayInputStream(bArr), bArr.length, z10);
    }
}
