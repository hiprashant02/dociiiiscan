package com.lowagie.text.pdf;

import java.io.OutputStream;
/* compiled from: PdfIndirectObject.java */
/* loaded from: classes4.dex */
public class t1 {

    /* renamed from: e  reason: collision with root package name */
    static final byte[] f29952e;

    /* renamed from: f  reason: collision with root package name */
    static final byte[] f29953f;

    /* renamed from: g  reason: collision with root package name */
    static final int f29954g;

    /* renamed from: a  reason: collision with root package name */
    protected int f29955a;

    /* renamed from: b  reason: collision with root package name */
    protected int f29956b;

    /* renamed from: c  reason: collision with root package name */
    h2 f29957c;

    /* renamed from: d  reason: collision with root package name */
    q3 f29958d;

    static {
        byte[] a10 = com.lowagie.text.h.a(" obj\n");
        f29952e = a10;
        byte[] a11 = com.lowagie.text.h.a("\nendobj\n");
        f29953f = a11;
        f29954g = a10.length + a11.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t1(int i10, h2 h2Var, q3 q3Var) {
        this(i10, 0, h2Var, q3Var);
    }

    public u1 a() {
        return new u1(this.f29957c.q(), this.f29955a, this.f29956b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(OutputStream outputStream) {
        outputStream.write(com.lowagie.text.h.a(String.valueOf(this.f29955a)));
        outputStream.write(32);
        outputStream.write(com.lowagie.text.h.a(String.valueOf(this.f29956b)));
        outputStream.write(f29952e);
        this.f29957c.p(this.f29958d, outputStream);
        outputStream.write(f29953f);
    }

    t1(int i10, int i11, h2 h2Var, q3 q3Var) {
        this.f29958d = q3Var;
        this.f29955a = i10;
        this.f29956b = i11;
        this.f29957c = h2Var;
        i1 R = q3Var != null ? q3Var.R() : null;
        if (R != null) {
            R.u(i10, i11);
        }
    }
}
