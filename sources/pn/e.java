package pn;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class e extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private int f50519a;

    /* renamed from: b  reason: collision with root package name */
    private int f50520b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50521c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50522d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50523e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50524f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50525g;

    public e(int i10, int i11, no.b bVar, no.i iVar, no.h hVar, no.h hVar2, no.a aVar) {
        this.f50519a = i10;
        this.f50520b = i11;
        this.f50521c = bVar.e();
        this.f50522d = iVar.h();
        this.f50523e = aVar.c();
        this.f50524f = hVar.a();
        this.f50525g = hVar2.a();
    }

    public static e j(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.m(this.f50519a));
        eVar.a(new org.bouncycastle.asn1.m(this.f50520b));
        eVar.a(new k1(this.f50521c));
        eVar.a(new k1(this.f50522d));
        eVar.a(new k1(this.f50524f));
        eVar.a(new k1(this.f50525g));
        eVar.a(new k1(this.f50523e));
        return new o1(eVar);
    }

    public no.b h() {
        return new no.b(this.f50521c);
    }

    public no.i i() {
        return new no.i(h(), this.f50522d);
    }

    public int k() {
        return this.f50520b;
    }

    public int l() {
        return this.f50519a;
    }

    public no.h m() {
        return new no.h(this.f50524f);
    }

    public no.h n() {
        return new no.h(this.f50525g);
    }

    public no.a o() {
        return new no.a(this.f50523e);
    }

    private e(w wVar) {
        this.f50519a = ((org.bouncycastle.asn1.m) wVar.v(0)).z();
        this.f50520b = ((org.bouncycastle.asn1.m) wVar.v(1)).z();
        this.f50521c = ((r) wVar.v(2)).u();
        this.f50522d = ((r) wVar.v(3)).u();
        this.f50524f = ((r) wVar.v(4)).u();
        this.f50525g = ((r) wVar.v(5)).u();
        this.f50523e = ((r) wVar.v(6)).u();
    }
}
