package zendesk.classic.messaging;
/* compiled from: MessagingDialog_Factory.java */
/* loaded from: classes5.dex */
public final class s implements dagger.internal.b<r> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<androidx.appcompat.app.d> f56248a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<x> f56249b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<ip.a> f56250c;

    public s(vj.a<androidx.appcompat.app.d> aVar, vj.a<x> aVar2, vj.a<ip.a> aVar3) {
        this.f56248a = aVar;
        this.f56249b = aVar2;
        this.f56250c = aVar3;
    }

    public static s a(vj.a<androidx.appcompat.app.d> aVar, vj.a<x> aVar2, vj.a<ip.a> aVar3) {
        return new s(aVar, aVar2, aVar3);
    }

    public static r c(androidx.appcompat.app.d dVar, x xVar, ip.a aVar) {
        return new r(dVar, xVar, aVar);
    }

    @Override // vj.a
    /* renamed from: b */
    public r get() {
        return c(this.f56248a.get(), this.f56249b.get(), this.f56250c.get());
    }
}
