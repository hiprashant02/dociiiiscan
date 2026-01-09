package kotlinx.coroutines.scheduling;

import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import sk.j0;
import xj.e0;
import xk.b0;
import xk.g0;
import zk.g;
import zk.h;
import zk.k;
import zk.m;
/* compiled from: CoroutineScheduler.kt */
/* loaded from: classes5.dex */
public final class CoroutineScheduler implements Executor, Closeable {

    /* renamed from: h  reason: collision with root package name */
    public static final a f48114h = new a(null);

    /* renamed from: i  reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f48115i = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack$volatile");

    /* renamed from: j  reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f48116j = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState$volatile");

    /* renamed from: k  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f48117k = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated$volatile");

    /* renamed from: l  reason: collision with root package name */
    public static final g0 f48118l = new g0("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* renamed from: a  reason: collision with root package name */
    public final int f48119a;

    /* renamed from: b  reason: collision with root package name */
    public final int f48120b;

    /* renamed from: c  reason: collision with root package name */
    public final long f48121c;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: d  reason: collision with root package name */
    public final String f48122d;

    /* renamed from: e  reason: collision with root package name */
    public final zk.c f48123e;

    /* renamed from: f  reason: collision with root package name */
    public final zk.c f48124f;

    /* renamed from: g  reason: collision with root package name */
    public final b0<c> f48125g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CoroutineScheduler.kt */
    /* loaded from: classes5.dex */
    public static final class WorkerState {
        private static final /* synthetic */ dk.a $ENTRIES;
        private static final /* synthetic */ WorkerState[] $VALUES;
        public static final WorkerState CPU_ACQUIRED = new WorkerState("CPU_ACQUIRED", 0);
        public static final WorkerState BLOCKING = new WorkerState("BLOCKING", 1);
        public static final WorkerState PARKING = new WorkerState("PARKING", 2);
        public static final WorkerState DORMANT = new WorkerState("DORMANT", 3);
        public static final WorkerState TERMINATED = new WorkerState("TERMINATED", 4);

        private static final /* synthetic */ WorkerState[] $values() {
            return new WorkerState[]{CPU_ACQUIRED, BLOCKING, PARKING, DORMANT, TERMINATED};
        }

        static {
            WorkerState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = dk.b.a($values);
        }

        private WorkerState(String str, int i10) {
        }

        public static dk.a<WorkerState> getEntries() {
            return $ENTRIES;
        }

        public static WorkerState valueOf(String str) {
            return (WorkerState) Enum.valueOf(WorkerState.class, str);
        }

        public static WorkerState[] values() {
            return (WorkerState[]) $VALUES.clone();
        }
    }

    /* compiled from: CoroutineScheduler.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }
    }

    /* compiled from: CoroutineScheduler.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f48126a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            try {
                iArr[WorkerState.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerState.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkerState.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkerState.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f48126a = iArr;
        }
    }

    public CoroutineScheduler(int i10, int i11, long j10, String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        this.f48119a = i10;
        this.f48120b = i11;
        this.f48121c = j10;
        this.f48122d = str;
        if (i10 >= 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i11 >= i10) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i11 <= 2097150) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    if (j10 > 0) {
                        this.f48123e = new zk.c();
                        this.f48124f = new zk.c();
                        this.f48125g = new b0<>((i10 + 1) * 2);
                        this.controlState$volatile = i10 << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
    }

    private final void a0(long j10, boolean z10) {
        if (z10 || s0() || o0(j10)) {
            return;
        }
        s0();
    }

    public static final /* synthetic */ AtomicLongFieldUpdater b() {
        return f48116j;
    }

    private final boolean c(g gVar) {
        boolean z10 = true;
        if (gVar.f56816b.b() != 1) {
            z10 = false;
        }
        if (z10) {
            return this.f48124f.a(gVar);
        }
        return this.f48123e.a(gVar);
    }

    private final int d() {
        int b10;
        boolean z10;
        synchronized (this.f48125g) {
            if (isTerminated()) {
                return -1;
            }
            long j10 = f48116j.get(this);
            int i10 = (int) (j10 & 2097151);
            boolean z11 = false;
            b10 = ok.g.b(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
            if (b10 >= this.f48119a) {
                return 0;
            }
            if (i10 >= this.f48120b) {
                return 0;
            }
            int i11 = ((int) (b().get(this) & 2097151)) + 1;
            if (i11 > 0 && this.f48125g.b(i11) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                c cVar = new c(this, i11);
                this.f48125g.c(i11, cVar);
                if (i11 == ((int) (2097151 & f48116j.incrementAndGet(this)))) {
                    z11 = true;
                }
                if (z11) {
                    int i12 = b10 + 1;
                    cVar.start();
                    return i12;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    private final g i0(c cVar, g gVar, boolean z10) {
        if (cVar == null) {
            return gVar;
        }
        if (cVar.f48130c == WorkerState.TERMINATED) {
            return gVar;
        }
        if (gVar.f56816b.b() == 0 && cVar.f48130c == WorkerState.BLOCKING) {
            return gVar;
        }
        cVar.f48134g = true;
        return cVar.f48128a.a(gVar, z10);
    }

    private final c k() {
        c cVar;
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof c) {
            cVar = (c) currentThread;
        } else {
            cVar = null;
        }
        if (cVar == null || !r.b(CoroutineScheduler.this, this)) {
            return null;
        }
        return cVar;
    }

    private final boolean o0(long j10) {
        int b10;
        b10 = ok.g.b(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0);
        if (b10 < this.f48119a) {
            int d10 = d();
            if (d10 == 1 && this.f48119a > 1) {
                d();
            }
            if (d10 > 0) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void q(CoroutineScheduler coroutineScheduler, Runnable runnable, h hVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            hVar = k.f56825g;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        coroutineScheduler.n(runnable, hVar, z10);
    }

    static /* synthetic */ boolean q0(CoroutineScheduler coroutineScheduler, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f48116j.get(coroutineScheduler);
        }
        return coroutineScheduler.o0(j10);
    }

    private final boolean s0() {
        c v10;
        do {
            v10 = v();
            if (v10 == null) {
                return false;
            }
        } while (!c.f48127i.compareAndSet(v10, -1, 0));
        LockSupport.unpark(v10);
        return true;
    }

    private final int u(c cVar) {
        Object i10 = cVar.i();
        while (i10 != f48118l) {
            if (i10 == null) {
                return 0;
            }
            c cVar2 = (c) i10;
            int h10 = cVar2.h();
            if (h10 != 0) {
                return h10;
            }
            i10 = cVar2.i();
        }
        return -1;
    }

    private final c v() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f48115i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c b10 = this.f48125g.b((int) (2097151 & j10));
            if (b10 == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int u10 = u(b10);
            if (u10 >= 0 && f48115i.compareAndSet(this, j10, u10 | j11)) {
                b10.r(f48118l);
                return b10;
            }
        }
    }

    public final void V(long j10) {
        int i10;
        g e10;
        if (!f48117k.compareAndSet(this, 0, 1)) {
            return;
        }
        c k10 = k();
        synchronized (this.f48125g) {
            i10 = (int) (b().get(this) & 2097151);
        }
        if (1 <= i10) {
            int i11 = 1;
            while (true) {
                c b10 = this.f48125g.b(i11);
                r.d(b10);
                c cVar = b10;
                if (cVar != k10) {
                    while (cVar.getState() != Thread.State.TERMINATED) {
                        LockSupport.unpark(cVar);
                        cVar.join(j10);
                    }
                    cVar.f48128a.j(this.f48124f);
                }
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        this.f48124f.b();
        this.f48123e.b();
        while (true) {
            if (k10 != null) {
                e10 = k10.g(true);
                if (e10 != null) {
                    continue;
                    y(e10);
                }
            }
            e10 = this.f48123e.e();
            if (e10 == null && (e10 = this.f48124f.e()) == null) {
                break;
            }
            y(e10);
        }
        if (k10 != null) {
            k10.u(WorkerState.TERMINATED);
        }
        f48115i.set(this, 0L);
        f48116j.set(this, 0L);
    }

    public final void c0() {
        if (s0() || q0(this, 0L, 1, null)) {
            return;
        }
        s0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        V(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        q(this, runnable, null, false, 6, null);
    }

    public final g f(Runnable runnable, h hVar) {
        long a10 = k.f56824f.a();
        if (runnable instanceof g) {
            g gVar = (g) runnable;
            gVar.f56815a = a10;
            gVar.f56816b = hVar;
            return gVar;
        }
        return new zk.j(runnable, a10, hVar);
    }

    public final boolean isTerminated() {
        if (f48117k.get(this) != 0) {
            return true;
        }
        return false;
    }

    public final void n(Runnable runnable, h hVar, boolean z10) {
        boolean z11;
        long j10;
        sk.c.a();
        g f10 = f(runnable, hVar);
        boolean z12 = false;
        if (f10.f56816b.b() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            j10 = f48116j.addAndGet(this, 2097152L);
        } else {
            j10 = 0;
        }
        c k10 = k();
        g i02 = i0(k10, f10, z10);
        if (i02 != null && !c(i02)) {
            throw new RejectedExecutionException(this.f48122d + " was terminated");
        }
        if (z10 && k10 != null) {
            z12 = true;
        }
        if (z11) {
            a0(j10, z12);
        } else if (z12) {
        } else {
            c0();
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int a10 = this.f48125g.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < a10; i15++) {
            c b10 = this.f48125g.b(i15);
            if (b10 != null) {
                int i16 = b10.f48128a.i();
                int i17 = b.f48126a[b10.f48130c.ordinal()];
                if (i17 != 1) {
                    if (i17 != 2) {
                        if (i17 != 3) {
                            if (i17 != 4) {
                                if (i17 == 5) {
                                    i14++;
                                }
                            } else {
                                i13++;
                                if (i16 > 0) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(i16);
                                    sb2.append('d');
                                    arrayList.add(sb2.toString());
                                }
                            }
                        } else {
                            i10++;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(i16);
                            sb3.append('c');
                            arrayList.add(sb3.toString());
                        }
                    } else {
                        i11++;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i16);
                        sb4.append('b');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    i12++;
                }
            }
        }
        long j10 = f48116j.get(this);
        return this.f48122d + '@' + j0.b(this) + "[Pool Size {core = " + this.f48119a + ", max = " + this.f48120b + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f48123e.c() + ", global blocking queue size = " + this.f48124f.c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f48119a - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    public final boolean w(c cVar) {
        long j10;
        int h10;
        if (cVar.i() == f48118l) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f48115i;
            do {
                j10 = atomicLongFieldUpdater.get(this);
                h10 = cVar.h();
                cVar.r(this.f48125g.b((int) (2097151 & j10)));
            } while (!f48115i.compareAndSet(this, j10, ((2097152 + j10) & (-2097152)) | h10));
            return true;
        }
        return false;
    }

    public final void x(c cVar, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f48115i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int i12 = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (i12 == i10) {
                if (i11 == 0) {
                    i12 = u(cVar);
                } else {
                    i12 = i11;
                }
            }
            if (i12 >= 0 && f48115i.compareAndSet(this, j10, j11 | i12)) {
                return;
            }
        }
    }

    public final void y(g gVar) {
        try {
            gVar.run();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* compiled from: CoroutineScheduler.kt */
    /* loaded from: classes5.dex */
    public final class c extends Thread {

        /* renamed from: i  reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f48127i = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");

        /* renamed from: a  reason: collision with root package name */
        public final m f48128a;

        /* renamed from: b  reason: collision with root package name */
        private final f0<g> f48129b;

        /* renamed from: c  reason: collision with root package name */
        public WorkerState f48130c;

        /* renamed from: d  reason: collision with root package name */
        private long f48131d;

        /* renamed from: e  reason: collision with root package name */
        private long f48132e;

        /* renamed from: f  reason: collision with root package name */
        private int f48133f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f48134g;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(CoroutineScheduler.this.getClass().getClassLoader());
            this.f48128a = new m();
            this.f48129b = new f0<>();
            this.f48130c = WorkerState.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.f48118l;
            this.f48133f = mk.c.f48945a.b();
        }

        private final void b(int i10) {
            if (i10 == 0) {
                return;
            }
            CoroutineScheduler.b().addAndGet(CoroutineScheduler.this, -2097152L);
            if (this.f48130c != WorkerState.TERMINATED) {
                this.f48130c = WorkerState.DORMANT;
            }
        }

        private final void c(int i10) {
            if (i10 != 0 && u(WorkerState.BLOCKING)) {
                CoroutineScheduler.this.c0();
            }
        }

        private final void d(g gVar) {
            int b10 = gVar.f56816b.b();
            k(b10);
            c(b10);
            CoroutineScheduler.this.y(gVar);
            b(b10);
        }

        private final g e(boolean z10) {
            boolean z11;
            g o10;
            g o11;
            if (z10) {
                if (m(CoroutineScheduler.this.f48119a * 2) == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11 && (o11 = o()) != null) {
                    return o11;
                }
                g k10 = this.f48128a.k();
                if (k10 != null) {
                    return k10;
                }
                if (!z11 && (o10 = o()) != null) {
                    return o10;
                }
            } else {
                g o12 = o();
                if (o12 != null) {
                    return o12;
                }
            }
            return v(3);
        }

        private final g f() {
            g l10 = this.f48128a.l();
            if (l10 == null) {
                g e10 = CoroutineScheduler.this.f48124f.e();
                if (e10 == null) {
                    return v(1);
                }
                return e10;
            }
            return l10;
        }

        private final void k(int i10) {
            this.f48131d = 0L;
            if (this.f48130c == WorkerState.PARKING) {
                this.f48130c = WorkerState.BLOCKING;
            }
        }

        private final boolean l() {
            if (this.nextParkedWorker != CoroutineScheduler.f48118l) {
                return true;
            }
            return false;
        }

        private final void n() {
            if (this.f48131d == 0) {
                this.f48131d = System.nanoTime() + CoroutineScheduler.this.f48121c;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.f48121c);
            if (System.nanoTime() - this.f48131d >= 0) {
                this.f48131d = 0L;
                w();
            }
        }

        private final g o() {
            if (m(2) == 0) {
                g e10 = CoroutineScheduler.this.f48123e.e();
                if (e10 != null) {
                    return e10;
                }
                return CoroutineScheduler.this.f48124f.e();
            }
            g e11 = CoroutineScheduler.this.f48124f.e();
            if (e11 != null) {
                return e11;
            }
            return CoroutineScheduler.this.f48123e.e();
        }

        private final void p() {
            loop0: while (true) {
                boolean z10 = false;
                while (!CoroutineScheduler.this.isTerminated() && this.f48130c != WorkerState.TERMINATED) {
                    g g10 = g(this.f48134g);
                    if (g10 != null) {
                        this.f48132e = 0L;
                        d(g10);
                    } else {
                        this.f48134g = false;
                        if (this.f48132e != 0) {
                            if (!z10) {
                                z10 = true;
                            } else {
                                u(WorkerState.PARKING);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f48132e);
                                this.f48132e = 0L;
                            }
                        } else {
                            t();
                        }
                    }
                }
            }
            u(WorkerState.TERMINATED);
        }

        private final boolean s() {
            boolean z10;
            if (this.f48130c == WorkerState.CPU_ACQUIRED) {
                return true;
            }
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            AtomicLongFieldUpdater b10 = CoroutineScheduler.b();
            while (true) {
                long j10 = b10.get(coroutineScheduler);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    z10 = false;
                    break;
                }
                if (CoroutineScheduler.b().compareAndSet(coroutineScheduler, j10, j10 - 4398046511104L)) {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                return false;
            }
            this.f48130c = WorkerState.CPU_ACQUIRED;
            return true;
        }

        private final void t() {
            if (!l()) {
                CoroutineScheduler.this.w(this);
                return;
            }
            f48127i.set(this, -1);
            while (l() && f48127i.get(this) == -1 && !CoroutineScheduler.this.isTerminated() && this.f48130c != WorkerState.TERMINATED) {
                u(WorkerState.PARKING);
                Thread.interrupted();
                n();
            }
        }

        private final g v(int i10) {
            int i11 = (int) (CoroutineScheduler.b().get(CoroutineScheduler.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int m10 = m(i11);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long j10 = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                m10++;
                if (m10 > i11) {
                    m10 = 1;
                }
                c b10 = coroutineScheduler.f48125g.b(m10);
                if (b10 != null && b10 != this) {
                    long r10 = b10.f48128a.r(i10, this.f48129b);
                    if (r10 == -1) {
                        f0<g> f0Var = this.f48129b;
                        g gVar = f0Var.f48048a;
                        f0Var.f48048a = null;
                        return gVar;
                    } else if (r10 > 0) {
                        j10 = Math.min(j10, r10);
                    }
                }
            }
            if (j10 == Long.MAX_VALUE) {
                j10 = 0;
            }
            this.f48132e = j10;
            return null;
        }

        private final void w() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.f48125g) {
                if (coroutineScheduler.isTerminated()) {
                    return;
                }
                if (((int) (CoroutineScheduler.b().get(coroutineScheduler) & 2097151)) <= coroutineScheduler.f48119a) {
                    return;
                }
                if (!f48127i.compareAndSet(this, -1, 1)) {
                    return;
                }
                int i10 = this.indexInArray;
                q(0);
                coroutineScheduler.x(this, i10, 0);
                int andDecrement = (int) (CoroutineScheduler.b().getAndDecrement(coroutineScheduler) & 2097151);
                if (andDecrement != i10) {
                    c b10 = coroutineScheduler.f48125g.b(andDecrement);
                    r.d(b10);
                    c cVar = b10;
                    coroutineScheduler.f48125g.c(i10, cVar);
                    cVar.q(i10);
                    coroutineScheduler.x(cVar, andDecrement, i10);
                }
                coroutineScheduler.f48125g.c(andDecrement, null);
                e0 e0Var = e0.f54843a;
                this.f48130c = WorkerState.TERMINATED;
            }
        }

        public final g g(boolean z10) {
            if (s()) {
                return e(z10);
            }
            return f();
        }

        public final int h() {
            return this.indexInArray;
        }

        public final Object i() {
            return this.nextParkedWorker;
        }

        public final int m(int i10) {
            int i11 = this.f48133f;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f48133f = i14;
            int i15 = i10 - 1;
            if ((i15 & i10) == 0) {
                return i14 & i15;
            }
            return (i14 & Integer.MAX_VALUE) % i10;
        }

        public final void q(int i10) {
            String valueOf;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(CoroutineScheduler.this.f48122d);
            sb2.append("-worker-");
            if (i10 == 0) {
                valueOf = "TERMINATED";
            } else {
                valueOf = String.valueOf(i10);
            }
            sb2.append(valueOf);
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void r(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            p();
        }

        public final boolean u(WorkerState workerState) {
            boolean z10;
            WorkerState workerState2 = this.f48130c;
            if (workerState2 == WorkerState.CPU_ACQUIRED) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                CoroutineScheduler.b().addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.f48130c = workerState;
            }
            return z10;
        }

        public c(CoroutineScheduler coroutineScheduler, int i10) {
            this();
            q(i10);
        }
    }
}
