package q1;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import xj.e0;
/* compiled from: TransactionExecutor.kt */
/* loaded from: classes.dex */
public final class d0 implements Executor {

    /* renamed from: a */
    private final Executor f50768a;

    /* renamed from: b */
    private final ArrayDeque<Runnable> f50769b;

    /* renamed from: c */
    private Runnable f50770c;

    /* renamed from: d */
    private final Object f50771d;

    public d0(Executor executor) {
        kotlin.jvm.internal.r.g(executor, "executor");
        this.f50768a = executor;
        this.f50769b = new ArrayDeque<>();
        this.f50771d = new Object();
    }

    public static final void b(Runnable command, d0 this$0) {
        kotlin.jvm.internal.r.g(command, "$command");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            command.run();
        } finally {
            this$0.c();
        }
    }

    public final void c() {
        synchronized (this.f50771d) {
            Runnable poll = this.f50769b.poll();
            Runnable runnable = poll;
            this.f50770c = runnable;
            if (poll != null) {
                this.f50768a.execute(runnable);
            }
            e0 e0Var = e0.f54843a;
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        kotlin.jvm.internal.r.g(command, "command");
        synchronized (this.f50771d) {
            this.f50769b.offer(new c0(command, this));
            if (this.f50770c == null) {
                c();
            }
            e0 e0Var = e0.f54843a;
        }
    }
}
