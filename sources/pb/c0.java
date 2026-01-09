package pb;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final class c0 implements e {

    /* renamed from: a  reason: collision with root package name */
    private final c0 f50196a = this;

    /* renamed from: b  reason: collision with root package name */
    private final qb.f f50197b;

    /* renamed from: c  reason: collision with root package name */
    private final qb.f f50198c;

    /* renamed from: d  reason: collision with root package name */
    private final qb.f f50199d;

    /* renamed from: e  reason: collision with root package name */
    private final qb.f f50200e;

    /* renamed from: f  reason: collision with root package name */
    private final qb.f f50201f;

    /* renamed from: g  reason: collision with root package name */
    private final qb.f f50202g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ c0(n nVar, b0 b0Var) {
        p pVar = new p(nVar);
        this.f50197b = pVar;
        qb.f a10 = qb.d.a(new x(pVar));
        this.f50198c = a10;
        qb.f a11 = qb.d.a(new v(pVar, a10));
        this.f50199d = a11;
        qb.f a12 = qb.d.a(new j(pVar));
        this.f50200e = a12;
        qb.f a13 = qb.d.a(new m(a11, a12, pVar));
        this.f50201f = a13;
        this.f50202g = qb.d.a(new o(a13));
    }

    @Override // pb.e
    public final b zza() {
        return (b) this.f50202g.zza();
    }
}
