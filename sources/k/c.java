package k;

import java.util.concurrent.Executor;
/* compiled from: ArchTaskExecutor.java */
/* loaded from: classes.dex */
public class c extends f {

    /* renamed from: c */
    private static volatile c f47315c;

    /* renamed from: d */
    private static final Executor f47316d = new a();

    /* renamed from: e */
    private static final Executor f47317e = new b();

    /* renamed from: a */
    private f f47318a;

    /* renamed from: b */
    private final f f47319b;

    private c() {
        d dVar = new d();
        this.f47319b = dVar;
        this.f47318a = dVar;
    }

    public static Executor g() {
        return f47317e;
    }

    public static c h() {
        if (f47315c != null) {
            return f47315c;
        }
        synchronized (c.class) {
            if (f47315c == null) {
                f47315c = new c();
            }
        }
        return f47315c;
    }

    public static /* synthetic */ void i(Runnable runnable) {
        h().d(runnable);
    }

    public static /* synthetic */ void j(Runnable runnable) {
        h().a(runnable);
    }

    @Override // k.f
    public void a(Runnable runnable) {
        this.f47318a.a(runnable);
    }

    @Override // k.f
    public boolean c() {
        return this.f47318a.c();
    }

    @Override // k.f
    public void d(Runnable runnable) {
        this.f47318a.d(runnable);
    }
}
