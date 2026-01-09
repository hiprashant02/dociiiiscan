package zendesk.classic.messaging;
/* compiled from: MessagingViewModel_Factory.java */
/* loaded from: classes5.dex */
public final class y implements dagger.internal.b<x> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<v> f56654a;

    public y(vj.a<v> aVar) {
        this.f56654a = aVar;
    }

    public static y a(vj.a<v> aVar) {
        return new y(aVar);
    }

    public static x c(Object obj) {
        return new x((v) obj);
    }

    @Override // vj.a
    /* renamed from: b */
    public x get() {
        return c(this.f56654a.get());
    }
}
