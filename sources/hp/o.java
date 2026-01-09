package hp;

import android.content.Context;
import android.content.res.Resources;
/* compiled from: MessagingModule_ResourcesFactory.java */
/* loaded from: classes5.dex */
public final class o implements dagger.internal.b<Resources> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Context> f44706a;

    public o(vj.a<Context> aVar) {
        this.f44706a = aVar;
    }

    public static o a(vj.a<Context> aVar) {
        return new o(aVar);
    }

    public static Resources c(Context context) {
        return (Resources) dagger.internal.d.e(l.c(context));
    }

    @Override // vj.a
    /* renamed from: b */
    public Resources get() {
        return c(this.f44706a.get());
    }
}
