package ja;

import android.content.Context;
/* compiled from: CreationContextFactory_Factory.java */
/* loaded from: classes2.dex */
public final class h implements com.google.android.datatransport.runtime.dagger.internal.b<g> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Context> f47083a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<ra.a> f47084b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<ra.a> f47085c;

    public h(vj.a<Context> aVar, vj.a<ra.a> aVar2, vj.a<ra.a> aVar3) {
        this.f47083a = aVar;
        this.f47084b = aVar2;
        this.f47085c = aVar3;
    }

    public static h a(vj.a<Context> aVar, vj.a<ra.a> aVar2, vj.a<ra.a> aVar3) {
        return new h(aVar, aVar2, aVar3);
    }

    public static g c(Context context, ra.a aVar, ra.a aVar2) {
        return new g(context, aVar, aVar2);
    }

    @Override // vj.a
    /* renamed from: b */
    public g get() {
        return c(this.f47083a.get(), this.f47084b.get(), this.f47085c.get());
    }
}
