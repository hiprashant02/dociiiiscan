package ia;
/* compiled from: TransportImpl.java */
/* loaded from: classes2.dex */
final class r<T> implements ga.e<T> {

    /* renamed from: a */
    private final o f45125a;

    /* renamed from: b */
    private final String f45126b;

    /* renamed from: c */
    private final ga.b f45127c;

    /* renamed from: d */
    private final ga.d<T, byte[]> f45128d;

    /* renamed from: e */
    private final s f45129e;

    public r(o oVar, String str, ga.b bVar, ga.d<T, byte[]> dVar, s sVar) {
        this.f45125a = oVar;
        this.f45126b = str;
        this.f45127c = bVar;
        this.f45128d = dVar;
        this.f45129e = sVar;
    }

    @Override // ga.e
    public void a(ga.c<T> cVar, ga.g gVar) {
        this.f45129e.a(n.a().e(this.f45125a).c(cVar).f(this.f45126b).d(this.f45128d).b(this.f45127c).a(), gVar);
    }

    @Override // ga.e
    public void b(ga.c<T> cVar) {
        a(cVar, new q());
    }

    public static /* synthetic */ void d(Exception exc) {
    }
}
