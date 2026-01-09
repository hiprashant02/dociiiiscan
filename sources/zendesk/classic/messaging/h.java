package zendesk.classic.messaging;
/* compiled from: MessagingActivityModule_BelvedereUiFactory.java */
/* loaded from: classes5.dex */
public final class h implements dagger.internal.b<zendesk.belvedere.e> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<androidx.appcompat.app.d> f56207a;

    public h(vj.a<androidx.appcompat.app.d> aVar) {
        this.f56207a = aVar;
    }

    public static zendesk.belvedere.e a(androidx.appcompat.app.d dVar) {
        return (zendesk.belvedere.e) dagger.internal.d.e(g.a(dVar));
    }

    public static h b(vj.a<androidx.appcompat.app.d> aVar) {
        return new h(aVar);
    }

    @Override // vj.a
    /* renamed from: c */
    public zendesk.belvedere.e get() {
        return a(this.f56207a.get());
    }
}
