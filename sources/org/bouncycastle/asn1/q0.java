package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes5.dex */
public class q0 implements ol.e {

    /* renamed from: a  reason: collision with root package name */
    private y f49813a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q0(y yVar) {
        this.f49813a = yVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static p0 e(y yVar) {
        return new p0(qo.a.c(new y0(yVar)));
    }

    @Override // ol.e
    public InputStream a() {
        return new y0(this.f49813a);
    }

    @Override // ol.h
    public t c() {
        return e(this.f49813a);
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
