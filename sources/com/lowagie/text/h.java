package com.lowagie.text;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
/* compiled from: DocWriter.java */
/* loaded from: classes4.dex */
public abstract class h implements g {

    /* renamed from: a  reason: collision with root package name */
    protected e0 f28890a;

    /* renamed from: b  reason: collision with root package name */
    protected i f28891b;

    /* renamed from: c  reason: collision with root package name */
    protected com.lowagie.text.pdf.e0 f28892c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f28893d = false;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f28894e = false;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f28895f = true;

    /* JADX INFO: Access modifiers changed from: protected */
    public h(i iVar, OutputStream outputStream) {
        this.f28891b = iVar;
        this.f28892c = new com.lowagie.text.pdf.e0(new BufferedOutputStream(outputStream));
    }

    public static final byte[] a(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = (byte) str.charAt(i10);
        }
        return bArr;
    }

    @Override // com.lowagie.text.g
    public void b() {
        this.f28893d = true;
    }

    @Override // com.lowagie.text.g
    public boolean c(e0 e0Var) {
        this.f28890a = e0Var;
        return true;
    }

    @Override // com.lowagie.text.g
    public void close() {
        if (!this.f28893d) {
            return;
        }
        this.f28893d = false;
        try {
            this.f28892c.flush();
            if (this.f28895f) {
                this.f28892c.close();
            }
        } catch (IOException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    @Override // com.lowagie.text.g
    public boolean d() {
        return this.f28893d;
    }

    public boolean e() {
        return this.f28895f;
    }

    @Override // com.lowagie.text.k
    public boolean f(j jVar) {
        return false;
    }

    public boolean g() {
        return this.f28894e;
    }

    @Override // com.lowagie.text.g
    public boolean k(float f10, float f11, float f12, float f13) {
        return false;
    }
}
