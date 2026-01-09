package com.lowagie.text.pdf;

import java.io.OutputStream;
/* compiled from: PdfLiteral.java */
/* loaded from: classes4.dex */
public class y1 extends h2 {

    /* renamed from: d  reason: collision with root package name */
    private long f30115d;

    public y1(String str) {
        super(0, str);
    }

    @Override // com.lowagie.text.pdf.h2
    public void p(q3 q3Var, OutputStream outputStream) {
        if (outputStream instanceof e0) {
            this.f30115d = ((e0) outputStream).b();
        }
        super.p(q3Var, outputStream);
    }

    public y1(byte[] bArr) {
        super(0, bArr);
    }

    public y1(int i10, String str) {
        super(i10, str);
    }
}
