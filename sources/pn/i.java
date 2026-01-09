package pn;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class i extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.m f50563a;

    /* renamed from: b  reason: collision with root package name */
    private q f50564b;

    /* renamed from: c  reason: collision with root package name */
    private org.bouncycastle.asn1.m f50565c;

    /* renamed from: d  reason: collision with root package name */
    private byte[][] f50566d;

    /* renamed from: e  reason: collision with root package name */
    private byte[][] f50567e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50568f;

    public i(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f50563a = new org.bouncycastle.asn1.m(0L);
        this.f50565c = new org.bouncycastle.asn1.m(i10);
        this.f50566d = xn.a.c(sArr);
        this.f50567e = xn.a.c(sArr2);
        this.f50568f = xn.a.a(sArr3);
    }

    public static i l(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        ol.c cVar = this.f50563a;
        if (cVar == null) {
            cVar = this.f50564b;
        }
        eVar.a(cVar);
        eVar.a(this.f50565c);
        org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
        for (int i10 = 0; i10 < this.f50566d.length; i10++) {
            eVar2.a(new k1(this.f50566d[i10]));
        }
        eVar.a(new o1(eVar2));
        org.bouncycastle.asn1.e eVar3 = new org.bouncycastle.asn1.e();
        for (int i11 = 0; i11 < this.f50567e.length; i11++) {
            eVar3.a(new k1(this.f50567e[i11]));
        }
        eVar.a(new o1(eVar3));
        org.bouncycastle.asn1.e eVar4 = new org.bouncycastle.asn1.e();
        eVar4.a(new k1(this.f50568f));
        eVar.a(new o1(eVar4));
        return new o1(eVar);
    }

    public short[][] h() {
        return xn.a.d(this.f50566d);
    }

    public short[] i() {
        return xn.a.b(this.f50568f);
    }

    public short[][] j() {
        return xn.a.d(this.f50567e);
    }

    public int k() {
        return this.f50565c.z();
    }

    private i(w wVar) {
        if (wVar.v(0) instanceof org.bouncycastle.asn1.m) {
            this.f50563a = org.bouncycastle.asn1.m.s(wVar.v(0));
        } else {
            this.f50564b = q.x(wVar.v(0));
        }
        this.f50565c = org.bouncycastle.asn1.m.s(wVar.v(1));
        w t10 = w.t(wVar.v(2));
        this.f50566d = new byte[t10.size()];
        for (int i10 = 0; i10 < t10.size(); i10++) {
            this.f50566d[i10] = r.s(t10.v(i10)).u();
        }
        w wVar2 = (w) wVar.v(3);
        this.f50567e = new byte[wVar2.size()];
        for (int i11 = 0; i11 < wVar2.size(); i11++) {
            this.f50567e[i11] = r.s(wVar2.v(i11)).u();
        }
        this.f50568f = r.s(((w) wVar.v(4)).v(0)).u();
    }
}
