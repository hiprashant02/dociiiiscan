package pa;
/* compiled from: EventStoreModule_DbNameFactory.java */
/* loaded from: classes2.dex */
public final class g implements com.google.android.datatransport.runtime.dagger.internal.b<String> {

    /* compiled from: EventStoreModule_DbNameFactory.java */
    /* loaded from: classes2.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final g f50118a = new g();
    }

    public static g a() {
        return a.f50118a;
    }

    public static String b() {
        return (String) com.google.android.datatransport.runtime.dagger.internal.d.c(f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // vj.a
    /* renamed from: c */
    public String get() {
        return b();
    }
}
