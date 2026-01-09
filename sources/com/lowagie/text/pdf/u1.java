package com.lowagie.text.pdf;

import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
/* compiled from: PdfIndirectReference.java */
/* loaded from: classes4.dex */
public class u1 extends h2 {

    /* renamed from: d  reason: collision with root package name */
    protected int f29990d;

    /* renamed from: e  reason: collision with root package name */
    protected int f29991e;

    /* JADX INFO: Access modifiers changed from: protected */
    public u1() {
        super(0);
        this.f29991e = 0;
    }

    public int getNumber() {
        return this.f29990d;
    }

    public int r() {
        return this.f29991e;
    }

    @Override // com.lowagie.text.pdf.h2
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f29990d);
        stringBuffer.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        stringBuffer.append(this.f29991e);
        stringBuffer.append(" R");
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u1(int i10, int i11, int i12) {
        super(0, i11 + TokenAuthenticationScheme.SCHEME_DELIMITER + i12 + " R");
        this.f29990d = i11;
        this.f29991e = i12;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u1(int i10, int i11) {
        this(i10, i11, 0);
    }
}
