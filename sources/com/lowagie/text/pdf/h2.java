package com.lowagie.text.pdf;

import java.io.OutputStream;
/* compiled from: PdfObject.java */
/* loaded from: classes4.dex */
public abstract class h2 {

    /* renamed from: a  reason: collision with root package name */
    protected byte[] f29624a;

    /* renamed from: b  reason: collision with root package name */
    protected int f29625b;

    /* renamed from: c  reason: collision with root package name */
    protected g0 f29626c;

    /* JADX INFO: Access modifiers changed from: protected */
    public h2(int i10) {
        this.f29625b = i10;
    }

    public boolean c() {
        switch (this.f29625b) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
                return true;
            case 7:
            default:
                return false;
        }
    }

    public byte[] d() {
        return this.f29624a;
    }

    public g0 e() {
        return this.f29626c;
    }

    public boolean f() {
        if (this.f29625b == 5) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f29625b == 6) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f29625b == 10) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.f29625b == 4) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if (this.f29625b == 8) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (this.f29625b == 2) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if (this.f29625b == 7) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if (this.f29625b == 3) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void n(String str) {
        this.f29624a = h1.c(str, null);
    }

    public void o(g0 g0Var) {
        this.f29626c = g0Var;
    }

    public void p(q3 q3Var, OutputStream outputStream) {
        byte[] bArr = this.f29624a;
        if (bArr != null) {
            outputStream.write(bArr);
        }
    }

    public int q() {
        return this.f29625b;
    }

    public String toString() {
        byte[] bArr = this.f29624a;
        if (bArr == null) {
            return super.toString();
        }
        return h1.d(bArr, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public h2(int i10, String str) {
        this.f29625b = i10;
        this.f29624a = h1.c(str, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public h2(int i10, byte[] bArr) {
        this.f29624a = bArr;
        this.f29625b = i10;
    }
}
