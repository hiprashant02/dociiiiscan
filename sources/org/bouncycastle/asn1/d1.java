package org.bouncycastle.asn1;

import java.io.IOException;
/* loaded from: classes5.dex */
public class d1 implements ol.c, ol.h {

    /* renamed from: a  reason: collision with root package name */
    private y f49733a;

    public d1(y yVar) {
        this.f49733a = yVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static z1 e(y yVar) {
        try {
            return new z1(yVar.h());
        } catch (IllegalArgumentException e10) {
            throw new ASN1Exception(e10.getMessage(), e10);
        }
    }

    @Override // ol.h
    public t c() {
        return e(this.f49733a);
    }

    @Override // ol.c
    public t d() {
        try {
            return c();
        } catch (IOException e10) {
            throw new ASN1ParsingException("unable to get DER object", e10);
        } catch (IllegalArgumentException e11) {
            throw new ASN1ParsingException("unable to get DER object", e11);
        }
    }
}
