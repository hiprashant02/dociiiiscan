package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
class k2 implements Enumeration {

    /* renamed from: a  reason: collision with root package name */
    private l f49779a;

    /* renamed from: b  reason: collision with root package name */
    private Object f49780b = a();

    public k2(byte[] bArr) {
        this.f49779a = new l(bArr, true);
    }

    private Object a() {
        try {
            return this.f49779a.t();
        } catch (IOException e10) {
            throw new ASN1ParsingException("malformed ASN.1: " + e10, e10);
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        if (this.f49780b != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.f49780b;
        if (obj != null) {
            this.f49780b = a();
            return obj;
        }
        throw new NoSuchElementException();
    }
}
