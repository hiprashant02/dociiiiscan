package pa;
/* compiled from: EventStoreModule_StoreConfigFactory.java */
/* loaded from: classes2.dex */
public final class j implements com.google.android.datatransport.runtime.dagger.internal.b<e> {

    /* compiled from: EventStoreModule_StoreConfigFactory.java */
    /* loaded from: classes2.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final j f50125a = new j();
    }

    public static j a() {
        return a.f50125a;
    }

    public static e c() {
        return (e) com.google.android.datatransport.runtime.dagger.internal.d.c(f.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // vj.a
    /* renamed from: b */
    public e get() {
        return c();
    }
}
