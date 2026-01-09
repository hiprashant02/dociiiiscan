package km;

import java.math.BigInteger;
import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class i extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.asn1.m f47895a;

    /* renamed from: b  reason: collision with root package name */
    org.bouncycastle.asn1.m f47896b;

    /* renamed from: c  reason: collision with root package name */
    org.bouncycastle.asn1.m f47897c;

    public i(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f47895a = new org.bouncycastle.asn1.m(bigInteger);
        this.f47896b = new org.bouncycastle.asn1.m(bigInteger2);
        this.f47897c = new org.bouncycastle.asn1.m(bigInteger3);
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(3);
        eVar.a(this.f47895a);
        eVar.a(this.f47896b);
        eVar.a(this.f47897c);
        return new o1(eVar);
    }
}
