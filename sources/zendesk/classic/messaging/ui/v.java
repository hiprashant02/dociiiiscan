package zendesk.classic.messaging.ui;
/* compiled from: MessagingComposer_Factory.java */
/* loaded from: classes5.dex */
public final class v implements dagger.internal.b<u> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<androidx.appcompat.app.d> f56566a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<zendesk.classic.messaging.x> f56567b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<zendesk.belvedere.e> f56568c;

    /* renamed from: d  reason: collision with root package name */
    private final vj.a<hp.d> f56569d;

    /* renamed from: e  reason: collision with root package name */
    private final vj.a<m> f56570e;

    /* renamed from: f  reason: collision with root package name */
    private final vj.a<k> f56571f;

    /* renamed from: g  reason: collision with root package name */
    private final vj.a<hp.q> f56572g;

    public v(vj.a<androidx.appcompat.app.d> aVar, vj.a<zendesk.classic.messaging.x> aVar2, vj.a<zendesk.belvedere.e> aVar3, vj.a<hp.d> aVar4, vj.a<m> aVar5, vj.a<k> aVar6, vj.a<hp.q> aVar7) {
        this.f56566a = aVar;
        this.f56567b = aVar2;
        this.f56568c = aVar3;
        this.f56569d = aVar4;
        this.f56570e = aVar5;
        this.f56571f = aVar6;
        this.f56572g = aVar7;
    }

    public static v a(vj.a<androidx.appcompat.app.d> aVar, vj.a<zendesk.classic.messaging.x> aVar2, vj.a<zendesk.belvedere.e> aVar3, vj.a<hp.d> aVar4, vj.a<m> aVar5, vj.a<k> aVar6, vj.a<hp.q> aVar7) {
        return new v(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public static u c(androidx.appcompat.app.d dVar, zendesk.classic.messaging.x xVar, zendesk.belvedere.e eVar, hp.d dVar2, m mVar, Object obj, hp.q qVar) {
        return new u(dVar, xVar, eVar, dVar2, mVar, (k) obj, qVar);
    }

    @Override // vj.a
    /* renamed from: b */
    public u get() {
        return c(this.f56566a.get(), this.f56567b.get(), this.f56568c.get(), this.f56569d.get(), this.f56570e.get(), this.f56571f.get(), this.f56572g.get());
    }
}
