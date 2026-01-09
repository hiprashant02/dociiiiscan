package zendesk.classic.messaging.ui;
/* compiled from: InputBoxConsumer_Factory.java */
/* loaded from: classes5.dex */
public final class n implements dagger.internal.b<m> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<hp.i> f56506a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<zendesk.classic.messaging.e> f56507b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<zendesk.belvedere.e> f56508c;

    /* renamed from: d  reason: collision with root package name */
    private final vj.a<zendesk.belvedere.a> f56509d;

    /* renamed from: e  reason: collision with root package name */
    private final vj.a<hp.d> f56510e;

    /* renamed from: f  reason: collision with root package name */
    private final vj.a<hp.f> f56511f;

    public n(vj.a<hp.i> aVar, vj.a<zendesk.classic.messaging.e> aVar2, vj.a<zendesk.belvedere.e> aVar3, vj.a<zendesk.belvedere.a> aVar4, vj.a<hp.d> aVar5, vj.a<hp.f> aVar6) {
        this.f56506a = aVar;
        this.f56507b = aVar2;
        this.f56508c = aVar3;
        this.f56509d = aVar4;
        this.f56510e = aVar5;
        this.f56511f = aVar6;
    }

    public static n a(vj.a<hp.i> aVar, vj.a<zendesk.classic.messaging.e> aVar2, vj.a<zendesk.belvedere.e> aVar3, vj.a<zendesk.belvedere.a> aVar4, vj.a<hp.d> aVar5, vj.a<hp.f> aVar6) {
        return new n(aVar, aVar2, aVar3, aVar4, aVar5, aVar6);
    }

    public static m c(hp.i iVar, zendesk.classic.messaging.e eVar, zendesk.belvedere.e eVar2, zendesk.belvedere.a aVar, hp.d dVar, hp.f fVar) {
        return new m(iVar, eVar, eVar2, aVar, dVar, fVar);
    }

    @Override // vj.a
    /* renamed from: b */
    public m get() {
        return c(this.f56506a.get(), this.f56507b.get(), this.f56508c.get(), this.f56509d.get(), this.f56510e.get(), this.f56511f.get());
    }
}
