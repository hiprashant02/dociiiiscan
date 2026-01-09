package org.spongycastle.asn1;

import java.io.IOException;
/* loaded from: classes5.dex */
public class ASN1Exception extends IOException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49932a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49932a;
    }
}
