package ia;

import java.util.concurrent.Executor;
/* compiled from: ExecutionModule_ExecutorFactory.java */
/* loaded from: classes2.dex */
public final class k implements com.google.android.datatransport.runtime.dagger.internal.b<Executor> {

    /* compiled from: ExecutionModule_ExecutorFactory.java */
    /* loaded from: classes2.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final k f45118a = new k();
    }

    public static k a() {
        return a.f45118a;
    }

    public static Executor b() {
        return (Executor) com.google.android.datatransport.runtime.dagger.internal.d.c(j.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // vj.a
    /* renamed from: c */
    public Executor get() {
        return b();
    }
}
