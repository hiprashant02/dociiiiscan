package hp;

import android.os.Handler;
/* compiled from: TypingEventDispatcher_Factory.java */
/* loaded from: classes5.dex */
public final class r implements dagger.internal.b<q> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<i> f44718a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<Handler> f44719b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<zendesk.classic.messaging.e> f44720c;

    public r(vj.a<i> aVar, vj.a<Handler> aVar2, vj.a<zendesk.classic.messaging.e> aVar3) {
        this.f44718a = aVar;
        this.f44719b = aVar2;
        this.f44720c = aVar3;
    }

    public static r a(vj.a<i> aVar, vj.a<Handler> aVar2, vj.a<zendesk.classic.messaging.e> aVar3) {
        return new r(aVar, aVar2, aVar3);
    }

    public static q c(i iVar, Handler handler, zendesk.classic.messaging.e eVar) {
        return new q(iVar, handler, eVar);
    }

    @Override // vj.a
    /* renamed from: b */
    public q get() {
        return c(this.f44718a.get(), this.f44719b.get(), this.f44720c.get());
    }
}
