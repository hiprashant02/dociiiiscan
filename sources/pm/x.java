package pm;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes5.dex */
public class x extends a0 {

    /* renamed from: g  reason: collision with root package name */
    static Map f50497g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    static Map f50498h;

    /* renamed from: f  reason: collision with root package name */
    private rl.p f50499f;

    static {
        HashMap hashMap = new HashMap();
        f50498h = hashMap;
        org.bouncycastle.asn1.q qVar = b.f50406b;
        hashMap.put(qVar, oo.d.c(8));
        Map map = f50498h;
        org.bouncycastle.asn1.q qVar2 = b.f50414f;
        map.put(qVar2, oo.d.c(16));
        Map map2 = f50498h;
        org.bouncycastle.asn1.q qVar3 = b.f50416g;
        map2.put(qVar3, oo.d.c(16));
        Map map3 = f50498h;
        org.bouncycastle.asn1.q qVar4 = b.f50418h;
        map3.put(qVar4, oo.d.c(16));
        f50497g.put(qVar, oo.d.c(192));
        f50497g.put(qVar2, oo.d.c(128));
        f50497g.put(qVar3, oo.d.c(192));
        f50497g.put(qVar4, oo.d.c(256));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(rl.p pVar, km.a aVar, h hVar, a aVar2) {
        super(pVar.l(), aVar, hVar, aVar2);
        this.f50499f = pVar;
        this.f50399a = new w();
    }

    @Override // pm.a0
    protected c0 d(y yVar) {
        v vVar = (v) yVar;
        km.a i10 = km.a.i(km.a.i(this.f50499f.l()).k());
        return vVar.f(i10, this.f50401c, vVar.b(vVar.d(), e(), ((Integer) f50497g.get(i10.h())).intValue()), this.f50499f.h().u());
    }

    public km.a e() {
        return this.f50499f.k();
    }
}
