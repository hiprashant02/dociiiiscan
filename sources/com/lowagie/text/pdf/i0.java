package com.lowagie.text.pdf;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.lowagie.text.exceptions.InvalidPdfException;
/* compiled from: PRTokeniser.java */
/* loaded from: classes4.dex */
public class i0 {

    /* renamed from: g  reason: collision with root package name */
    public static final boolean[] f29638g = {true, true, false, false, false, false, false, false, false, false, true, true, false, true, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, true, false, false, true, true, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, true, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};

    /* renamed from: a  reason: collision with root package name */
    protected t3 f29639a;

    /* renamed from: b  reason: collision with root package name */
    protected int f29640b;

    /* renamed from: c  reason: collision with root package name */
    protected String f29641c;

    /* renamed from: d  reason: collision with root package name */
    protected int f29642d;

    /* renamed from: e  reason: collision with root package name */
    protected int f29643e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f29644f;

    public i0(String str) {
        this.f29639a = new t3(str);
    }

    public static int[] b(byte[] bArr) {
        try {
            i0 i0Var = new i0(bArr);
            if (i0Var.r() && i0Var.m() == 1) {
                int n10 = i0Var.n();
                if (i0Var.r() && i0Var.m() == 1) {
                    int n11 = i0Var.n();
                    if (i0Var.r() && i0Var.l().equals("obj")) {
                        return new int[]{n10, n11};
                    }
                    return null;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static int h(int i10) {
        if (i10 >= 48 && i10 <= 57) {
            return i10 - 48;
        }
        int i11 = 65;
        if (i10 < 65 || i10 > 70) {
            i11 = 97;
            if (i10 < 97 || i10 > 102) {
                return -1;
            }
        }
        return (i10 - i11) + 10;
    }

    public static final boolean p(int i10) {
        if (i10 != 0 && i10 != 9 && i10 != 10 && i10 != 12 && i10 != 13 && i10 != 32) {
            return false;
        }
        return true;
    }

    public void a(int i10) {
        if (i10 != -1) {
            this.f29639a.k((byte) i10);
        }
    }

    public char c() {
        this.f29639a.u(0);
        String v10 = v(1024);
        int indexOf = v10.indexOf("%PDF-");
        if (indexOf >= 0) {
            this.f29639a.u(indexOf);
            return v10.charAt(indexOf + 7);
        }
        throw new InvalidPdfException(p003if.a.a("pdf.header.not.found"));
    }

    public void d() {
        this.f29639a.close();
    }

    public t3 e() {
        return this.f29639a;
    }

    public int f() {
        return this.f29639a.c();
    }

    public int g() {
        return this.f29643e;
    }

    public int i() {
        return this.f29642d;
    }

    public t3 j() {
        return new t3(this.f29639a);
    }

    public int k() {
        int lastIndexOf;
        int f10 = this.f29639a.f() - 8;
        do {
            f10 = Math.max(0, f10 - 1024);
            this.f29639a.t(f10);
            lastIndexOf = v(IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT).lastIndexOf("startxref");
            if (f10 <= 0) {
                break;
            }
        } while (lastIndexOf < 0);
        if (lastIndexOf >= 0) {
            return f10 + lastIndexOf;
        }
        throw new InvalidPdfException(p003if.a.a("pdf.startxref.not.found"));
    }

    public String l() {
        return this.f29641c;
    }

    public int m() {
        return this.f29640b;
    }

    public int n() {
        return Integer.parseInt(this.f29641c);
    }

    public boolean o() {
        return this.f29644f;
    }

    public int q() {
        return this.f29639a.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0165 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean r() {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.i0.r():boolean");
    }

    public void s() {
        int i10 = 0;
        String str = null;
        String str2 = null;
        int i11 = 0;
        while (true) {
            if (!r() && i10 != 2) {
                if (i10 > 0) {
                    this.f29640b = 1;
                    this.f29639a.t(i11);
                    this.f29641c = str;
                    return;
                }
                x("Unexpected end of file");
                return;
            }
            int i12 = this.f29640b;
            if (i12 != 4) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i12 == 10 && this.f29641c.equals("R")) {
                            this.f29640b = 9;
                            this.f29642d = Integer.parseInt(str);
                            this.f29643e = Integer.parseInt(str2);
                            return;
                        }
                        this.f29639a.t(i11);
                        this.f29640b = 1;
                        this.f29641c = str;
                        return;
                    } else if (i12 != 1) {
                        this.f29639a.t(i11);
                        this.f29640b = 1;
                        this.f29641c = str;
                        return;
                    } else {
                        str2 = this.f29641c;
                    }
                } else if (i12 != 1) {
                    return;
                } else {
                    i11 = this.f29639a.c();
                    str = this.f29641c;
                }
                i10++;
            }
        }
    }

    public int t() {
        return this.f29639a.read();
    }

    public boolean u(byte[] bArr) {
        int i10;
        int length = bArr.length;
        if (length > 0) {
            do {
                i10 = t();
            } while (p(i10));
        } else {
            i10 = -1;
        }
        boolean z10 = false;
        int i11 = 0;
        while (!z10 && i11 < length) {
            if (i10 != -1 && i10 != 10) {
                if (i10 != 13) {
                    bArr[i11] = (byte) i10;
                    i11++;
                    if (!z10 || length <= i11) {
                        break;
                        break;
                    }
                    i10 = t();
                } else {
                    int f10 = f();
                    if (t() != 10) {
                        w(f10);
                    }
                }
            }
            z10 = true;
            if (!z10) {
                break;
            }
            i10 = t();
        }
        if (i11 >= length) {
            boolean z11 = false;
            while (!z11) {
                i10 = t();
                if (i10 != -1 && i10 != 10) {
                    if (i10 == 13) {
                        int f11 = f();
                        if (t() != 10) {
                            w(f11);
                        }
                    }
                }
                z11 = true;
            }
        }
        if (i10 == -1 && i11 == 0) {
            return false;
        }
        if (i11 + 2 <= length) {
            bArr[i11] = 32;
            bArr[i11 + 1] = 88;
        }
        return true;
    }

    public String v(int i10) {
        int read;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i11 = i10 - 1;
            if (i10 <= 0 || (read = this.f29639a.read()) == -1) {
                break;
            }
            sb2.append((char) read);
            i10 = i11;
        }
        return sb2.toString();
    }

    public void w(int i10) {
        this.f29639a.t(i10);
    }

    public void x(String str) {
        throw new InvalidPdfException(p003if.a.d("1.at.file.pointer.2", str, String.valueOf(this.f29639a.c())));
    }

    public i0(byte[] bArr) {
        this.f29639a = new t3(bArr);
    }

    public i0(t3 t3Var) {
        this.f29639a = t3Var;
    }
}
