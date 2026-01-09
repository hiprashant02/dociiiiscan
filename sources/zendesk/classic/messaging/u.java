package zendesk.classic.messaging;

import android.content.Context;
/* compiled from: MessagingEventSerializer_Factory.java */
/* loaded from: classes5.dex */
public final class u implements dagger.internal.b<t> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Context> f56258a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<b0> f56259b;

    public u(vj.a<Context> aVar, vj.a<b0> aVar2) {
        this.f56258a = aVar;
        this.f56259b = aVar2;
    }

    public static u a(vj.a<Context> aVar, vj.a<b0> aVar2) {
        return new u(aVar, aVar2);
    }

    public static t c(Context context, Object obj) {
        return new t(context, (b0) obj);
    }

    @Override // vj.a
    /* renamed from: b */
    public t get() {
        return c(this.f56258a.get(), this.f56259b.get());
    }
}
