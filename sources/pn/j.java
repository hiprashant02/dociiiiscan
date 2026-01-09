package pn;

import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class j extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.asn1.m f50569a;

    /* renamed from: b  reason: collision with root package name */
    private final km.a f50570b;

    public j(km.a aVar) {
        this.f50569a = new org.bouncycastle.asn1.m(0L);
        this.f50570b = aVar;
    }

    public static final j h(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f50569a);
        eVar.a(this.f50570b);
        return new o1(eVar);
    }

    public km.a i() {
        return this.f50570b;
    }

    private j(w wVar) {
        this.f50569a = org.bouncycastle.asn1.m.s(wVar.v(0));
        this.f50570b = km.a.i(wVar.v(1));
    }
}
