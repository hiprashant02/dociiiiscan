package rl;

import java.math.BigInteger;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class e extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private im.c f51985a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.asn1.m f51986b;

    public e(im.c cVar, BigInteger bigInteger) {
        this.f51985a = cVar;
        this.f51986b = new org.bouncycastle.asn1.m(bigInteger);
    }

    public static e h(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f51985a);
        eVar.a(this.f51986b);
        return new o1(eVar);
    }

    public im.c i() {
        return this.f51985a;
    }

    public org.bouncycastle.asn1.m j() {
        return this.f51986b;
    }

    public e(km.g gVar) {
        this.f51985a = gVar.i();
        this.f51986b = gVar.j();
    }

    public e(w wVar) {
        this.f51985a = im.c.h(wVar.v(0));
        this.f51986b = (org.bouncycastle.asn1.m) wVar.v(1);
    }
}
