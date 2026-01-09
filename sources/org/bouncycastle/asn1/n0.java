package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes5.dex */
public class n0 implements ol.a {

    /* renamed from: a  reason: collision with root package name */
    private y f49794a;

    /* renamed from: b  reason: collision with root package name */
    private x0 f49795b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n0(y yVar) {
        this.f49794a = yVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static m0 e(y yVar) {
        x0 x0Var = new x0(yVar, false);
        return new m0(qo.a.c(x0Var), x0Var.c());
    }

    @Override // ol.a
    public int b() {
        return this.f49795b.c();
    }

    @Override // ol.h
    public t c() {
        return e(this.f49794a);
    }

    @Override // ol.c
    public t d() {
        try {
            return c();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }

    @Override // ol.a
    public InputStream f() {
        x0 x0Var = new x0(this.f49794a, false);
        this.f49795b = x0Var;
        return x0Var;
    }
}
