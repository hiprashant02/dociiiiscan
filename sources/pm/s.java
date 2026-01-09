package pm;
/* loaded from: classes5.dex */
public class s extends a0 {

    /* renamed from: f  reason: collision with root package name */
    private rl.j f50485f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(rl.j jVar, km.a aVar, h hVar, a aVar2) {
        super(jVar.j(), aVar, hVar, aVar2);
        r rVar;
        this.f50485f = jVar;
        rl.r k10 = jVar.k();
        boolean j10 = k10.j();
        ol.c h10 = k10.h();
        if (j10) {
            rVar = new r(org.bouncycastle.asn1.r.s(h10).u());
        } else {
            rl.e h11 = rl.e.h(h10);
            rVar = new r(h11.i(), h11.j().v());
        }
        this.f50399a = rVar;
    }

    @Override // pm.a0
    protected c0 d(y yVar) {
        return ((q) yVar).a(this.f50400b, this.f50401c, this.f50485f.h().u());
    }
}
