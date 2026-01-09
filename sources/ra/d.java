package ra;
/* compiled from: TimeModule_UptimeClockFactory.java */
/* loaded from: classes2.dex */
public final class d implements com.google.android.datatransport.runtime.dagger.internal.b<ra.a> {

    /* compiled from: TimeModule_UptimeClockFactory.java */
    /* loaded from: classes2.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final d f51855a = new d();
    }

    public static d a() {
        return a.f51855a;
    }

    public static ra.a c() {
        return (ra.a) com.google.android.datatransport.runtime.dagger.internal.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // vj.a
    /* renamed from: b */
    public ra.a get() {
        return c();
    }
}
