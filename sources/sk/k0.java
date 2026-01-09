package sk;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sk.z0;
/* compiled from: DefaultExecutor.kt */
/* loaded from: classes5.dex */
public final class k0 extends z0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: i  reason: collision with root package name */
    public static final k0 f52545i;

    /* renamed from: j  reason: collision with root package name */
    private static final long f52546j;

    static {
        Long l10;
        k0 k0Var = new k0();
        f52545i = k0Var;
        y0.a1(k0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f52546j = timeUnit.toNanos(l10.longValue());
    }

    private k0() {
    }

    private final synchronized void L1() {
        if (!O1()) {
            return;
        }
        debugStatus = 3;
        G1();
        kotlin.jvm.internal.r.e(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
    }

    private final synchronized Thread M1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(k0.class.getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean N1() {
        if (debugStatus == 4) {
            return true;
        }
        return false;
    }

    private final boolean O1() {
        int i10 = debugStatus;
        if (i10 != 2 && i10 != 3) {
            return false;
        }
        return true;
    }

    private final synchronized boolean P1() {
        if (O1()) {
            return false;
        }
        debugStatus = 1;
        kotlin.jvm.internal.r.e(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void Q1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean E1;
        j2.f52543a.d(this);
        c.a();
        try {
            if (!P1()) {
                if (!E1) {
                    return;
                }
                return;
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long f12 = f1();
                if (f12 == Long.MAX_VALUE) {
                    c.a();
                    long nanoTime = System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = f52546j + nanoTime;
                    }
                    long j11 = j10 - nanoTime;
                    if (j11 > 0) {
                        f12 = ok.g.e(f12, j11);
                    } else {
                        _thread = null;
                        L1();
                        c.a();
                        if (!E1()) {
                            s1();
                            return;
                        }
                        return;
                    }
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (f12 > 0) {
                    if (O1()) {
                        _thread = null;
                        L1();
                        c.a();
                        if (!E1()) {
                            s1();
                            return;
                        }
                        return;
                    }
                    c.a();
                    LockSupport.parkNanos(this, f12);
                }
            }
        } finally {
            _thread = null;
            L1();
            c.a();
            if (!E1()) {
                s1();
            }
        }
    }

    @Override // sk.a1
    protected Thread s1() {
        Thread thread = _thread;
        if (thread == null) {
            return M1();
        }
        return thread;
    }

    @Override // sk.z0, sk.y0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // sk.a1
    protected void t1(long j10, z0.b bVar) {
        Q1();
    }

    @Override // sk.z0
    public void y1(Runnable runnable) {
        if (N1()) {
            Q1();
        }
        super.y1(runnable);
    }
}
