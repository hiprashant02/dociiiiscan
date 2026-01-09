package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
/* compiled from: PdfStamper.java */
/* loaded from: classes4.dex */
public class f3 {

    /* renamed from: a  reason: collision with root package name */
    protected g3 f29574a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f29575b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f29576c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f29577d = false;

    public f3(w2 w2Var, OutputStream outputStream) {
        this.f29574a = new g3(w2Var, outputStream, (char) 0, false);
    }

    public void a() {
        if (!this.f29576c) {
            if (this.f29577d && this.f29574a.f29879t == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    new uf.h(byteArrayOutputStream, this.f29575b).b();
                    this.f29574a.z0(byteArrayOutputStream.toByteArray());
                } catch (IOException unused) {
                }
            }
            this.f29574a.I0(this.f29575b);
            return;
        }
        throw null;
    }

    public w0 b(int i10) {
        return this.f29574a.Q0(i10);
    }

    public q3 c() {
        return this.f29574a;
    }

    public void d(int i10, com.lowagie.text.e0 e0Var) {
        this.f29574a.S0(i10, e0Var);
    }

    public void e(byte[] bArr, byte[] bArr2, int i10, boolean z10) {
        if (!this.f29574a.T0()) {
            if (!this.f29574a.U0()) {
                this.f29574a.v0(bArr, bArr2, i10, z10 ? 1 : 0);
                return;
            }
            throw new DocumentException(p003if.a.a("content.was.already.written.to.the.output"));
        }
        throw new DocumentException(p003if.a.a("append.mode.does.not.support.changing.the.encryption.status"));
    }

    public void f(boolean z10) {
        this.f29574a.X0(z10);
    }

    public void g() {
        if (this.f29574a.T0()) {
            return;
        }
        this.f29574a.w0();
    }

    public f3(w2 w2Var, OutputStream outputStream, char c10) {
        this.f29574a = new g3(w2Var, outputStream, c10, false);
    }
}
