package com.lowagie.text.pdf;

import java.io.ByteArrayOutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PdfContents.java */
/* loaded from: classes4.dex */
public class y0 extends h3 {

    /* renamed from: v  reason: collision with root package name */
    static final byte[] f30110v = com.lowagie.text.h.a("q\n");

    /* renamed from: w  reason: collision with root package name */
    static final byte[] f30111w = com.lowagie.text.h.a("Q\n");

    /* renamed from: x  reason: collision with root package name */
    static final byte[] f30112x = com.lowagie.text.h.a("0 1 -1 0 ");

    /* renamed from: y  reason: collision with root package name */
    static final byte[] f30113y = com.lowagie.text.h.a("-1 0 0 -1 ");

    /* renamed from: z  reason: collision with root package name */
    static final byte[] f30114z = com.lowagie.text.h.a("0 -1 1 0 ");
    static final byte[] A = com.lowagie.text.h.a(" cm\n");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.zip.DeflaterOutputStream] */
    public y0(w0 w0Var, w0 w0Var2, w0 w0Var3, w0 w0Var4, com.lowagie.text.e0 e0Var) {
        Deflater deflater;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.f29632m = byteArrayOutputStream;
            if (com.lowagie.text.i.f28912s) {
                this.f29630k = true;
                this.f29631l = w0Var3.Q().L();
                Deflater deflater2 = new Deflater(this.f29631l);
                deflater = deflater2;
                byteArrayOutputStream = new DeflaterOutputStream(this.f29632m, deflater2);
            } else {
                deflater = null;
            }
            int D = e0Var.D();
            if (D != 90) {
                if (D != 180) {
                    if (D == 270) {
                        byteArrayOutputStream.write(f30114z);
                        byteArrayOutputStream.write(48);
                        byteArrayOutputStream.write(32);
                        byteArrayOutputStream.write(com.lowagie.text.h.a(e.v(e0Var.B())));
                        byteArrayOutputStream.write(A);
                    }
                } else {
                    byteArrayOutputStream.write(f30113y);
                    byteArrayOutputStream.write(com.lowagie.text.h.a(e.v(e0Var.B())));
                    byteArrayOutputStream.write(32);
                    byteArrayOutputStream.write(com.lowagie.text.h.a(e.v(e0Var.E())));
                    byteArrayOutputStream.write(A);
                }
            } else {
                byteArrayOutputStream.write(f30112x);
                byteArrayOutputStream.write(com.lowagie.text.h.a(e.v(e0Var.E())));
                byteArrayOutputStream.write(32);
                byteArrayOutputStream.write(48);
                byteArrayOutputStream.write(A);
            }
            if (w0Var.Z0() > 0) {
                byteArrayOutputStream.write(f30110v);
                w0Var.N().a0(byteArrayOutputStream);
                byteArrayOutputStream.write(f30111w);
            }
            if (w0Var2.Z0() > 0) {
                byteArrayOutputStream.write(f30110v);
                w0Var2.N().a0(byteArrayOutputStream);
                byteArrayOutputStream.write(f30111w);
            }
            if (w0Var3 != null) {
                byteArrayOutputStream.write(f30110v);
                w0Var3.N().a0(byteArrayOutputStream);
                byteArrayOutputStream.write(f30111w);
            }
            if (w0Var4.Z0() > 0) {
                w0Var4.N().a0(byteArrayOutputStream);
            }
            byteArrayOutputStream.close();
            if (deflater != null) {
                deflater.end();
            }
            D(a2.T6, new d2(this.f29632m.size()));
            if (this.f29630k) {
                D(a2.N4, a2.f29025c5);
            }
        } catch (Exception e10) {
            throw new BadPdfFormatException(e10.getMessage());
        }
    }
}
