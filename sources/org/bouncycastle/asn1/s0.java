package org.bouncycastle.asn1;

import java.io.IOException;
/* loaded from: classes5.dex */
public class s0 implements ol.c, ol.h {

    /* renamed from: a  reason: collision with root package name */
    private y f49818a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s0(y yVar) {
        this.f49818a = yVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static r0 e(y yVar) {
        return new r0(yVar.h());
    }

    @Override // ol.h
    public t c() {
        return e(this.f49818a);
    }

    @Override // ol.c
    public t d() {
        try {
            return c();
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }
}
