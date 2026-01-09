package xk;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: LockFreeTaskQueue.kt */
/* loaded from: classes5.dex */
public final class t<E> {

    /* renamed from: e  reason: collision with root package name */
    public static final a f54936e = new a(null);

    /* renamed from: f  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f54937f = AtomicReferenceFieldUpdater.newUpdater(t.class, Object.class, "_next$volatile");

    /* renamed from: g  reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f54938g = AtomicLongFieldUpdater.newUpdater(t.class, "_state$volatile");

    /* renamed from: h  reason: collision with root package name */
    public static final g0 f54939h = new g0("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a  reason: collision with root package name */
    private final int f54940a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f54941b;

    /* renamed from: c  reason: collision with root package name */
    private final int f54942c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f54943d;

    /* compiled from: LockFreeTaskQueue.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final int a(long j10) {
            if ((j10 & 2305843009213693952L) != 0) {
                return 2;
            }
            return 1;
        }

        public final long b(long j10, int i10) {
            return d(j10, 1073741823L) | (i10 << 0);
        }

        public final long c(long j10, int i10) {
            return d(j10, 1152921503533105152L) | (i10 << 30);
        }

        public final long d(long j10, long j11) {
            return j10 & (~j11);
        }
    }

    /* compiled from: LockFreeTaskQueue.kt */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f54944a;

        public b(int i10) {
            this.f54944a = i10;
        }
    }

    public t(int i10, boolean z10) {
        boolean z11;
        this.f54940a = i10;
        this.f54941b = z10;
        int i11 = i10 - 1;
        this.f54942c = i11;
        this.f54943d = new AtomicReferenceArray(i10);
        if (i11 <= 1073741823) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if ((i10 & i11) == 0) {
                return;
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final t<E> b(long j10) {
        t<E> tVar = new t<>(this.f54940a * 2, this.f54941b);
        int i10 = (int) ((1073741823 & j10) >> 0);
        int i11 = (int) ((1152921503533105152L & j10) >> 30);
        while (true) {
            int i12 = this.f54942c;
            if ((i10 & i12) != (i12 & i11)) {
                Object obj = f().get(this.f54942c & i10);
                if (obj == null) {
                    obj = new b(i10);
                }
                tVar.f().set(tVar.f54942c & i10, obj);
                i10++;
            } else {
                f54938g.set(tVar, f54936e.d(j10, 1152921504606846976L));
                return tVar;
            }
        }
    }

    private final t<E> c(long j10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f54937f;
        while (true) {
            t<E> tVar = (t) atomicReferenceFieldUpdater.get(this);
            if (tVar != null) {
                return tVar;
            }
            androidx.concurrent.futures.b.a(f54937f, this, null, b(j10));
        }
    }

    private final t<E> e(int i10, E e10) {
        Object obj = f().get(this.f54942c & i10);
        if ((obj instanceof b) && ((b) obj).f54944a == i10) {
            f().set(i10 & this.f54942c, e10);
            return this;
        }
        return null;
    }

    private final /* synthetic */ AtomicReferenceArray f() {
        return this.f54943d;
    }

    private final long k() {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f54938g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            j11 = j10 | 1152921504606846976L;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j11));
        return j11;
    }

    private final t<E> n(int i10, int i11) {
        long j10;
        int i12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f54938g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            i12 = (int) ((1073741823 & j10) >> 0);
            if ((1152921504606846976L & j10) != 0) {
                return l();
            }
        } while (!f54938g.compareAndSet(this, j10, f54936e.b(j10, i11)));
        f().set(this.f54942c & i12, null);
        return null;
    }

    public final int a(E e10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f54938g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return f54936e.a(j10);
            }
            int i10 = (int) ((1073741823 & j10) >> 0);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f54942c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (!this.f54941b && f().get(i11 & i12) != null) {
                int i13 = this.f54940a;
                if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                    break;
                }
            } else if (f54938g.compareAndSet(this, j10, f54936e.c(j10, (i11 + 1) & 1073741823))) {
                f().set(i11 & i12, e10);
                t<E> tVar = this;
                while ((f54938g.get(tVar) & 1152921504606846976L) != 0 && (tVar = tVar.l().e(i11, e10)) != null) {
                }
                return 0;
            }
        }
        return 1;
    }

    public final boolean d() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f54938g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j10 | 2305843009213693952L));
        return true;
    }

    public final int g() {
        long j10 = f54938g.get(this);
        return (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j10) >> 0))) & 1073741823;
    }

    public final boolean j() {
        long j10 = f54938g.get(this);
        if (((int) ((1073741823 & j10) >> 0)) != ((int) ((j10 & 1152921503533105152L) >> 30))) {
            return false;
        }
        return true;
    }

    public final t<E> l() {
        return c(k());
    }

    public final Object m() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f54938g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j10) != 0) {
                return f54939h;
            }
            int i10 = (int) ((1073741823 & j10) >> 0);
            int i11 = this.f54942c;
            if ((((int) ((1152921503533105152L & j10) >> 30)) & i11) == (i11 & i10)) {
                return null;
            }
            Object obj = f().get(this.f54942c & i10);
            if (obj == null) {
                if (this.f54941b) {
                    return null;
                }
            } else if (obj instanceof b) {
                return null;
            } else {
                int i12 = (i10 + 1) & 1073741823;
                if (f54938g.compareAndSet(this, j10, f54936e.b(j10, i12))) {
                    f().set(this.f54942c & i10, null);
                    return obj;
                } else if (this.f54941b) {
                    t<E> tVar = this;
                    do {
                        tVar = tVar.n(i10, i12);
                    } while (tVar != null);
                    return obj;
                }
            }
        }
    }
}
