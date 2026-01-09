package hp;
/* compiled from: BelvedereMediaResolverCallback_Factory.java */
/* loaded from: classes5.dex */
public final class g implements dagger.internal.b<f> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<i> f44699a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<zendesk.classic.messaging.e> f44700b;

    public g(vj.a<i> aVar, vj.a<zendesk.classic.messaging.e> aVar2) {
        this.f44699a = aVar;
        this.f44700b = aVar2;
    }

    public static g a(vj.a<i> aVar, vj.a<zendesk.classic.messaging.e> aVar2) {
        return new g(aVar, aVar2);
    }

    public static f c(i iVar, zendesk.classic.messaging.e eVar) {
        return new f(iVar, eVar);
    }

    @Override // vj.a
    /* renamed from: b */
    public f get() {
        return c(this.f44699a.get(), this.f44700b.get());
    }
}
