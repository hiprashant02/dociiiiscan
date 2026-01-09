package org.bouncycastle.asn1;

import java.io.IOException;
/* loaded from: classes5.dex */
public class w0 implements ol.c, ol.h {

    /* renamed from: a  reason: collision with root package name */
    final int f49829a;

    /* renamed from: b  reason: collision with root package name */
    final int f49830b;

    /* renamed from: c  reason: collision with root package name */
    final y f49831c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w0(int i10, int i11, y yVar) {
        this.f49829a = i10;
        this.f49830b = i11;
        this.f49831c = yVar;
    }

    public t c() {
        return this.f49831c.c(this.f49829a, this.f49830b);
    }

    @Override // ol.c
    public t d() {
        try {
            return c();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage());
        }
    }
}
