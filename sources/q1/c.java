package q1;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import xj.e0;
/* compiled from: AutoCloser.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: m */
    public static final a f50727m = new a(null);

    /* renamed from: a */
    public u1.j f50728a;

    /* renamed from: b */
    private final Handler f50729b;

    /* renamed from: c */
    private Runnable f50730c;

    /* renamed from: d */
    private final Object f50731d;

    /* renamed from: e */
    private long f50732e;

    /* renamed from: f */
    private final Executor f50733f;

    /* renamed from: g */
    private int f50734g;

    /* renamed from: h */
    private long f50735h;

    /* renamed from: i */
    private u1.i f50736i;

    /* renamed from: j */
    private boolean f50737j;

    /* renamed from: k */
    private final Runnable f50738k;

    /* renamed from: l */
    private final Runnable f50739l;

    /* compiled from: AutoCloser.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public c(long j10, TimeUnit autoCloseTimeUnit, Executor autoCloseExecutor) {
        kotlin.jvm.internal.r.g(autoCloseTimeUnit, "autoCloseTimeUnit");
        kotlin.jvm.internal.r.g(autoCloseExecutor, "autoCloseExecutor");
        this.f50729b = new Handler(Looper.getMainLooper());
        this.f50731d = new Object();
        this.f50732e = autoCloseTimeUnit.toMillis(j10);
        this.f50733f = autoCloseExecutor;
        this.f50735h = SystemClock.uptimeMillis();
        this.f50738k = new q1.a(this);
        this.f50739l = new b(this);
    }

    public static final void c(c this$0) {
        e0 e0Var;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        synchronized (this$0.f50731d) {
            if (SystemClock.uptimeMillis() - this$0.f50735h < this$0.f50732e) {
                return;
            }
            if (this$0.f50734g != 0) {
                return;
            }
            Runnable runnable = this$0.f50730c;
            if (runnable != null) {
                runnable.run();
                e0Var = e0.f54843a;
            } else {
                e0Var = null;
            }
            if (e0Var != null) {
                u1.i iVar = this$0.f50736i;
                if (iVar != null && iVar.isOpen()) {
                    iVar.close();
                }
                this$0.f50736i = null;
                e0 e0Var2 = e0.f54843a;
                return;
            }
            throw new IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568".toString());
        }
    }

    public static final void f(c this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f50733f.execute(this$0.f50739l);
    }

    public final void d() {
        synchronized (this.f50731d) {
            this.f50737j = true;
            u1.i iVar = this.f50736i;
            if (iVar != null) {
                iVar.close();
            }
            this.f50736i = null;
            e0 e0Var = e0.f54843a;
        }
    }

    public final void e() {
        boolean z10;
        synchronized (this.f50731d) {
            int i10 = this.f50734g;
            if (i10 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int i11 = i10 - 1;
                this.f50734g = i11;
                if (i11 == 0) {
                    if (this.f50736i == null) {
                        return;
                    }
                    this.f50729b.postDelayed(this.f50738k, this.f50732e);
                }
                e0 e0Var = e0.f54843a;
                return;
            }
            throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement".toString());
        }
    }

    public final <V> V g(jk.l<? super u1.i, ? extends V> block) {
        kotlin.jvm.internal.r.g(block, "block");
        try {
            return block.invoke(j());
        } finally {
            e();
        }
    }

    public final u1.i h() {
        return this.f50736i;
    }

    public final u1.j i() {
        u1.j jVar = this.f50728a;
        if (jVar != null) {
            return jVar;
        }
        kotlin.jvm.internal.r.x("delegateOpenHelper");
        return null;
    }

    public final u1.i j() {
        synchronized (this.f50731d) {
            this.f50729b.removeCallbacks(this.f50738k);
            this.f50734g++;
            if (!this.f50737j) {
                u1.i iVar = this.f50736i;
                if (iVar != null && iVar.isOpen()) {
                    return iVar;
                }
                u1.i H0 = i().H0();
                this.f50736i = H0;
                return H0;
            }
            throw new IllegalStateException("Attempting to open already closed database.".toString());
        }
    }

    public final void k(u1.j delegateOpenHelper) {
        kotlin.jvm.internal.r.g(delegateOpenHelper, "delegateOpenHelper");
        n(delegateOpenHelper);
    }

    public final boolean l() {
        return !this.f50737j;
    }

    public final void m(Runnable onAutoClose) {
        kotlin.jvm.internal.r.g(onAutoClose, "onAutoClose");
        this.f50730c = onAutoClose;
    }

    public final void n(u1.j jVar) {
        kotlin.jvm.internal.r.g(jVar, "<set-?>");
        this.f50728a = jVar;
    }
}
