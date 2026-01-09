package e2;

import androidx.work.impl.a0;
import androidx.work.impl.n0;
import androidx.work.t;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: TimeLimiter.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a */
    private final t f41806a;

    /* renamed from: b */
    private final n0 f41807b;

    /* renamed from: c */
    private final long f41808c;

    /* renamed from: d */
    private final Object f41809d;

    /* renamed from: e */
    private final Map<a0, Runnable> f41810e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(t runnableScheduler, n0 launcher) {
        this(runnableScheduler, launcher, 0L, 4, null);
        r.g(runnableScheduler, "runnableScheduler");
        r.g(launcher, "launcher");
    }

    public static final void d(d this$0, a0 token) {
        r.g(this$0, "this$0");
        r.g(token, "$token");
        this$0.f41807b.d(token, 3);
    }

    public final void b(a0 token) {
        Runnable remove;
        r.g(token, "token");
        synchronized (this.f41809d) {
            remove = this.f41810e.remove(token);
        }
        if (remove != null) {
            this.f41806a.a(remove);
        }
    }

    public final void c(a0 token) {
        r.g(token, "token");
        c cVar = new c(this, token);
        synchronized (this.f41809d) {
            this.f41810e.put(token, cVar);
        }
        this.f41806a.b(this.f41808c, cVar);
    }

    public d(t runnableScheduler, n0 launcher, long j10) {
        r.g(runnableScheduler, "runnableScheduler");
        r.g(launcher, "launcher");
        this.f41806a = runnableScheduler;
        this.f41807b = launcher;
        this.f41808c = j10;
        this.f41809d = new Object();
        this.f41810e = new LinkedHashMap();
    }

    public /* synthetic */ d(t tVar, n0 n0Var, long j10, int i10, j jVar) {
        this(tVar, n0Var, (i10 & 4) != 0 ? TimeUnit.MINUTES.toMillis(90L) : j10);
    }
}
