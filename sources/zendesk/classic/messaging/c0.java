package zendesk.classic.messaging;

import android.content.Context;
/* compiled from: TimestampFactory_Factory.java */
/* loaded from: classes5.dex */
public final class c0 implements dagger.internal.b<b0> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Context> f56165a;

    public c0(vj.a<Context> aVar) {
        this.f56165a = aVar;
    }

    public static c0 a(vj.a<Context> aVar) {
        return new c0(aVar);
    }

    public static b0 c(Context context) {
        return new b0(context);
    }

    @Override // vj.a
    /* renamed from: b */
    public b0 get() {
        return c(this.f56165a.get());
    }
}
