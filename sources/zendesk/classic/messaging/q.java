package zendesk.classic.messaging;
/* compiled from: MessagingConversationLog_Factory.java */
/* loaded from: classes5.dex */
public final class q implements dagger.internal.b<p> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<t> f56232a;

    public q(vj.a<t> aVar) {
        this.f56232a = aVar;
    }

    public static q a(vj.a<t> aVar) {
        return new q(aVar);
    }

    public static p c(Object obj) {
        return new p((t) obj);
    }

    @Override // vj.a
    /* renamed from: b */
    public p get() {
        return c(this.f56232a.get());
    }
}
