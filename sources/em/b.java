package em;

import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class b extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    protected c f42184a;

    /* renamed from: b  reason: collision with root package name */
    protected km.a f42185b;

    /* renamed from: c  reason: collision with root package name */
    protected b1 f42186c;

    protected b() {
        this.f42184a = null;
        this.f42185b = null;
        this.f42186c = null;
    }

    public static b h(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(3);
        eVar.a(this.f42184a);
        eVar.a(this.f42185b);
        eVar.a(this.f42186c);
        return new o1(eVar);
    }

    public b(w wVar) {
        this.f42184a = null;
        this.f42185b = null;
        this.f42186c = null;
        this.f42184a = c.h(wVar.v(0));
        this.f42185b = km.a.i(wVar.v(1));
        this.f42186c = (b1) wVar.v(2);
    }
}
