package pn;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class c extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private int f50509a;

    /* renamed from: b  reason: collision with root package name */
    private int f50510b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50511c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50512d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50513e;

    /* renamed from: f  reason: collision with root package name */
    private km.a f50514f;

    public c(int i10, int i11, no.b bVar, no.i iVar, no.h hVar, km.a aVar) {
        this.f50509a = i10;
        this.f50510b = i11;
        this.f50511c = bVar.e();
        this.f50512d = iVar.h();
        this.f50513e = hVar.a();
        this.f50514f = aVar;
    }

    public static c k(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.m(this.f50509a));
        eVar.a(new org.bouncycastle.asn1.m(this.f50510b));
        eVar.a(new k1(this.f50511c));
        eVar.a(new k1(this.f50512d));
        eVar.a(new k1(this.f50513e));
        eVar.a(this.f50514f);
        return new o1(eVar);
    }

    public km.a h() {
        return this.f50514f;
    }

    public no.b i() {
        return new no.b(this.f50511c);
    }

    public no.i j() {
        return new no.i(i(), this.f50512d);
    }

    public int l() {
        return this.f50510b;
    }

    public int m() {
        return this.f50509a;
    }

    public no.h n() {
        return new no.h(this.f50513e);
    }

    private c(w wVar) {
        this.f50509a = ((org.bouncycastle.asn1.m) wVar.v(0)).z();
        this.f50510b = ((org.bouncycastle.asn1.m) wVar.v(1)).z();
        this.f50511c = ((r) wVar.v(2)).u();
        this.f50512d = ((r) wVar.v(3)).u();
        this.f50513e = ((r) wVar.v(4)).u();
        this.f50514f = km.a.i(wVar.v(5));
    }
}
