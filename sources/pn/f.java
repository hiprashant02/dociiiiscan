package pn;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class f extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final int f50526a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50527b;

    /* renamed from: c  reason: collision with root package name */
    private final no.a f50528c;

    public f(int i10, int i11, no.a aVar) {
        this.f50526a = i10;
        this.f50527b = i11;
        this.f50528c = new no.a(aVar);
    }

    public static f i(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.m(this.f50526a));
        eVar.a(new org.bouncycastle.asn1.m(this.f50527b));
        eVar.a(new k1(this.f50528c.c()));
        return new o1(eVar);
    }

    public no.a h() {
        return new no.a(this.f50528c);
    }

    public int j() {
        return this.f50526a;
    }

    public int k() {
        return this.f50527b;
    }

    private f(w wVar) {
        this.f50526a = ((org.bouncycastle.asn1.m) wVar.v(0)).z();
        this.f50527b = ((org.bouncycastle.asn1.m) wVar.v(1)).z();
        this.f50528c = new no.a(((r) wVar.v(2)).u());
    }
}
