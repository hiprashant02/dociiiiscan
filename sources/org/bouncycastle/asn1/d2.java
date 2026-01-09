package org.bouncycastle.asn1;

import java.io.IOException;
/* loaded from: classes5.dex */
public class d2 implements ol.c, ol.h {

    /* renamed from: a  reason: collision with root package name */
    private y f49734a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d2(y yVar) {
        this.f49734a = yVar;
    }

    @Override // ol.h
    public t c() {
        return a2.a(this.f49734a.h());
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
