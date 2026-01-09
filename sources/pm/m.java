package pm;
/* loaded from: classes5.dex */
public class m extends a0 {

    /* renamed from: f  reason: collision with root package name */
    private rl.g f50480f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(rl.g gVar, km.a aVar, h hVar, a aVar2) {
        super(gVar.l(), aVar, hVar, aVar2);
        this.f50480f = gVar;
        this.f50399a = new l(gVar.k().i().u());
    }

    @Override // pm.a0
    protected c0 d(y yVar) {
        return ((k) yVar).a(this.f50400b, this.f50401c, this.f50480f.h().u());
    }
}
