package ja;

import android.content.Context;
/* compiled from: MetadataBackendRegistry_Factory.java */
/* loaded from: classes2.dex */
public final class j implements com.google.android.datatransport.runtime.dagger.internal.b<i> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Context> f47091a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<g> f47092b;

    public j(vj.a<Context> aVar, vj.a<g> aVar2) {
        this.f47091a = aVar;
        this.f47092b = aVar2;
    }

    public static j a(vj.a<Context> aVar, vj.a<g> aVar2) {
        return new j(aVar, aVar2);
    }

    public static i c(Context context, Object obj) {
        return new i(context, (g) obj);
    }

    @Override // vj.a
    /* renamed from: b */
    public i get() {
        return c(this.f47091a.get(), this.f47092b.get());
    }
}
