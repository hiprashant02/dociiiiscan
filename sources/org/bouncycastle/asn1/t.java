package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;
/* loaded from: classes5.dex */
public abstract class t extends ol.d {
    public static t o(byte[] bArr) {
        l lVar = new l(bArr);
        try {
            t t10 = lVar.t();
            if (lVar.available() == 0) {
                return t10;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    @Override // ol.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ol.c) && h(((ol.c) obj).d())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean h(t tVar);

    @Override // ol.d
    public abstract int hashCode();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void i(s sVar, boolean z10);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean j();

    public void k(OutputStream outputStream) {
        s a10 = s.a(outputStream);
        a10.v(this, true);
        a10.c();
    }

    public void l(OutputStream outputStream, String str) {
        s b10 = s.b(outputStream, str);
        b10.v(this, true);
        b10.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int m(boolean z10);

    public final boolean n(t tVar) {
        if (this != tVar && !h(tVar)) {
            return false;
        }
        return true;
    }

    @Override // ol.d, ol.c
    public final t d() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t p() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t q() {
        return this;
    }
}
