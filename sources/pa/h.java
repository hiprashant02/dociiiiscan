package pa;

import android.content.Context;
/* compiled from: EventStoreModule_PackageNameFactory.java */
/* loaded from: classes2.dex */
public final class h implements com.google.android.datatransport.runtime.dagger.internal.b<String> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Context> f50120a;

    public h(vj.a<Context> aVar) {
        this.f50120a = aVar;
    }

    public static h a(vj.a<Context> aVar) {
        return new h(aVar);
    }

    public static String c(Context context) {
        return (String) com.google.android.datatransport.runtime.dagger.internal.d.c(f.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // vj.a
    /* renamed from: b */
    public String get() {
        return c(this.f50120a.get());
    }
}
