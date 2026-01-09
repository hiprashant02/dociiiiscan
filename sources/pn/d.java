package pn;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class d extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final int f50515a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50516b;

    /* renamed from: c  reason: collision with root package name */
    private final no.a f50517c;

    /* renamed from: d  reason: collision with root package name */
    private final km.a f50518d;

    public d(int i10, int i11, no.a aVar, km.a aVar2) {
        this.f50515a = i10;
        this.f50516b = i11;
        this.f50517c = new no.a(aVar.c());
        this.f50518d = aVar2;
    }

    public static d j(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.m(this.f50515a));
        eVar.a(new org.bouncycastle.asn1.m(this.f50516b));
        eVar.a(new k1(this.f50517c.c()));
        eVar.a(this.f50518d);
        return new o1(eVar);
    }

    public km.a h() {
        return this.f50518d;
    }

    public no.a i() {
        return this.f50517c;
    }

    public int k() {
        return this.f50515a;
    }

    public int l() {
        return this.f50516b;
    }

    private d(w wVar) {
        this.f50515a = ((org.bouncycastle.asn1.m) wVar.v(0)).z();
        this.f50516b = ((org.bouncycastle.asn1.m) wVar.v(1)).z();
        this.f50517c = new no.a(((r) wVar.v(2)).u());
        this.f50518d = km.a.i(wVar.v(3));
    }
}
