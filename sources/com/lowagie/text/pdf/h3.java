package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
/* compiled from: PdfStream.java */
/* loaded from: classes4.dex */
public class h3 extends d1 {

    /* renamed from: s  reason: collision with root package name */
    static final byte[] f29627s;

    /* renamed from: t  reason: collision with root package name */
    static final byte[] f29628t;

    /* renamed from: u  reason: collision with root package name */
    static final int f29629u;

    /* renamed from: n  reason: collision with root package name */
    protected InputStream f29633n;

    /* renamed from: o  reason: collision with root package name */
    protected u1 f29634o;

    /* renamed from: q  reason: collision with root package name */
    protected q3 f29636q;

    /* renamed from: r  reason: collision with root package name */
    protected long f29637r;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f29630k = false;

    /* renamed from: l  reason: collision with root package name */
    protected int f29631l = 0;

    /* renamed from: m  reason: collision with root package name */
    protected ByteArrayOutputStream f29632m = null;

    /* renamed from: p  reason: collision with root package name */
    protected long f29635p = -1;

    static {
        byte[] a10 = com.lowagie.text.h.a("stream\n");
        f29627s = a10;
        byte[] a11 = com.lowagie.text.h.a("\nendstream");
        f29628t = a11;
        f29629u = a10.length + a11.length;
    }

    public h3(byte[] bArr) {
        this.f29625b = 7;
        this.f29624a = bArr;
        this.f29637r = bArr.length;
        D(a2.T6, new d2(bArr.length));
    }

    public void I(int i10) {
        if (!com.lowagie.text.i.f28912s || this.f29630k) {
            return;
        }
        this.f29631l = i10;
        if (this.f29633n != null) {
            this.f29630k = true;
            return;
        }
        a2 a2Var = a2.N4;
        h2 m12 = w2.m1(s(a2Var));
        if (m12 != null) {
            if (m12.i()) {
                if (a2.f29025c5.equals(m12)) {
                    return;
                }
            } else if (m12.f()) {
                if (((p0) m12).w(a2.f29025c5)) {
                    return;
                }
            } else {
                throw new RuntimeException(p003if.a.a("stream.could.not.be.compressed.filter.is.not.a.name.or.array"));
            }
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Deflater deflater = new Deflater(i10);
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            ByteArrayOutputStream byteArrayOutputStream2 = this.f29632m;
            if (byteArrayOutputStream2 != null) {
                byteArrayOutputStream2.writeTo(deflaterOutputStream);
            } else {
                deflaterOutputStream.write(this.f29624a);
            }
            deflaterOutputStream.close();
            deflater.end();
            this.f29632m = byteArrayOutputStream;
            this.f29624a = null;
            D(a2.T6, new d2(byteArrayOutputStream.size()));
            if (m12 == null) {
                D(a2Var, a2.f29025c5);
            } else {
                p0 p0Var = new p0(m12);
                p0Var.s(a2.f29025c5);
                D(a2Var, p0Var);
            }
            this.f29630k = true;
        } catch (IOException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public long J() {
        return this.f29637r;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void K(q3 q3Var, OutputStream outputStream) {
        super.p(q3Var, outputStream);
    }

    public void L(OutputStream outputStream) {
        ByteArrayOutputStream byteArrayOutputStream = this.f29632m;
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.writeTo(outputStream);
            return;
        }
        byte[] bArr = this.f29624a;
        if (bArr != null) {
            outputStream.write(bArr);
        }
    }

    public void M() {
        if (this.f29633n != null) {
            long j10 = this.f29635p;
            if (j10 != -1) {
                this.f29636q.F(new d2(j10), this.f29634o, false);
                return;
            }
            throw new IOException(p003if.a.a("writelength.can.only.be.called.after.output.of.the.stream.body"));
        }
        throw new UnsupportedOperationException(p003if.a.a("writelength.can.only.be.called.in.a.contructed.pdfstream.inputstream.pdfwriter"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
        if (r4.equals(r3.E(0)) != false) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.zip.DeflaterOutputStream] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.io.OutputStream, com.lowagie.text.pdf.e0] */
    @Override // com.lowagie.text.pdf.d1, com.lowagie.text.pdf.h2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void p(com.lowagie.text.pdf.q3 r12, java.io.OutputStream r13) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.h3.p(com.lowagie.text.pdf.q3, java.io.OutputStream):void");
    }

    @Override // com.lowagie.text.pdf.d1, com.lowagie.text.pdf.h2
    public String toString() {
        a2 a2Var = a2.Tb;
        if (s(a2Var) == null) {
            return "Stream";
        }
        return "Stream of type: " + s(a2Var);
    }

    public h3(InputStream inputStream, q3 q3Var) {
        this.f29625b = 7;
        this.f29633n = inputStream;
        this.f29636q = q3Var;
        u1 f02 = q3Var.f0();
        this.f29634o = f02;
        D(a2.T6, f02);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public h3() {
        this.f29625b = 7;
    }
}
