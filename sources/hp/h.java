package hp;
/* compiled from: EventFactory_Factory.java */
/* loaded from: classes5.dex */
public final class h implements dagger.internal.b<zendesk.classic.messaging.e> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<ip.a> f44701a;

    public h(vj.a<ip.a> aVar) {
        this.f44701a = aVar;
    }

    public static h a(vj.a<ip.a> aVar) {
        return new h(aVar);
    }

    public static zendesk.classic.messaging.e c(ip.a aVar) {
        return new zendesk.classic.messaging.e(aVar);
    }

    @Override // vj.a
    /* renamed from: b */
    public zendesk.classic.messaging.e get() {
        return c(this.f44701a.get());
    }
}
