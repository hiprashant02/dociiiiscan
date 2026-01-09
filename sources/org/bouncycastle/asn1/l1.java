package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes5.dex */
public class l1 implements ol.e {

    /* renamed from: a  reason: collision with root package name */
    private i2 f49784a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l1(i2 i2Var) {
        this.f49784a = i2Var;
    }

    @Override // ol.e
    public InputStream a() {
        return this.f49784a;
    }

    @Override // ol.h
    public t c() {
        return new k1(this.f49784a.k());
    }

    @Override // ol.c
    public t d() {
        try {
            return c();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }
}
