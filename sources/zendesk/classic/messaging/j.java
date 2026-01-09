package zendesk.classic.messaging;

import android.os.Handler;
/* compiled from: MessagingActivityModule_HandlerFactory.java */
/* loaded from: classes5.dex */
public final class j implements dagger.internal.b<Handler> {

    /* compiled from: MessagingActivityModule_HandlerFactory.java */
    /* loaded from: classes5.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final j f56209a = new j();
    }

    public static j a() {
        return a.f56209a;
    }

    public static Handler c() {
        return (Handler) dagger.internal.d.e(g.c());
    }

    @Override // vj.a
    /* renamed from: b */
    public Handler get() {
        return c();
    }
}
