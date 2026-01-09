package sl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class c extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final b f52650a;

    /* renamed from: b  reason: collision with root package name */
    private final d f52651b;

    private c(w wVar) {
        this.f52650a = b.i(wVar.v(0));
        this.f52651b = d.j(b0.z(wVar.v(1)), false);
    }

    public static c h(Object obj) {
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
        e eVar = new e(2);
        eVar.a(this.f52650a);
        d dVar = this.f52651b;
        if (dVar != null) {
            eVar.a(new r1(false, 0, dVar));
        }
        return new o1(eVar);
    }

    public b i() {
        return this.f52650a;
    }

    public d j() {
        return this.f52651b;
    }
}
