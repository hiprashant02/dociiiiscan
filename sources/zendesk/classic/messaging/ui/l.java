package zendesk.classic.messaging.ui;
/* compiled from: InputBoxAttachmentClickListener_Factory.java */
/* loaded from: classes5.dex */
public final class l implements dagger.internal.b<k> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<androidx.appcompat.app.d> f56497a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<zendesk.belvedere.e> f56498b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<hp.d> f56499c;

    public l(vj.a<androidx.appcompat.app.d> aVar, vj.a<zendesk.belvedere.e> aVar2, vj.a<hp.d> aVar3) {
        this.f56497a = aVar;
        this.f56498b = aVar2;
        this.f56499c = aVar3;
    }

    public static l a(vj.a<androidx.appcompat.app.d> aVar, vj.a<zendesk.belvedere.e> aVar2, vj.a<hp.d> aVar3) {
        return new l(aVar, aVar2, aVar3);
    }

    public static k c(androidx.appcompat.app.d dVar, zendesk.belvedere.e eVar, hp.d dVar2) {
        return new k(dVar, eVar, dVar2);
    }

    @Override // vj.a
    /* renamed from: b */
    public k get() {
        return c(this.f56497a.get(), this.f56498b.get(), this.f56499c.get());
    }
}
