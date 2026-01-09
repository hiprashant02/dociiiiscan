package zendesk.classic.messaging;
/* compiled from: MessagingActivityModule_MultilineResponseOptionsEnabledFactory.java */
/* loaded from: classes5.dex */
public final class k implements dagger.internal.b<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<n> f56210a;

    public k(vj.a<n> aVar) {
        this.f56210a = aVar;
    }

    public static k a(vj.a<n> aVar) {
        return new k(aVar);
    }

    public static boolean c(Object obj) {
        return g.d((n) obj);
    }

    @Override // vj.a
    /* renamed from: b */
    public Boolean get() {
        return Boolean.valueOf(c(this.f56210a.get()));
    }
}
