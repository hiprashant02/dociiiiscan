package ra;
/* compiled from: TimeModule_EventClockFactory.java */
/* loaded from: classes2.dex */
public final class c implements com.google.android.datatransport.runtime.dagger.internal.b<ra.a> {

    /* compiled from: TimeModule_EventClockFactory.java */
    /* loaded from: classes2.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final c f51854a = new c();
    }

    public static c a() {
        return a.f51854a;
    }

    public static ra.a b() {
        return (ra.a) com.google.android.datatransport.runtime.dagger.internal.d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // vj.a
    /* renamed from: c */
    public ra.a get() {
        return b();
    }
}
