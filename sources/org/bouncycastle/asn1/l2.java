package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class l2 extends w {

    /* renamed from: c  reason: collision with root package name */
    private byte[] f49785c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l2(byte[] bArr) {
        if (bArr != null) {
            this.f49785c = bArr;
            return;
        }
        throw new NullPointerException("'encoded' cannot be null");
    }

    private synchronized void C() {
        if (this.f49785c != null) {
            l lVar = new l(this.f49785c, true);
            try {
                e w10 = lVar.w();
                lVar.close();
                this.f49826a = w10.g();
                this.f49785c = null;
            } catch (IOException e10) {
                throw new ASN1ParsingException("malformed ASN.1: " + e10, e10);
            }
        }
    }

    private synchronized byte[] D() {
        return this.f49785c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public x A() {
        return ((w) q()).A();
    }

    @Override // org.bouncycastle.asn1.w, org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        C();
        return super.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        byte[] D = D();
        if (D != null) {
            sVar.o(z10, 48, D);
        } else {
            super.q().i(sVar, z10);
        }
    }

    @Override // org.bouncycastle.asn1.w, java.lang.Iterable
    public Iterator<ol.c> iterator() {
        C();
        return super.iterator();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        byte[] D = D();
        if (D != null) {
            return s.g(z10, D.length);
        }
        return super.q().m(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w, org.bouncycastle.asn1.t
    public t p() {
        C();
        return super.p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w, org.bouncycastle.asn1.t
    public t q() {
        C();
        return super.q();
    }

    @Override // org.bouncycastle.asn1.w
    public int size() {
        C();
        return super.size();
    }

    @Override // org.bouncycastle.asn1.w
    public ol.c v(int i10) {
        C();
        return super.v(i10);
    }

    @Override // org.bouncycastle.asn1.w
    public Enumeration w() {
        byte[] D = D();
        if (D != null) {
            return new k2(D);
        }
        return super.w();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public c x() {
        return ((w) q()).x();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public g y() {
        return ((w) q()).y();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public r z() {
        return ((w) q()).z();
    }
}
