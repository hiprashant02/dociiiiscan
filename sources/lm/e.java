package lm;

import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class e extends ol.d implements g {

    /* renamed from: a  reason: collision with root package name */
    private q f48586a;

    /* renamed from: b  reason: collision with root package name */
    private t f48587b;

    private e(w wVar) {
        this.f48586a = q.x(wVar.v(0));
        this.f48587b = wVar.v(1).d();
    }

    public static e i(Object obj) {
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
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f48586a);
        eVar.a(this.f48587b);
        return new o1(eVar);
    }

    public q h() {
        return this.f48586a;
    }

    public t j() {
        return this.f48587b;
    }
}
