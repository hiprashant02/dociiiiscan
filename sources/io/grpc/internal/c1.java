package io.grpc.internal;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ManagedChannelOrphanWrapper.java */
/* loaded from: classes5.dex */
public final class c1 extends k0 {

    /* renamed from: c  reason: collision with root package name */
    private static final ReferenceQueue<c1> f45664c = new ReferenceQueue<>();

    /* renamed from: d  reason: collision with root package name */
    private static final ConcurrentMap<a, a> f45665d = new ConcurrentHashMap();

    /* renamed from: e  reason: collision with root package name */
    private static final Logger f45666e = Logger.getLogger(c1.class.getName());

    /* renamed from: b  reason: collision with root package name */
    private final a f45667b;

    /* compiled from: ManagedChannelOrphanWrapper.java */
    /* loaded from: classes5.dex */
    static final class a extends WeakReference<c1> {

        /* renamed from: f  reason: collision with root package name */
        private static final boolean f45668f = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));

        /* renamed from: g  reason: collision with root package name */
        private static final RuntimeException f45669g = e();

        /* renamed from: a  reason: collision with root package name */
        private final ReferenceQueue<c1> f45670a;

        /* renamed from: b  reason: collision with root package name */
        private final ConcurrentMap<a, a> f45671b;

        /* renamed from: c  reason: collision with root package name */
        private final String f45672c;

        /* renamed from: d  reason: collision with root package name */
        private final Reference<RuntimeException> f45673d;

        /* renamed from: e  reason: collision with root package name */
        private final AtomicBoolean f45674e;

        a(c1 c1Var, io.grpc.n0 n0Var, ReferenceQueue<c1> referenceQueue, ConcurrentMap<a, a> concurrentMap) {
            super(c1Var, referenceQueue);
            RuntimeException runtimeException;
            this.f45674e = new AtomicBoolean();
            if (f45668f) {
                runtimeException = new RuntimeException("ManagedChannel allocation site");
            } else {
                runtimeException = f45669g;
            }
            this.f45673d = new SoftReference(runtimeException);
            this.f45672c = n0Var.toString();
            this.f45670a = referenceQueue;
            this.f45671b = concurrentMap;
            concurrentMap.put(this, this);
            b(referenceQueue);
        }

        static int b(ReferenceQueue<c1> referenceQueue) {
            int i10 = 0;
            while (true) {
                a aVar = (a) referenceQueue.poll();
                if (aVar != null) {
                    RuntimeException runtimeException = aVar.f45673d.get();
                    aVar.c();
                    if (!aVar.f45674e.get()) {
                        i10++;
                        Level level = Level.SEVERE;
                        if (c1.f45666e.isLoggable(level)) {
                            LogRecord logRecord = new LogRecord(level, "*~*~*~ Channel {0} was not shutdown properly!!! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow() and wait until awaitTermination() returns true.");
                            logRecord.setLoggerName(c1.f45666e.getName());
                            logRecord.setParameters(new Object[]{aVar.f45672c});
                            logRecord.setThrown(runtimeException);
                            c1.f45666e.log(logRecord);
                        }
                    }
                } else {
                    return i10;
                }
            }
        }

        private void c() {
            super.clear();
            this.f45671b.remove(this);
            this.f45673d.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            if (!this.f45674e.getAndSet(true)) {
                clear();
            }
        }

        private static RuntimeException e() {
            RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
            runtimeException.setStackTrace(new StackTraceElement[0]);
            return runtimeException;
        }

        @Override // java.lang.ref.Reference
        public void clear() {
            c();
            b(this.f45670a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c1(io.grpc.n0 n0Var) {
        this(n0Var, f45664c, f45665d);
    }

    @Override // io.grpc.internal.k0, io.grpc.n0
    public io.grpc.n0 l() {
        this.f45667b.d();
        return super.l();
    }

    c1(io.grpc.n0 n0Var, ReferenceQueue<c1> referenceQueue, ConcurrentMap<a, a> concurrentMap) {
        super(n0Var);
        this.f45667b = new a(this, n0Var, referenceQueue, concurrentMap);
    }
}
