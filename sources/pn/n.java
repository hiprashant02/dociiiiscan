package pn;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.t;
/* loaded from: classes5.dex */
public class n extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f50586a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f50587b;

    public n(byte[] bArr, byte[] bArr2) {
        this.f50586a = oo.a.e(bArr);
        this.f50587b = oo.a.e(bArr2);
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.m(0L));
        eVar.a(new k1(this.f50586a));
        eVar.a(new k1(this.f50587b));
        return new o1(eVar);
    }
}
