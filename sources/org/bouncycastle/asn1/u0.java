package org.bouncycastle.asn1;

import java.io.IOException;
/* loaded from: classes5.dex */
public class u0 implements ol.c, ol.h {

    /* renamed from: a  reason: collision with root package name */
    private y f49821a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u0(y yVar) {
        this.f49821a = yVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t0 e(y yVar) {
        return new t0(yVar.h());
    }

    @Override // ol.h
    public t c() {
        return e(this.f49821a);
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
