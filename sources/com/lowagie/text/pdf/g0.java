package com.lowagie.text.pdf;

import java.io.OutputStream;
/* compiled from: PRIndirectReference.java */
/* loaded from: classes4.dex */
public class g0 extends u1 {

    /* renamed from: f  reason: collision with root package name */
    protected w2 f29587f;

    public g0(w2 w2Var, int i10, int i11) {
        this.f29625b = 10;
        this.f29990d = i10;
        this.f29991e = i11;
        this.f29587f = w2Var;
    }

    @Override // com.lowagie.text.pdf.h2
    public void p(q3 q3Var, OutputStream outputStream) {
        int Y = q3Var.Y(this.f29587f, this.f29990d, this.f29991e);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Y);
        stringBuffer.append(" 0 R");
        outputStream.write(h1.c(stringBuffer.toString(), null));
    }

    public w2 s() {
        return this.f29587f;
    }

    public void t(int i10, int i11) {
        this.f29990d = i10;
        this.f29991e = i11;
    }

    public g0(w2 w2Var, int i10) {
        this(w2Var, i10, 0);
    }
}
