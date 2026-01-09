package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
/* compiled from: PRStream.java */
/* loaded from: classes4.dex */
public class h0 extends h3 {

    /* renamed from: v  reason: collision with root package name */
    protected w2 f29603v;

    /* renamed from: w  reason: collision with root package name */
    protected int f29604w;

    /* renamed from: x  reason: collision with root package name */
    protected int f29605x;

    /* renamed from: y  reason: collision with root package name */
    protected int f29606y;

    /* renamed from: z  reason: collision with root package name */
    protected int f29607z;

    public h0(h0 h0Var, d1 d1Var) {
        this.f29606y = 0;
        this.f29607z = 0;
        this.f29603v = h0Var.f29603v;
        this.f29604w = h0Var.f29604w;
        this.f29605x = h0Var.f29605x;
        this.f29630k = h0Var.f29630k;
        this.f29631l = h0Var.f29631l;
        this.f29632m = h0Var.f29632m;
        this.f29624a = h0Var.f29624a;
        this.f29606y = h0Var.f29606y;
        this.f29607z = h0Var.f29607z;
        if (d1Var != null) {
            E(d1Var);
        } else {
            this.f29431e.putAll(h0Var.f29431e);
        }
    }

    public int N() {
        return this.f29605x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int O() {
        return this.f29607z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int P() {
        return this.f29606y;
    }

    public int Q() {
        return this.f29604w;
    }

    public w2 R() {
        return this.f29603v;
    }

    public void S(byte[] bArr, boolean z10, int i10) {
        a2 a2Var = a2.N4;
        G(a2Var);
        this.f29604w = -1;
        if (com.lowagie.text.i.f28912s && z10) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Deflater deflater = new Deflater(i10);
                DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                this.f29624a = byteArrayOutputStream.toByteArray();
                this.f29631l = i10;
                D(a2Var, a2.f29025c5);
            } catch (IOException e10) {
                throw new ExceptionConverter(e10);
            }
        } else {
            this.f29624a = bArr;
        }
        T(this.f29624a.length);
    }

    public void T(int i10) {
        this.f29605x = i10;
        D(a2.T6, new d2(i10));
    }

    public void U(int i10, int i11) {
        this.f29606y = i10;
        this.f29607z = i11;
    }

    @Override // com.lowagie.text.pdf.h2
    public byte[] d() {
        return this.f29624a;
    }

    @Override // com.lowagie.text.pdf.h3, com.lowagie.text.pdf.d1, com.lowagie.text.pdf.h2
    public void p(q3 q3Var, OutputStream outputStream) {
        i1 i1Var;
        byte[] D1 = w2.D1(this);
        if (q3Var != null) {
            i1Var = q3Var.R();
        } else {
            i1Var = null;
        }
        a2 a2Var = a2.T6;
        h2 s10 = s(a2Var);
        int length = D1.length;
        if (i1Var != null) {
            length = i1Var.a(length);
        }
        D(a2Var, new d2(length));
        K(q3Var, outputStream);
        D(a2Var, s10);
        outputStream.write(h3.f29627s);
        if (this.f29605x > 0) {
            if (i1Var != null && !i1Var.q()) {
                D1 = i1Var.k(D1);
            }
            outputStream.write(D1);
        }
        outputStream.write(h3.f29628t);
    }

    public h0(w2 w2Var, int i10) {
        this.f29606y = 0;
        this.f29607z = 0;
        this.f29603v = w2Var;
        this.f29604w = i10;
    }

    public h0(w2 w2Var, byte[] bArr, int i10) {
        this.f29606y = 0;
        this.f29607z = 0;
        this.f29603v = w2Var;
        this.f29604w = -1;
        if (com.lowagie.text.i.f28912s) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Deflater deflater = new Deflater(i10);
                DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                this.f29624a = byteArrayOutputStream.toByteArray();
                D(a2.N4, a2.f29025c5);
            } catch (IOException e10) {
                throw new ExceptionConverter(e10);
            }
        } else {
            this.f29624a = bArr;
        }
        T(this.f29624a.length);
    }
}
