package org.bouncycastle.asn1;

import java.io.IOException;
/* loaded from: classes5.dex */
public class f2 implements ol.c, ol.h {

    /* renamed from: a  reason: collision with root package name */
    private y f49749a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f2(y yVar) {
        this.f49749a = yVar;
    }

    @Override // ol.h
    public t c() {
        return a2.b(this.f49749a.h());
    }

    @Override // ol.c
    public t d() {
        try {
            return c();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage(), e10);
        }
    }
}
