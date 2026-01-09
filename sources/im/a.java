package im;

import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class a extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private q f45186a;

    /* renamed from: b  reason: collision with root package name */
    private ol.c f45187b;

    private a(w wVar) {
        this.f45186a = (q) wVar.v(0);
        this.f45187b = wVar.v(1);
    }

    public static a h(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(w.t(obj));
        }
        throw new IllegalArgumentException("null value in getInstance()");
    }

    @Override // ol.d, ol.c
    public t d() {
        e eVar = new e(2);
        eVar.a(this.f45186a);
        eVar.a(this.f45187b);
        return new o1(eVar);
    }

    public q i() {
        return this.f45186a;
    }

    public ol.c j() {
        return this.f45187b;
    }
}
