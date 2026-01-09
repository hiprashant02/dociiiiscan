package com.lowagie.text;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
/* compiled from: Jpeg2000.java */
/* loaded from: classes4.dex */
public class u extends o {

    /* renamed from: j0  reason: collision with root package name */
    InputStream f30188j0;

    /* renamed from: k0  reason: collision with root package name */
    int f30189k0;

    /* renamed from: l0  reason: collision with root package name */
    int f30190l0;

    public u(byte[] bArr) {
        super((URL) null);
        this.f28976v = bArr;
        this.U = bArr;
        f1();
    }

    private int d1(int i10) {
        int i11 = 0;
        for (int i12 = i10 - 1; i12 >= 0; i12--) {
            i11 += this.f30188j0.read() << (i12 << 3);
        }
        return i11;
    }

    private void f1() {
        this.f28974t = 33;
        this.T = 8;
        this.f30188j0 = null;
        try {
            if (this.f28976v == null) {
                this.f30188j0 = this.f28975u.openStream();
                this.f28975u.toString();
            } else {
                this.f30188j0 = new ByteArrayInputStream(this.f28976v);
            }
            int d12 = d1(4);
            this.f30189k0 = d12;
            if (d12 == 12) {
                int d13 = d1(4);
                this.f30190l0 = d13;
                if (1783636000 == d13) {
                    if (218793738 == d1(4)) {
                        e1();
                        if (1718909296 == this.f30190l0) {
                            n0.i(this.f30188j0, this.f30189k0 - 8);
                            e1();
                            do {
                                int i10 = this.f30190l0;
                                if (1785737832 != i10) {
                                    if (i10 != 1785737827) {
                                        n0.i(this.f30188j0, this.f30189k0 - 8);
                                        e1();
                                    } else {
                                        throw new IOException(p003if.a.a("expected.jp2h.marker"));
                                    }
                                }
                            } while (1785737832 != this.f30190l0);
                            e1();
                            if (1768449138 == this.f30190l0) {
                                float d14 = d1(4);
                                this.F = d14;
                                W(d14);
                                float d15 = d1(4);
                                this.E = d15;
                                V(d15);
                                this.f28977w = -1;
                            } else {
                                throw new IOException(p003if.a.a("expected.ihdr.marker"));
                            }
                        } else {
                            throw new IOException(p003if.a.a("expected.ftyp.marker"));
                        }
                    } else {
                        throw new IOException(p003if.a.a("error.with.jp.marker"));
                    }
                } else {
                    throw new IOException(p003if.a.a("expected.jp.marker"));
                }
            } else if (d12 == -11534511) {
                n0.i(this.f30188j0, 4);
                int d16 = d1(4);
                int d17 = d1(4);
                int d18 = d1(4);
                int d19 = d1(4);
                n0.i(this.f30188j0, 16);
                this.Z = d1(2);
                this.f28977w = 8;
                float f10 = d17 - d19;
                this.F = f10;
                W(f10);
                float f11 = d16 - d18;
                this.E = f11;
                V(f11);
            } else {
                throw new IOException(p003if.a.a("not.a.valid.jpeg2000.file"));
            }
            this.C = H();
            this.D = y();
        } finally {
            InputStream inputStream = this.f30188j0;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception unused) {
                }
                this.f30188j0 = null;
            }
        }
    }

    public void e1() {
        this.f30189k0 = d1(4);
        this.f30190l0 = d1(4);
        int i10 = this.f30189k0;
        if (i10 == 1) {
            if (d1(4) == 0) {
                int d12 = d1(4);
                this.f30189k0 = d12;
                if (d12 == 0) {
                    throw new IOException(p003if.a.a("unsupported.box.size.eq.eq.0"));
                }
                return;
            }
            throw new IOException(p003if.a.a("cannot.handle.box.sizes.higher.than.2.32"));
        } else if (i10 != 0) {
        } else {
            throw new IOException(p003if.a.a("unsupported.box.size.eq.eq.0"));
        }
    }
}
