package okio;

import com.ironsource.f4;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: AsyncTimeout.kt */
/* loaded from: classes5.dex */
public class c extends e0 {
    public static final a Companion = new a(null);
    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    private static final int TIMEOUT_WRITE_SIZE = 65536;
    private static final Condition condition;
    private static c head;
    private static final ReentrantLock lock;
    private boolean inQueue;
    private c next;
    private long timeoutAt;

    /* compiled from: AsyncTimeout.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(c cVar) {
            ReentrantLock f10 = c.Companion.f();
            f10.lock();
            try {
                if (cVar.inQueue) {
                    cVar.inQueue = false;
                    for (c cVar2 = c.head; cVar2 != null; cVar2 = cVar2.next) {
                        if (cVar2.next == cVar) {
                            cVar2.next = cVar.next;
                            cVar.next = null;
                            return false;
                        }
                    }
                    f10.unlock();
                    return true;
                }
                return false;
            } finally {
                f10.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(c cVar, long j10, boolean z10) {
            ReentrantLock f10 = c.Companion.f();
            f10.lock();
            try {
                if (!cVar.inQueue) {
                    cVar.inQueue = true;
                    if (c.head == null) {
                        c.head = new c();
                        new b().start();
                    }
                    long nanoTime = System.nanoTime();
                    int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
                    if (i10 != 0 && z10) {
                        cVar.timeoutAt = Math.min(j10, cVar.deadlineNanoTime() - nanoTime) + nanoTime;
                    } else if (i10 != 0) {
                        cVar.timeoutAt = j10 + nanoTime;
                    } else if (z10) {
                        cVar.timeoutAt = cVar.deadlineNanoTime();
                    } else {
                        throw new AssertionError();
                    }
                    long remainingNanos = cVar.remainingNanos(nanoTime);
                    c cVar2 = c.head;
                    kotlin.jvm.internal.r.d(cVar2);
                    while (cVar2.next != null) {
                        c cVar3 = cVar2.next;
                        kotlin.jvm.internal.r.d(cVar3);
                        if (remainingNanos < cVar3.remainingNanos(nanoTime)) {
                            break;
                        }
                        cVar2 = cVar2.next;
                        kotlin.jvm.internal.r.d(cVar2);
                    }
                    cVar.next = cVar2.next;
                    cVar2.next = cVar;
                    if (cVar2 == c.head) {
                        c.Companion.e().signal();
                    }
                    xj.e0 e0Var = xj.e0.f54843a;
                    return;
                }
                throw new IllegalStateException("Unbalanced enter/exit".toString());
            } finally {
                f10.unlock();
            }
        }

        public final c c() {
            c cVar = c.head;
            kotlin.jvm.internal.r.d(cVar);
            c cVar2 = cVar.next;
            if (cVar2 != null) {
                long remainingNanos = cVar2.remainingNanos(System.nanoTime());
                if (remainingNanos <= 0) {
                    c cVar3 = c.head;
                    kotlin.jvm.internal.r.d(cVar3);
                    cVar3.next = cVar2.next;
                    cVar2.next = null;
                    return cVar2;
                }
                e().await(remainingNanos, TimeUnit.NANOSECONDS);
                return null;
            }
            long nanoTime = System.nanoTime();
            e().await(c.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
            c cVar4 = c.head;
            kotlin.jvm.internal.r.d(cVar4);
            if (cVar4.next == null && System.nanoTime() - nanoTime >= c.IDLE_TIMEOUT_NANOS) {
                return c.head;
            }
            return null;
        }

        public final Condition e() {
            return c.condition;
        }

        public final ReentrantLock f() {
            return c.lock;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncTimeout.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock f10;
            c c10;
            while (true) {
                try {
                    a aVar = c.Companion;
                    f10 = aVar.f();
                    f10.lock();
                    c10 = aVar.c();
                } catch (InterruptedException unused) {
                }
                if (c10 == c.head) {
                    c.head = null;
                    f10.unlock();
                    return;
                }
                xj.e0 e0Var = xj.e0.f54843a;
                f10.unlock();
                if (c10 != null) {
                    c10.timedOut();
                }
            }
        }
    }

    /* compiled from: AsyncTimeout.kt */
    /* renamed from: okio.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0654c implements b0 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b0 f49595b;

        C0654c(b0 b0Var) {
            this.f49595b = b0Var;
        }

        @Override // okio.b0
        /* renamed from: b */
        public c timeout() {
            return c.this;
        }

        @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            c cVar = c.this;
            b0 b0Var = this.f49595b;
            cVar.enter();
            try {
                b0Var.close();
                xj.e0 e0Var = xj.e0.f54843a;
                if (!cVar.exit()) {
                    return;
                }
                throw cVar.access$newTimeoutException(null);
            } catch (IOException e10) {
                if (!cVar.exit()) {
                    throw e10;
                }
                throw cVar.access$newTimeoutException(e10);
            } finally {
                cVar.exit();
            }
        }

        @Override // okio.b0, java.io.Flushable
        public void flush() {
            c cVar = c.this;
            b0 b0Var = this.f49595b;
            cVar.enter();
            try {
                b0Var.flush();
                xj.e0 e0Var = xj.e0.f54843a;
                if (!cVar.exit()) {
                    return;
                }
                throw cVar.access$newTimeoutException(null);
            } catch (IOException e10) {
                if (!cVar.exit()) {
                    throw e10;
                }
                throw cVar.access$newTimeoutException(e10);
            } finally {
                cVar.exit();
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f49595b + ')';
        }

        @Override // okio.b0
        public void write(e source, long j10) {
            kotlin.jvm.internal.r.g(source, "source");
            okio.b.b(source.C0(), 0L, j10);
            while (true) {
                long j11 = 0;
                if (j10 > 0) {
                    y yVar = source.f49599a;
                    kotlin.jvm.internal.r.d(yVar);
                    while (true) {
                        if (j11 >= 65536) {
                            break;
                        }
                        j11 += yVar.f49658c - yVar.f49657b;
                        if (j11 >= j10) {
                            j11 = j10;
                            break;
                        } else {
                            yVar = yVar.f49661f;
                            kotlin.jvm.internal.r.d(yVar);
                        }
                    }
                    c cVar = c.this;
                    b0 b0Var = this.f49595b;
                    cVar.enter();
                    try {
                        b0Var.write(source, j11);
                        xj.e0 e0Var = xj.e0.f54843a;
                        if (!cVar.exit()) {
                            j10 -= j11;
                        } else {
                            throw cVar.access$newTimeoutException(null);
                        }
                    } catch (IOException e10) {
                        if (!cVar.exit()) {
                            throw e10;
                        }
                        throw cVar.access$newTimeoutException(e10);
                    } finally {
                        cVar.exit();
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* compiled from: AsyncTimeout.kt */
    /* loaded from: classes5.dex */
    public static final class d implements d0 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d0 f49597b;

        d(d0 d0Var) {
            this.f49597b = d0Var;
        }

        @Override // okio.d0
        /* renamed from: b */
        public c timeout() {
            return c.this;
        }

        @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            c cVar = c.this;
            d0 d0Var = this.f49597b;
            cVar.enter();
            try {
                d0Var.close();
                xj.e0 e0Var = xj.e0.f54843a;
                if (!cVar.exit()) {
                    return;
                }
                throw cVar.access$newTimeoutException(null);
            } catch (IOException e10) {
                if (!cVar.exit()) {
                    throw e10;
                }
                throw cVar.access$newTimeoutException(e10);
            } finally {
                cVar.exit();
            }
        }

        @Override // okio.d0
        public long read(e sink, long j10) {
            kotlin.jvm.internal.r.g(sink, "sink");
            c cVar = c.this;
            d0 d0Var = this.f49597b;
            cVar.enter();
            try {
                long read = d0Var.read(sink, j10);
                if (!cVar.exit()) {
                    return read;
                }
                throw cVar.access$newTimeoutException(null);
            } catch (IOException e10) {
                if (!cVar.exit()) {
                    throw e10;
                }
                throw cVar.access$newTimeoutException(e10);
            } finally {
                cVar.exit();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f49597b + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        lock = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        kotlin.jvm.internal.r.f(newCondition, "newCondition(...)");
        condition = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long remainingNanos(long j10) {
        return this.timeoutAt - j10;
    }

    public final IOException access$newTimeoutException(IOException iOException) {
        return newTimeoutException(iOException);
    }

    public final void enter() {
        long timeoutNanos = timeoutNanos();
        boolean hasDeadline = hasDeadline();
        if (timeoutNanos != 0 || hasDeadline) {
            Companion.g(this, timeoutNanos, hasDeadline);
        }
    }

    public final boolean exit() {
        return Companion.d(this);
    }

    protected IOException newTimeoutException(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(f4.f24321f);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final b0 sink(b0 sink) {
        kotlin.jvm.internal.r.g(sink, "sink");
        return new C0654c(sink);
    }

    public final d0 source(d0 source) {
        kotlin.jvm.internal.r.g(source, "source");
        return new d(source);
    }

    public final <T> T withTimeout(jk.a<? extends T> block) {
        kotlin.jvm.internal.r.g(block, "block");
        enter();
        try {
            try {
                T invoke = block.invoke();
                kotlin.jvm.internal.p.b(1);
                if (!exit()) {
                    kotlin.jvm.internal.p.a(1);
                    return invoke;
                }
                throw access$newTimeoutException(null);
            } catch (IOException e10) {
                if (!exit()) {
                    throw e10;
                }
                throw access$newTimeoutException(e10);
            }
        } catch (Throwable th2) {
            kotlin.jvm.internal.p.b(1);
            exit();
            kotlin.jvm.internal.p.a(1);
            throw th2;
        }
    }

    protected void timedOut() {
    }
}
