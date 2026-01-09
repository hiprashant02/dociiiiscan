package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes5.dex */
public class y {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f49843a;

    /* renamed from: b  reason: collision with root package name */
    private final int f49844b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[][] f49845c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(InputStream inputStream, int i10, byte[][] bArr) {
        this.f49843a = inputStream;
        this.f49844b = i10;
        this.f49845c = bArr;
    }

    private void i(boolean z10) {
        InputStream inputStream = this.f49843a;
        if (inputStream instanceof j2) {
            ((j2) inputStream).f(z10);
        }
    }

    ol.c a(int i10) {
        boolean z10;
        boolean z11 = false;
        i(false);
        int u10 = l.u(this.f49843a, i10);
        InputStream inputStream = this.f49843a;
        int i11 = this.f49844b;
        if (u10 != 3 && u10 != 4 && u10 != 16 && u10 != 17 && u10 != 8) {
            z10 = false;
        } else {
            z10 = true;
        }
        int s10 = l.s(inputStream, i11, z10);
        if (s10 < 0) {
            if ((i10 & 32) != 0) {
                y yVar = new y(new j2(this.f49843a, this.f49844b), this.f49844b, this.f49845c);
                int i12 = i10 & 192;
                if (i12 != 0) {
                    if (64 == i12) {
                        return new l0(u10, yVar);
                    }
                    return new w0(i12, u10, yVar);
                }
                return yVar.e(u10);
            }
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        i2 i2Var = new i2(this.f49843a, s10, this.f49844b);
        if ((i10 & 224) == 0) {
            return f(u10, i2Var);
        }
        y yVar2 = new y(i2Var, i2Var.b(), this.f49845c);
        int i13 = i10 & 192;
        if (i13 != 0) {
            if ((i10 & 32) != 0) {
                z11 = true;
            }
            if (64 == i13) {
                return (w1) yVar2.b(i13, u10, z11);
            }
            return new h2(i13, u10, z11, yVar2);
        }
        return yVar2.d(u10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t b(int i10, int i11, boolean z10) {
        if (!z10) {
            return b0.u(i10, i11, ((i2) this.f49843a).k());
        }
        return b0.s(i10, i11, h());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t c(int i10, int i11) {
        return b0.t(i10, i11, h());
    }

    ol.c d(int i10) {
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 8) {
                    if (i10 != 16) {
                        if (i10 == 17) {
                            return new f2(this);
                        }
                        throw new ASN1Exception("unknown DL object encountered: 0x" + Integer.toHexString(i10));
                    }
                    return new d2(this);
                }
                return new d1(this);
            }
            return new q0(this);
        }
        return new n0(this);
    }

    ol.c e(int i10) {
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 8) {
                    if (i10 != 16) {
                        if (i10 == 17) {
                            return new u0(this);
                        }
                        throw new ASN1Exception("unknown BER object encountered: 0x" + Integer.toHexString(i10));
                    }
                    return new s0(this);
                }
                return new d1(this);
            }
            return new q0(this);
        }
        return new n0(this);
    }

    ol.c f(int i10, i2 i2Var) {
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 8) {
                    if (i10 != 16) {
                        if (i10 != 17) {
                            try {
                                return l.f(i10, i2Var, this.f49845c);
                            } catch (IllegalArgumentException e10) {
                                throw new ASN1Exception("corrupted stream detected", e10);
                            }
                        }
                        throw new ASN1Exception("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
                    }
                    throw new ASN1Exception("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
                }
                throw new ASN1Exception("externals must use constructed encoding (see X.690 8.18)");
            }
            return new l1(i2Var);
        }
        return new y1(i2Var);
    }

    public ol.c g() {
        int read = this.f49843a.read();
        if (read < 0) {
            return null;
        }
        return a(read);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e h() {
        t d10;
        int read = this.f49843a.read();
        if (read < 0) {
            return new e(0);
        }
        e eVar = new e();
        do {
            ol.c a10 = a(read);
            if (a10 instanceof ol.h) {
                d10 = ((ol.h) a10).c();
            } else {
                d10 = a10.d();
            }
            eVar.a(d10);
            read = this.f49843a.read();
        } while (read >= 0);
        return eVar;
    }
}
