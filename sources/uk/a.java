package uk;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.k0;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import sk.n2;
import xj.e0;
import xj.p;
import xk.d0;
import xk.f0;
import xk.g0;
import xk.y;
/* compiled from: BufferedChannel.kt */
/* loaded from: classes5.dex */
public class a<E> implements uk.c<E> {

    /* renamed from: d  reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f53751d = AtomicLongFieldUpdater.newUpdater(a.class, "sendersAndCloseStatus$volatile");

    /* renamed from: e  reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f53752e = AtomicLongFieldUpdater.newUpdater(a.class, "receivers$volatile");

    /* renamed from: f  reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f53753f = AtomicLongFieldUpdater.newUpdater(a.class, "bufferEnd$volatile");

    /* renamed from: g  reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f53754g = AtomicLongFieldUpdater.newUpdater(a.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: h  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53755h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "sendSegment$volatile");

    /* renamed from: i  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53756i = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "receiveSegment$volatile");

    /* renamed from: j  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53757j = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: k  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53758k = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_closeCause$volatile");

    /* renamed from: l  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53759l = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* renamed from: a  reason: collision with root package name */
    private final int f53760a;

    /* renamed from: b  reason: collision with root package name */
    public final jk.l<E, e0> f53761b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* renamed from: c  reason: collision with root package name */
    private final jk.q<al.b<?>, Object, Object, jk.l<Throwable, e0>> f53762c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BufferedChannel.kt */
    /* renamed from: uk.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public final class C0723a implements uk.e<E>, n2 {

        /* renamed from: a  reason: collision with root package name */
        private Object f53763a;

        /* renamed from: b  reason: collision with root package name */
        private sk.n<? super Boolean> f53764b;

        public C0723a() {
            g0 g0Var;
            g0Var = uk.b.f53797p;
            this.f53763a = g0Var;
        }

        private final Object f(i<E> iVar, int i10, long j10, bk.e<? super Boolean> eVar) {
            bk.e c10;
            g0 g0Var;
            g0 g0Var2;
            Boolean a10;
            g0 g0Var3;
            g0 g0Var4;
            g0 g0Var5;
            Object f10;
            a<E> aVar = a.this;
            c10 = ck.b.c(eVar);
            sk.n b10 = sk.p.b(c10);
            try {
                this.f53764b = b10;
                Object L0 = aVar.L0(iVar, i10, j10, this);
                g0Var = uk.b.f53794m;
                if (L0 == g0Var) {
                    aVar.w0(this, iVar, i10);
                } else {
                    g0Var2 = uk.b.f53796o;
                    jk.l<Throwable, e0> lVar = null;
                    if (L0 == g0Var2) {
                        if (j10 < aVar.Y()) {
                            iVar.b();
                        }
                        i iVar2 = (i) a.j().get(aVar);
                        while (true) {
                            if (aVar.g0()) {
                                h();
                                break;
                            }
                            long andIncrement = a.k().getAndIncrement(aVar);
                            int i11 = uk.b.f53783b;
                            long j11 = andIncrement / i11;
                            int i12 = (int) (andIncrement % i11);
                            if (iVar2.f54889c != j11) {
                                i J = aVar.J(j11, iVar2);
                                if (J != null) {
                                    iVar2 = J;
                                }
                            }
                            Object L02 = aVar.L0(iVar2, i12, andIncrement, this);
                            g0Var3 = uk.b.f53794m;
                            if (L02 == g0Var3) {
                                aVar.w0(this, iVar2, i12);
                                break;
                            }
                            g0Var4 = uk.b.f53796o;
                            if (L02 != g0Var4) {
                                g0Var5 = uk.b.f53795n;
                                if (L02 != g0Var5) {
                                    iVar2.b();
                                    this.f53763a = L02;
                                    this.f53764b = null;
                                    a10 = kotlin.coroutines.jvm.internal.b.a(true);
                                    jk.l<E, e0> lVar2 = aVar.f53761b;
                                    if (lVar2 != null) {
                                        lVar = y.a(lVar2, L02, b10.getContext());
                                    }
                                } else {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                            } else if (andIncrement < aVar.Y()) {
                                iVar2.b();
                            }
                        }
                    } else {
                        iVar.b();
                        this.f53763a = L0;
                        this.f53764b = null;
                        a10 = kotlin.coroutines.jvm.internal.b.a(true);
                        jk.l<E, e0> lVar3 = aVar.f53761b;
                        if (lVar3 != null) {
                            lVar = y.a(lVar3, L0, b10.getContext());
                        }
                    }
                    b10.N(a10, lVar);
                }
                Object v10 = b10.v();
                f10 = ck.c.f();
                if (v10 == f10) {
                    kotlin.coroutines.jvm.internal.h.c(eVar);
                }
                return v10;
            } catch (Throwable th2) {
                b10.L();
                throw th2;
            }
        }

        private final boolean g() {
            this.f53763a = uk.b.z();
            Throwable O = a.this.O();
            if (O == null) {
                return false;
            }
            throw f0.a(O);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            sk.n<? super Boolean> nVar = this.f53764b;
            kotlin.jvm.internal.r.d(nVar);
            this.f53764b = null;
            this.f53763a = uk.b.z();
            Throwable O = a.this.O();
            if (O == null) {
                p.a aVar = xj.p.f54856b;
                nVar.resumeWith(xj.p.b(Boolean.FALSE));
                return;
            }
            p.a aVar2 = xj.p.f54856b;
            nVar.resumeWith(xj.p.b(xj.q.a(O)));
        }

        @Override // sk.n2
        public void a(d0<?> d0Var, int i10) {
            sk.n<? super Boolean> nVar = this.f53764b;
            if (nVar != null) {
                nVar.a(d0Var, i10);
            }
        }

        @Override // uk.e
        public Object b(bk.e<? super Boolean> eVar) {
            i<E> iVar;
            g0 g0Var;
            g0 g0Var2;
            g0 g0Var3;
            a<E> aVar = a.this;
            i<E> iVar2 = (i) a.j().get(aVar);
            while (!aVar.g0()) {
                long andIncrement = a.k().getAndIncrement(aVar);
                int i10 = uk.b.f53783b;
                long j10 = andIncrement / i10;
                int i11 = (int) (andIncrement % i10);
                if (iVar2.f54889c != j10) {
                    i<E> J = aVar.J(j10, iVar2);
                    if (J == null) {
                        continue;
                    } else {
                        iVar = J;
                    }
                } else {
                    iVar = iVar2;
                }
                Object L0 = aVar.L0(iVar, i11, andIncrement, null);
                g0Var = uk.b.f53794m;
                if (L0 != g0Var) {
                    g0Var2 = uk.b.f53796o;
                    if (L0 != g0Var2) {
                        g0Var3 = uk.b.f53795n;
                        if (L0 == g0Var3) {
                            return f(iVar, i11, andIncrement, eVar);
                        }
                        iVar.b();
                        this.f53763a = L0;
                        return kotlin.coroutines.jvm.internal.b.a(true);
                    }
                    if (andIncrement < aVar.Y()) {
                        iVar.b();
                    }
                    iVar2 = iVar;
                } else {
                    throw new IllegalStateException("unreachable".toString());
                }
            }
            return kotlin.coroutines.jvm.internal.b.a(g());
        }

        public final boolean i(E e10) {
            boolean B;
            sk.n<? super Boolean> nVar = this.f53764b;
            kotlin.jvm.internal.r.d(nVar);
            jk.l<Throwable, e0> lVar = null;
            this.f53764b = null;
            this.f53763a = e10;
            Boolean bool = Boolean.TRUE;
            jk.l<E, e0> lVar2 = a.this.f53761b;
            if (lVar2 != null) {
                lVar = y.a(lVar2, e10, nVar.getContext());
            }
            B = uk.b.B(nVar, bool, lVar);
            return B;
        }

        public final void j() {
            sk.n<? super Boolean> nVar = this.f53764b;
            kotlin.jvm.internal.r.d(nVar);
            this.f53764b = null;
            this.f53763a = uk.b.z();
            Throwable O = a.this.O();
            if (O == null) {
                p.a aVar = xj.p.f54856b;
                nVar.resumeWith(xj.p.b(Boolean.FALSE));
                return;
            }
            p.a aVar2 = xj.p.f54856b;
            nVar.resumeWith(xj.p.b(xj.q.a(O)));
        }

        @Override // uk.e
        public E next() {
            g0 g0Var;
            boolean z10;
            g0 g0Var2;
            E e10 = (E) this.f53763a;
            g0Var = uk.b.f53797p;
            if (e10 != g0Var) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                g0Var2 = uk.b.f53797p;
                this.f53763a = g0Var2;
                if (e10 != uk.b.z()) {
                    return e10;
                }
                throw f0.a(a.this.R());
            }
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BufferedChannel.kt */
    /* loaded from: classes5.dex */
    public static final class b implements n2 {

        /* renamed from: a  reason: collision with root package name */
        private final sk.m<Boolean> f53766a;

        /* renamed from: b  reason: collision with root package name */
        private final /* synthetic */ sk.n<Boolean> f53767b;

        @Override // sk.n2
        public void a(d0<?> d0Var, int i10) {
            this.f53767b.a(d0Var, i10);
        }

        public final sk.m<Boolean> b() {
            return this.f53766a;
        }
    }

    /* compiled from: BufferedChannel.kt */
    /* loaded from: classes5.dex */
    static final class c extends kotlin.jvm.internal.s implements jk.q<al.b<?>, Object, Object, jk.l<? super Throwable, ? extends e0>> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ a<E> f53768e;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BufferedChannel.kt */
        /* renamed from: uk.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0724a extends kotlin.jvm.internal.s implements jk.l<Throwable, e0> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Object f53769e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ a<E> f53770f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ al.b<?> f53771g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0724a(Object obj, a<E> aVar, al.b<?> bVar) {
                super(1);
                this.f53769e = obj;
                this.f53770f = aVar;
                this.f53771g = bVar;
            }

            public final void b(Throwable th2) {
                if (this.f53769e != uk.b.z()) {
                    y.b(this.f53770f.f53761b, this.f53769e, this.f53771g.getContext());
                }
            }

            @Override // jk.l
            public /* bridge */ /* synthetic */ e0 invoke(Throwable th2) {
                b(th2);
                return e0.f54843a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a<E> aVar) {
            super(3);
            this.f53768e = aVar;
        }

        @Override // jk.q
        /* renamed from: a */
        public final jk.l<Throwable, e0> invoke(al.b<?> bVar, Object obj, Object obj2) {
            return new C0724a(obj2, this.f53768e, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BufferedChannel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {739}, m = "receiveCatching-JP2dKIU$suspendImpl")
    /* loaded from: classes5.dex */
    public static final class d<E> extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f53772f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ a<E> f53773g;

        /* renamed from: h  reason: collision with root package name */
        int f53774h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(a<E> aVar, bk.e<? super d> eVar) {
            super(eVar);
            this.f53773g = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            this.f53772f = obj;
            this.f53774h |= Integer.MIN_VALUE;
            Object y02 = a.y0(this.f53773g, this);
            f10 = ck.c.f();
            if (y02 == f10) {
                return y02;
            }
            return g.b(y02);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BufferedChannel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {3064}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
    /* loaded from: classes5.dex */
    public static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: f  reason: collision with root package name */
        Object f53775f;

        /* renamed from: g  reason: collision with root package name */
        Object f53776g;

        /* renamed from: h  reason: collision with root package name */
        int f53777h;

        /* renamed from: i  reason: collision with root package name */
        long f53778i;

        /* renamed from: j  reason: collision with root package name */
        /* synthetic */ Object f53779j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ a<E> f53780k;

        /* renamed from: l  reason: collision with root package name */
        int f53781l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(a<E> aVar, bk.e<? super e> eVar) {
            super(eVar);
            this.f53780k = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            this.f53779j = obj;
            this.f53781l |= Integer.MIN_VALUE;
            Object z02 = this.f53780k.z0(null, 0, 0L, this);
            f10 = ck.c.f();
            if (z02 == f10) {
                return z02;
            }
            return g.b(z02);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(int i10, jk.l<? super E, e0> lVar) {
        boolean z10;
        long A;
        c cVar;
        g0 g0Var;
        this.f53760a = i10;
        this.f53761b = lVar;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            A = uk.b.A(i10);
            this.bufferEnd$volatile = A;
            this.completedExpandBuffersAndPauseFlag$volatile = M();
            i iVar = new i(0L, null, this, 3);
            this.sendSegment$volatile = iVar;
            this.receiveSegment$volatile = iVar;
            if (k0()) {
                iVar = uk.b.f53782a;
                kotlin.jvm.internal.r.e(iVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
            }
            this.bufferEndSegment$volatile = iVar;
            if (lVar != 0) {
                cVar = new c(this);
            } else {
                cVar = null;
            }
            this.f53762c = cVar;
            g0Var = uk.b.f53800s;
            this._closeCause$volatile = g0Var;
            return;
        }
        throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
    }

    private final void A(i<E> iVar, long j10) {
        g0 g0Var;
        Object b10 = xk.m.b(null, 1, null);
        loop0: while (iVar != null) {
            for (int i10 = uk.b.f53783b - 1; -1 < i10; i10--) {
                if ((iVar.f54889c * uk.b.f53783b) + i10 < j10) {
                    break loop0;
                }
                while (true) {
                    Object A = iVar.A(i10);
                    if (A != null) {
                        g0Var = uk.b.f53786e;
                        if (A != g0Var) {
                            if (A instanceof s) {
                                if (iVar.u(i10, A, uk.b.z())) {
                                    b10 = xk.m.c(b10, ((s) A).f53819a);
                                    iVar.B(i10, true);
                                    break;
                                }
                            } else if (!(A instanceof n2)) {
                                break;
                            } else if (iVar.u(i10, A, uk.b.z())) {
                                b10 = xk.m.c(b10, A);
                                iVar.B(i10, true);
                                break;
                            }
                        }
                    }
                    if (iVar.u(i10, A, uk.b.z())) {
                        iVar.s();
                        break;
                    }
                }
            }
            iVar = (i) iVar.g();
        }
        if (b10 != null) {
            if (!(b10 instanceof ArrayList)) {
                B0((n2) b10);
                return;
            }
            kotlin.jvm.internal.r.e(b10, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList arrayList = (ArrayList) b10;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                B0((n2) arrayList.get(size));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b3, code lost:
        r12 = (uk.i) r12.g();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void A0(uk.i<E> r12) {
        /*
            r11 = this;
            jk.l<E, xj.e0> r0 = r11.f53761b
            r1 = 0
            r2 = 1
            java.lang.Object r3 = xk.m.b(r1, r2, r1)
        L8:
            int r4 = uk.b.f53783b
            int r4 = r4 - r2
        Lb:
            r5 = -1
            if (r5 >= r4) goto Lb3
            long r6 = r12.f54889c
            int r8 = uk.b.f53783b
            long r8 = (long) r8
            long r6 = r6 * r8
            long r8 = (long) r4
            long r6 = r6 + r8
        L16:
            java.lang.Object r8 = r12.A(r4)
            xk.g0 r9 = uk.b.f()
            if (r8 == r9) goto Lbb
            xk.g0 r9 = uk.b.f53785d
            if (r8 != r9) goto L48
            long r9 = r11.U()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            xk.g0 r9 = uk.b.z()
            boolean r8 = r12.u(r4, r8, r9)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L40
            java.lang.Object r5 = r12.z(r4)
            kotlinx.coroutines.internal.UndeliveredElementException r1 = xk.y.c(r0, r5, r1)
        L40:
            r12.v(r4)
            r12.s()
            goto Laf
        L48:
            xk.g0 r9 = uk.b.k()
            if (r8 == r9) goto La2
            if (r8 != 0) goto L51
            goto La2
        L51:
            boolean r9 = r8 instanceof sk.n2
            if (r9 != 0) goto L6e
            boolean r9 = r8 instanceof uk.s
            if (r9 == 0) goto L5a
            goto L6e
        L5a:
            xk.g0 r9 = uk.b.p()
            if (r8 == r9) goto Lbb
            xk.g0 r9 = uk.b.q()
            if (r8 != r9) goto L67
            goto Lbb
        L67:
            xk.g0 r9 = uk.b.p()
            if (r8 == r9) goto L16
            goto Laf
        L6e:
            long r9 = r11.U()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            boolean r9 = r8 instanceof uk.s
            if (r9 == 0) goto L80
            r9 = r8
            uk.s r9 = (uk.s) r9
            sk.n2 r9 = r9.f53819a
            goto L83
        L80:
            r9 = r8
            sk.n2 r9 = (sk.n2) r9
        L83:
            xk.g0 r10 = uk.b.z()
            boolean r8 = r12.u(r4, r8, r10)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L97
            java.lang.Object r5 = r12.z(r4)
            kotlinx.coroutines.internal.UndeliveredElementException r1 = xk.y.c(r0, r5, r1)
        L97:
            java.lang.Object r3 = xk.m.c(r3, r9)
            r12.v(r4)
            r12.s()
            goto Laf
        La2:
            xk.g0 r9 = uk.b.z()
            boolean r8 = r12.u(r4, r8, r9)
            if (r8 == 0) goto L16
            r12.s()
        Laf:
            int r4 = r4 + (-1)
            goto Lb
        Lb3:
            xk.e r12 = r12.g()
            uk.i r12 = (uk.i) r12
            if (r12 != 0) goto L8
        Lbb:
            if (r3 == 0) goto Le1
            boolean r12 = r3 instanceof java.util.ArrayList
            if (r12 != 0) goto Lc7
            sk.n2 r3 = (sk.n2) r3
            r11.C0(r3)
            goto Le1
        Lc7:
            java.lang.String r12 = "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }"
            kotlin.jvm.internal.r.e(r3, r12)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r12 = r3.size()
            int r12 = r12 - r2
        Ld3:
            if (r5 >= r12) goto Le1
            java.lang.Object r0 = r3.get(r12)
            sk.n2 r0 = (sk.n2) r0
            r11.C0(r0)
            int r12 = r12 + (-1)
            goto Ld3
        Le1:
            if (r1 != 0) goto Le4
            return
        Le4:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.a.A0(uk.i):void");
    }

    private final i<E> B() {
        i iVar = f53757j.get(this);
        i iVar2 = (i) f53755h.get(this);
        if (iVar2.f54889c > ((i) iVar).f54889c) {
            iVar = iVar2;
        }
        i iVar3 = (i) f53756i.get(this);
        if (iVar3.f54889c > ((i) iVar).f54889c) {
            iVar = iVar3;
        }
        return (i) xk.d.b((xk.e) iVar);
    }

    private final void B0(n2 n2Var) {
        D0(n2Var, true);
    }

    private final void C0(n2 n2Var) {
        D0(n2Var, false);
    }

    private final void D(long j10) {
        A0(E(j10));
    }

    private final void D0(n2 n2Var, boolean z10) {
        Throwable V;
        if (n2Var instanceof b) {
            sk.m<Boolean> b10 = ((b) n2Var).b();
            p.a aVar = xj.p.f54856b;
            b10.resumeWith(xj.p.b(Boolean.FALSE));
        } else if (n2Var instanceof sk.m) {
            bk.e eVar = (bk.e) n2Var;
            p.a aVar2 = xj.p.f54856b;
            if (z10) {
                V = R();
            } else {
                V = V();
            }
            eVar.resumeWith(xj.p.b(xj.q.a(V)));
        } else if (n2Var instanceof p) {
            sk.n<g<? extends E>> nVar = ((p) n2Var).f53818a;
            p.a aVar3 = xj.p.f54856b;
            nVar.resumeWith(xj.p.b(g.b(g.f53805b.a(O()))));
        } else if (n2Var instanceof C0723a) {
            ((C0723a) n2Var).j();
        } else if (n2Var instanceof al.b) {
            ((al.b) n2Var).b(this, uk.b.z());
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + n2Var).toString());
        }
    }

    private final i<E> E(long j10) {
        i<E> B = B();
        if (j0()) {
            long l02 = l0(B);
            if (l02 != -1) {
                G(l02);
            }
        }
        A(B, j10);
        return B;
    }

    static /* synthetic */ <E> Object E0(a<E> aVar, E e10, bk.e<? super e0> eVar) {
        i<E> iVar;
        Object f10;
        Object f11;
        Object f12;
        Object f13;
        i<E> iVar2 = (i) l().get(aVar);
        while (true) {
            long andIncrement = m().getAndIncrement(aVar);
            long j10 = andIncrement & 1152921504606846975L;
            boolean i02 = aVar.i0(andIncrement);
            int i10 = uk.b.f53783b;
            long j11 = j10 / i10;
            int i11 = (int) (j10 % i10);
            if (iVar2.f54889c != j11) {
                i<E> K = aVar.K(j11, iVar2);
                if (K == null) {
                    if (i02) {
                        Object s02 = aVar.s0(e10, eVar);
                        f13 = ck.c.f();
                        if (s02 == f13) {
                            return s02;
                        }
                    }
                } else {
                    iVar = K;
                }
            } else {
                iVar = iVar2;
            }
            int N0 = aVar.N0(iVar, i11, e10, j10, null, i02);
            if (N0 != 0) {
                if (N0 == 1) {
                    break;
                } else if (N0 != 2) {
                    if (N0 != 3) {
                        if (N0 != 4) {
                            if (N0 == 5) {
                                iVar.b();
                            }
                            iVar2 = iVar;
                        } else {
                            if (j10 < aVar.U()) {
                                iVar.b();
                            }
                            Object s03 = aVar.s0(e10, eVar);
                            f12 = ck.c.f();
                            if (s03 == f12) {
                                return s03;
                            }
                        }
                    } else {
                        Object F0 = aVar.F0(iVar, i11, e10, j10, eVar);
                        f11 = ck.c.f();
                        if (F0 == f11) {
                            return F0;
                        }
                    }
                } else if (i02) {
                    iVar.s();
                    Object s04 = aVar.s0(e10, eVar);
                    f10 = ck.c.f();
                    if (s04 == f10) {
                        return s04;
                    }
                }
            } else {
                iVar.b();
                break;
            }
        }
        return e0.f54843a;
    }

    private final void F() {
        z();
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0122 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object F0(uk.i<E> r21, int r22, E r23, long r24, bk.e<? super xj.e0> r26) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.a.F0(uk.i, int, java.lang.Object, long, bk.e):java.lang.Object");
    }

    private final boolean G0(long j10) {
        if (i0(j10)) {
            return false;
        }
        return !x(j10 & 1152921504606846975L);
    }

    private final void H() {
        if (k0()) {
            return;
        }
        i<E> iVar = (i) f53757j.get(this);
        while (true) {
            long andIncrement = f53753f.getAndIncrement(this);
            int i10 = uk.b.f53783b;
            long j10 = andIncrement / i10;
            if (Y() <= andIncrement) {
                if (iVar.f54889c < j10 && iVar.e() != 0) {
                    p0(j10, iVar);
                }
                c0(this, 0L, 1, null);
                return;
            }
            if (iVar.f54889c != j10) {
                i<E> I = I(j10, iVar, andIncrement);
                if (I == null) {
                    continue;
                } else {
                    iVar = I;
                }
            }
            if (J0(iVar, (int) (andIncrement % i10), andIncrement)) {
                c0(this, 0L, 1, null);
                return;
            }
            c0(this, 0L, 1, null);
        }
    }

    private final boolean H0(Object obj, E e10) {
        boolean B;
        boolean B2;
        if (obj instanceof al.b) {
            return ((al.b) obj).b(this, e10);
        }
        jk.l<Throwable, e0> lVar = null;
        if (obj instanceof p) {
            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            p pVar = (p) obj;
            sk.n<g<? extends E>> nVar = pVar.f53818a;
            g b10 = g.b(g.f53805b.c(e10));
            jk.l<E, e0> lVar2 = this.f53761b;
            if (lVar2 != null) {
                lVar = y.a(lVar2, e10, pVar.f53818a.getContext());
            }
            B2 = uk.b.B(nVar, b10, lVar);
            return B2;
        } else if (obj instanceof C0723a) {
            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((C0723a) obj).i(e10);
        } else if (obj instanceof sk.m) {
            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            sk.m mVar = (sk.m) obj;
            jk.l<E, e0> lVar3 = this.f53761b;
            if (lVar3 != null) {
                lVar = y.a(lVar3, e10, mVar.getContext());
            }
            B = uk.b.B(mVar, e10, lVar);
            return B;
        } else {
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
    }

    private final i<E> I(long j10, i<E> iVar, long j11) {
        Object c10;
        boolean z10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53757j;
        jk.p pVar = (jk.p) uk.b.y();
        do {
            c10 = xk.d.c(iVar, j10, pVar);
            if (xk.e0.c(c10)) {
                break;
            }
            d0 b10 = xk.e0.b(c10);
            while (true) {
                d0 d0Var = (d0) atomicReferenceFieldUpdater.get(this);
                if (d0Var.f54889c >= b10.f54889c) {
                    break;
                } else if (!b10.t()) {
                    z10 = false;
                    continue;
                    break;
                } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, d0Var, b10)) {
                    if (d0Var.o()) {
                        d0Var.m();
                    }
                } else if (b10.o()) {
                    b10.m();
                }
            }
            z10 = true;
            continue;
        } while (!z10);
        if (xk.e0.c(c10)) {
            F();
            p0(j10, iVar);
            c0(this, 0L, 1, null);
            return null;
        }
        i<E> iVar2 = (i) xk.e0.b(c10);
        if (iVar2.f54889c > j10) {
            long j12 = iVar2.f54889c;
            int i10 = uk.b.f53783b;
            if (f53753f.compareAndSet(this, j11 + 1, j12 * i10)) {
                b0((iVar2.f54889c * i10) - j11);
                return null;
            }
            c0(this, 0L, 1, null);
            return null;
        }
        return iVar2;
    }

    private final boolean I0(Object obj, i<E> iVar, int i10) {
        if (obj instanceof sk.m) {
            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return uk.b.C((sk.m) obj, e0.f54843a, null, 2, null);
        } else if (obj instanceof al.b) {
            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            TrySelectDetailedResult i11 = ((al.a) obj).i(this, e0.f54843a);
            if (i11 == TrySelectDetailedResult.REREGISTER) {
                iVar.v(i10);
            }
            if (i11 == TrySelectDetailedResult.SUCCESSFUL) {
                return true;
            }
            return false;
        } else if (obj instanceof b) {
            return uk.b.C(((b) obj).b(), Boolean.TRUE, null, 2, null);
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i<E> J(long j10, i<E> iVar) {
        Object c10;
        boolean z10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53756i;
        jk.p pVar = (jk.p) uk.b.y();
        do {
            c10 = xk.d.c(iVar, j10, pVar);
            if (xk.e0.c(c10)) {
                break;
            }
            d0 b10 = xk.e0.b(c10);
            while (true) {
                d0 d0Var = (d0) atomicReferenceFieldUpdater.get(this);
                z10 = true;
                if (d0Var.f54889c < b10.f54889c) {
                    if (!b10.t()) {
                        z10 = false;
                        continue;
                        break;
                    } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, d0Var, b10)) {
                        if (d0Var.o()) {
                            d0Var.m();
                            continue;
                        } else {
                            continue;
                        }
                    } else if (b10.o()) {
                        b10.m();
                    }
                }
            }
        } while (!z10);
        if (xk.e0.c(c10)) {
            F();
            if (iVar.f54889c * uk.b.f53783b >= Y()) {
                return null;
            }
            iVar.b();
            return null;
        }
        i<E> iVar2 = (i) xk.e0.b(c10);
        if (!k0() && j10 <= M() / uk.b.f53783b) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f53757j;
            while (true) {
                d0 d0Var2 = (d0) atomicReferenceFieldUpdater2.get(this);
                if (d0Var2.f54889c >= iVar2.f54889c || !iVar2.t()) {
                    break;
                } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, d0Var2, iVar2)) {
                    if (d0Var2.o()) {
                        d0Var2.m();
                    }
                } else if (iVar2.o()) {
                    iVar2.m();
                }
            }
        }
        long j11 = iVar2.f54889c;
        if (j11 > j10) {
            int i10 = uk.b.f53783b;
            P0(j11 * i10);
            if (iVar2.f54889c * i10 >= Y()) {
                return null;
            }
            iVar2.b();
            return null;
        }
        return iVar2;
    }

    private final boolean J0(i<E> iVar, int i10, long j10) {
        g0 g0Var;
        g0 g0Var2;
        Object A = iVar.A(i10);
        if ((A instanceof n2) && j10 >= f53752e.get(this)) {
            g0Var = uk.b.f53788g;
            if (iVar.u(i10, A, g0Var)) {
                if (!I0(A, iVar, i10)) {
                    g0Var2 = uk.b.f53791j;
                    iVar.E(i10, g0Var2);
                    iVar.B(i10, false);
                    return false;
                }
                iVar.E(i10, uk.b.f53785d);
                return true;
            }
        }
        return K0(iVar, i10, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i<E> K(long j10, i<E> iVar) {
        Object c10;
        boolean z10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53755h;
        jk.p pVar = (jk.p) uk.b.y();
        do {
            c10 = xk.d.c(iVar, j10, pVar);
            if (xk.e0.c(c10)) {
                break;
            }
            d0 b10 = xk.e0.b(c10);
            while (true) {
                d0 d0Var = (d0) atomicReferenceFieldUpdater.get(this);
                z10 = true;
                if (d0Var.f54889c < b10.f54889c) {
                    if (!b10.t()) {
                        z10 = false;
                        continue;
                        break;
                    } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, d0Var, b10)) {
                        if (d0Var.o()) {
                            d0Var.m();
                            continue;
                        } else {
                            continue;
                        }
                    } else if (b10.o()) {
                        b10.m();
                    }
                }
            }
        } while (!z10);
        if (xk.e0.c(c10)) {
            F();
            if (iVar.f54889c * uk.b.f53783b >= U()) {
                return null;
            }
            iVar.b();
            return null;
        }
        i<E> iVar2 = (i) xk.e0.b(c10);
        long j11 = iVar2.f54889c;
        if (j11 > j10) {
            int i10 = uk.b.f53783b;
            Q0(j11 * i10);
            if (iVar2.f54889c * i10 >= U()) {
                return null;
            }
            iVar2.b();
            return null;
        }
        return iVar2;
    }

    private final boolean K0(i<E> iVar, int i10, long j10) {
        g0 g0Var;
        g0 g0Var2;
        g0 g0Var3;
        g0 g0Var4;
        g0 g0Var5;
        g0 g0Var6;
        g0 g0Var7;
        g0 g0Var8;
        while (true) {
            Object A = iVar.A(i10);
            if (!(A instanceof n2)) {
                g0Var3 = uk.b.f53791j;
                if (A == g0Var3) {
                    return false;
                }
                if (A == null) {
                    g0Var4 = uk.b.f53786e;
                    if (iVar.u(i10, A, g0Var4)) {
                        return true;
                    }
                } else if (A != uk.b.f53785d) {
                    g0Var5 = uk.b.f53789h;
                    if (A == g0Var5) {
                        break;
                    }
                    g0Var6 = uk.b.f53790i;
                    if (A == g0Var6) {
                        break;
                    }
                    g0Var7 = uk.b.f53792k;
                    if (A != g0Var7 && A != uk.b.z()) {
                        g0Var8 = uk.b.f53787f;
                        if (A != g0Var8) {
                            throw new IllegalStateException(("Unexpected cell state: " + A).toString());
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            } else if (j10 >= f53752e.get(this)) {
                g0Var = uk.b.f53788g;
                if (iVar.u(i10, A, g0Var)) {
                    if (!I0(A, iVar, i10)) {
                        g0Var2 = uk.b.f53791j;
                        iVar.E(i10, g0Var2);
                        iVar.B(i10, false);
                        return false;
                    }
                    iVar.E(i10, uk.b.f53785d);
                    return true;
                }
            } else if (iVar.u(i10, A, new s((n2) A))) {
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object L0(i<E> iVar, int i10, long j10, Object obj) {
        g0 g0Var;
        g0 g0Var2;
        g0 g0Var3;
        Object A = iVar.A(i10);
        if (A == null) {
            if (j10 >= (f53751d.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    g0Var3 = uk.b.f53795n;
                    return g0Var3;
                } else if (iVar.u(i10, A, obj)) {
                    H();
                    g0Var2 = uk.b.f53794m;
                    return g0Var2;
                }
            }
        } else if (A == uk.b.f53785d) {
            g0Var = uk.b.f53790i;
            if (iVar.u(i10, A, g0Var)) {
                H();
                return iVar.C(i10);
            }
        }
        return M0(iVar, i10, j10, obj);
    }

    private final long M() {
        return f53753f.get(this);
    }

    private final Object M0(i<E> iVar, int i10, long j10, Object obj) {
        g0 g0Var;
        g0 g0Var2;
        g0 g0Var3;
        g0 g0Var4;
        g0 g0Var5;
        g0 g0Var6;
        g0 g0Var7;
        g0 g0Var8;
        g0 g0Var9;
        g0 g0Var10;
        g0 g0Var11;
        g0 g0Var12;
        g0 g0Var13;
        g0 g0Var14;
        g0 g0Var15;
        g0 g0Var16;
        while (true) {
            Object A = iVar.A(i10);
            if (A != null) {
                g0Var5 = uk.b.f53786e;
                if (A != g0Var5) {
                    if (A == uk.b.f53785d) {
                        g0Var6 = uk.b.f53790i;
                        if (iVar.u(i10, A, g0Var6)) {
                            H();
                            return iVar.C(i10);
                        }
                    } else {
                        g0Var7 = uk.b.f53791j;
                        if (A == g0Var7) {
                            g0Var8 = uk.b.f53796o;
                            return g0Var8;
                        }
                        g0Var9 = uk.b.f53789h;
                        if (A == g0Var9) {
                            g0Var10 = uk.b.f53796o;
                            return g0Var10;
                        } else if (A != uk.b.z()) {
                            g0Var12 = uk.b.f53788g;
                            if (A != g0Var12) {
                                g0Var13 = uk.b.f53787f;
                                if (iVar.u(i10, A, g0Var13)) {
                                    boolean z10 = A instanceof s;
                                    if (z10) {
                                        A = ((s) A).f53819a;
                                    }
                                    if (I0(A, iVar, i10)) {
                                        g0Var16 = uk.b.f53790i;
                                        iVar.E(i10, g0Var16);
                                        H();
                                        return iVar.C(i10);
                                    }
                                    g0Var14 = uk.b.f53791j;
                                    iVar.E(i10, g0Var14);
                                    iVar.B(i10, false);
                                    if (z10) {
                                        H();
                                    }
                                    g0Var15 = uk.b.f53796o;
                                    return g0Var15;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            H();
                            g0Var11 = uk.b.f53796o;
                            return g0Var11;
                        }
                    }
                }
            }
            if (j10 < (f53751d.get(this) & 1152921504606846975L)) {
                g0Var = uk.b.f53789h;
                if (iVar.u(i10, A, g0Var)) {
                    H();
                    g0Var2 = uk.b.f53796o;
                    return g0Var2;
                }
            } else if (obj == null) {
                g0Var3 = uk.b.f53795n;
                return g0Var3;
            } else if (iVar.u(i10, A, obj)) {
                H();
                g0Var4 = uk.b.f53794m;
                return g0Var4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int N0(i<E> iVar, int i10, E e10, long j10, Object obj, boolean z10) {
        g0 g0Var;
        g0 g0Var2;
        g0 g0Var3;
        iVar.F(i10, e10);
        if (z10) {
            return O0(iVar, i10, e10, j10, obj, z10);
        }
        Object A = iVar.A(i10);
        if (A == null) {
            if (x(j10)) {
                if (iVar.u(i10, null, uk.b.f53785d)) {
                    return 1;
                }
            } else if (obj == null) {
                return 3;
            } else {
                if (iVar.u(i10, null, obj)) {
                    return 2;
                }
            }
        } else if (A instanceof n2) {
            iVar.v(i10);
            if (H0(A, e10)) {
                g0Var3 = uk.b.f53790i;
                iVar.E(i10, g0Var3);
                u0();
                return 0;
            }
            g0Var = uk.b.f53792k;
            Object w10 = iVar.w(i10, g0Var);
            g0Var2 = uk.b.f53792k;
            if (w10 != g0Var2) {
                iVar.B(i10, true);
            }
            return 5;
        }
        return O0(iVar, i10, e10, j10, obj, z10);
    }

    private final int O0(i<E> iVar, int i10, E e10, long j10, Object obj, boolean z10) {
        g0 g0Var;
        g0 g0Var2;
        g0 g0Var3;
        g0 g0Var4;
        g0 g0Var5;
        g0 g0Var6;
        g0 g0Var7;
        while (true) {
            Object A = iVar.A(i10);
            if (A != null) {
                g0Var2 = uk.b.f53786e;
                if (A != g0Var2) {
                    g0Var3 = uk.b.f53792k;
                    if (A != g0Var3) {
                        g0Var4 = uk.b.f53789h;
                        if (A == g0Var4) {
                            iVar.v(i10);
                            return 5;
                        } else if (A == uk.b.z()) {
                            iVar.v(i10);
                            F();
                            return 4;
                        } else {
                            iVar.v(i10);
                            if (A instanceof s) {
                                A = ((s) A).f53819a;
                            }
                            if (H0(A, e10)) {
                                g0Var7 = uk.b.f53790i;
                                iVar.E(i10, g0Var7);
                                u0();
                                return 0;
                            }
                            g0Var5 = uk.b.f53792k;
                            Object w10 = iVar.w(i10, g0Var5);
                            g0Var6 = uk.b.f53792k;
                            if (w10 != g0Var6) {
                                iVar.B(i10, true);
                            }
                            return 5;
                        }
                    }
                    iVar.v(i10);
                    return 5;
                } else if (iVar.u(i10, A, uk.b.f53785d)) {
                    return 1;
                }
            } else if (x(j10) && !z10) {
                if (iVar.u(i10, null, uk.b.f53785d)) {
                    return 1;
                }
            } else if (z10) {
                g0Var = uk.b.f53791j;
                if (iVar.u(i10, null, g0Var)) {
                    iVar.B(i10, false);
                    return 4;
                }
            } else if (obj == null) {
                return 3;
            } else {
                if (iVar.u(i10, null, obj)) {
                    return 2;
                }
            }
        }
    }

    private final void P0(long j10) {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53752e;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10) {
                return;
            }
        } while (!f53752e.compareAndSet(this, j11, j10));
    }

    private final void Q0(long j10) {
        long j11;
        long w10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53751d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            long j12 = 1152921504606846975L & j11;
            if (j12 < j10) {
                w10 = uk.b.w(j12, (int) (j11 >> 60));
            } else {
                return;
            }
        } while (!f53751d.compareAndSet(this, j11, w10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable R() {
        Throwable O = O();
        if (O == null) {
            return new ClosedReceiveChannelException("Channel was closed");
        }
        return O;
    }

    private final void b0(long j10) {
        boolean z10;
        boolean z11;
        if ((f53754g.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            do {
                if ((f53754g.get(this) & 4611686018427387904L) != 0) {
                    z11 = true;
                    continue;
                } else {
                    z11 = false;
                    continue;
                }
            } while (z11);
        }
    }

    static /* synthetic */ void c0(a aVar, long j10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                j10 = 1;
            }
            aVar.b0(j10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
    }

    private final void d0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53759l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, obj == null ? uk.b.f53798q : uk.b.f53799r));
        if (obj == null) {
            return;
        }
        jk.l lVar = (jk.l) k0.d(obj, 1);
        ((jk.l) obj).invoke(O());
    }

    private final boolean e0(i<E> iVar, int i10, long j10) {
        Object A;
        g0 g0Var;
        g0 g0Var2;
        g0 g0Var3;
        g0 g0Var4;
        g0 g0Var5;
        g0 g0Var6;
        g0 g0Var7;
        do {
            A = iVar.A(i10);
            if (A != null) {
                g0Var2 = uk.b.f53786e;
                if (A != g0Var2) {
                    if (A != uk.b.f53785d) {
                        g0Var3 = uk.b.f53791j;
                        if (A != g0Var3 && A != uk.b.z()) {
                            g0Var4 = uk.b.f53790i;
                            if (A != g0Var4) {
                                g0Var5 = uk.b.f53789h;
                                if (A != g0Var5) {
                                    g0Var6 = uk.b.f53788g;
                                    if (A != g0Var6) {
                                        g0Var7 = uk.b.f53787f;
                                        if (A == g0Var7 || j10 != U()) {
                                            return false;
                                        }
                                        return true;
                                    }
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return true;
                }
            }
            g0Var = uk.b.f53789h;
        } while (!iVar.u(i10, A, g0Var));
        H();
        return false;
    }

    private final boolean f0(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                D(j10 & 1152921504606846975L);
            } else {
                throw new IllegalStateException(("unexpected close status: " + i10).toString());
            }
        } else {
            E(j10 & 1152921504606846975L);
            if (z10 && a0()) {
                return false;
            }
        }
        return true;
    }

    private final boolean h0(long j10) {
        return f0(j10, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i0(long j10) {
        return f0(j10, false);
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater j() {
        return f53756i;
    }

    public static final /* synthetic */ AtomicLongFieldUpdater k() {
        return f53752e;
    }

    private final boolean k0() {
        long M = M();
        if (M != 0 && M != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater l() {
        return f53755h;
    }

    private final long l0(i<E> iVar) {
        g0 g0Var;
        do {
            int i10 = uk.b.f53783b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (iVar.f54889c * uk.b.f53783b) + i10;
                    if (j10 >= U()) {
                        while (true) {
                            Object A = iVar.A(i10);
                            if (A != null) {
                                g0Var = uk.b.f53786e;
                                if (A != g0Var) {
                                    if (A == uk.b.f53785d) {
                                        return j10;
                                    }
                                }
                            }
                            if (iVar.u(i10, A, uk.b.z())) {
                                iVar.s();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                } else {
                    iVar = (i) iVar.g();
                }
            }
        } while (iVar != null);
        return -1L;
    }

    public static final /* synthetic */ AtomicLongFieldUpdater m() {
        return f53751d;
    }

    private final void m0() {
        long j10;
        long w10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53751d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) == 0) {
                w10 = uk.b.w(1152921504606846975L & j10, 1);
            } else {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, w10));
    }

    private final void n0() {
        long j10;
        long w10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53751d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            w10 = uk.b.w(1152921504606846975L & j10, 3);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, w10));
    }

    private final void o0() {
        long j10;
        long w10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53751d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                w10 = uk.b.w(j10 & 1152921504606846975L, 2);
            } else if (i10 == 1) {
                w10 = uk.b.w(j10 & 1152921504606846975L, 3);
            } else {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, w10));
    }

    private final void p0(long j10, i<E> iVar) {
        boolean z10;
        i<E> iVar2;
        i<E> iVar3;
        while (iVar.f54889c < j10 && (iVar3 = (i) iVar.e()) != null) {
            iVar = iVar3;
        }
        while (true) {
            if (!iVar.j() || (iVar2 = (i) iVar.e()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53757j;
                while (true) {
                    d0 d0Var = (d0) atomicReferenceFieldUpdater.get(this);
                    z10 = true;
                    if (d0Var.f54889c >= iVar.f54889c) {
                        break;
                    } else if (!iVar.t()) {
                        z10 = false;
                        break;
                    } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, d0Var, iVar)) {
                        if (d0Var.o()) {
                            d0Var.m();
                        }
                    } else if (iVar.o()) {
                        iVar.m();
                    }
                }
                if (z10) {
                    return;
                }
            } else {
                iVar = iVar2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(sk.m<? super g<? extends E>> mVar) {
        p.a aVar = xj.p.f54856b;
        mVar.resumeWith(xj.p.b(g.b(g.f53805b.a(O()))));
    }

    private final Object s0(E e10, bk.e<? super e0> eVar) {
        bk.e c10;
        Object f10;
        Object f11;
        UndeliveredElementException d10;
        c10 = ck.b.c(eVar);
        sk.n nVar = new sk.n(c10, 1);
        nVar.C();
        jk.l<E, e0> lVar = this.f53761b;
        if (lVar != null && (d10 = y.d(lVar, e10, null, 2, null)) != null) {
            xj.f.a(d10, V());
            p.a aVar = xj.p.f54856b;
            nVar.resumeWith(xj.p.b(xj.q.a(d10)));
        } else {
            Throwable V = V();
            p.a aVar2 = xj.p.f54856b;
            nVar.resumeWith(xj.p.b(xj.q.a(V)));
        }
        Object v10 = nVar.v();
        f10 = ck.c.f();
        if (v10 == f10) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        f11 = ck.c.f();
        if (v10 == f11) {
            return v10;
        }
        return e0.f54843a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t0(E e10, sk.m<? super e0> mVar) {
        jk.l<E, e0> lVar = this.f53761b;
        if (lVar != null) {
            y.b(lVar, e10, mVar.getContext());
        }
        Throwable V = V();
        p.a aVar = xj.p.f54856b;
        mVar.resumeWith(xj.p.b(xj.q.a(V)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w0(n2 n2Var, i<E> iVar, int i10) {
        v0();
        n2Var.a(iVar, i10);
    }

    private final boolean x(long j10) {
        if (j10 >= M() && j10 >= U() + this.f53760a) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x0(n2 n2Var, i<E> iVar, int i10) {
        n2Var.a(iVar, i10 + uk.b.f53783b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ <E> java.lang.Object y0(uk.a<E> r14, bk.e<? super uk.g<? extends E>> r15) {
        /*
            boolean r0 = r15 instanceof uk.a.d
            if (r0 == 0) goto L13
            r0 = r15
            uk.a$d r0 = (uk.a.d) r0
            int r1 = r0.f53774h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f53774h = r1
            goto L18
        L13:
            uk.a$d r0 = new uk.a$d
            r0.<init>(r14, r15)
        L18:
            r6 = r0
            java.lang.Object r15 = r6.f53772f
            java.lang.Object r0 = ck.a.f()
            int r1 = r6.f53774h
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            xj.q.b(r15)
            uk.g r15 = (uk.g) r15
            java.lang.Object r14 = r15.k()
            goto Lb6
        L31:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L39:
            xj.q.b(r15)
            r15 = 0
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = j()
            java.lang.Object r1 = r1.get(r14)
            uk.i r1 = (uk.i) r1
        L47:
            boolean r3 = r14.g0()
            if (r3 == 0) goto L59
            uk.g$b r15 = uk.g.f53805b
            java.lang.Throwable r14 = r14.O()
            java.lang.Object r14 = r15.a(r14)
            goto Lb6
        L59:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = k()
            long r4 = r3.getAndIncrement(r14)
            int r3 = uk.b.f53783b
            long r7 = (long) r3
            long r7 = r4 / r7
            long r9 = (long) r3
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r1.f54889c
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r9 == 0) goto L79
            uk.i r7 = c(r14, r7, r1)
            if (r7 != 0) goto L77
            goto L47
        L77:
            r13 = r7
            goto L7a
        L79:
            r13 = r1
        L7a:
            r7 = r14
            r8 = r13
            r9 = r3
            r10 = r4
            r12 = r15
            java.lang.Object r1 = v(r7, r8, r9, r10, r12)
            xk.g0 r7 = uk.b.r()
            if (r1 == r7) goto Lb7
            xk.g0 r7 = uk.b.h()
            if (r1 != r7) goto L9c
            long r7 = r14.Y()
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 >= 0) goto L9a
            r13.b()
        L9a:
            r1 = r13
            goto L47
        L9c:
            xk.g0 r15 = uk.b.s()
            if (r1 != r15) goto Lad
            r6.f53774h = r2
            r1 = r14
            r2 = r13
            java.lang.Object r14 = r1.z0(r2, r3, r4, r6)
            if (r14 != r0) goto Lb6
            return r0
        Lad:
            r13.b()
            uk.g$b r14 = uk.g.f53805b
            java.lang.Object r14 = r14.c(r1)
        Lb6:
            return r14
        Lb7:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "unexpected"
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.a.y0(uk.a, bk.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z0(uk.i<E> r11, int r12, long r13, bk.e<? super uk.g<? extends E>> r15) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.a.z0(uk.i, int, long, bk.e):java.lang.Object");
    }

    protected boolean C(Throwable th2, boolean z10) {
        g0 g0Var;
        if (z10) {
            m0();
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53758k;
        g0Var = uk.b.f53800s;
        boolean a10 = androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, g0Var, th2);
        if (z10) {
            n0();
        } else {
            o0();
        }
        F();
        q0();
        if (a10) {
            d0();
        }
        return a10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void G(long j10) {
        g0 g0Var;
        UndeliveredElementException d10;
        i<E> iVar = (i) f53756i.get(this);
        while (true) {
            long j11 = f53752e.get(this);
            if (j10 < Math.max(this.f53760a + j11, M())) {
                return;
            }
            if (f53752e.compareAndSet(this, j11, j11 + 1)) {
                int i10 = uk.b.f53783b;
                long j12 = j11 / i10;
                int i11 = (int) (j11 % i10);
                if (iVar.f54889c != j12) {
                    i<E> J = J(j12, iVar);
                    if (J == null) {
                        continue;
                    } else {
                        iVar = J;
                    }
                }
                Object L0 = L0(iVar, i11, j11, null);
                g0Var = uk.b.f53796o;
                if (L0 == g0Var) {
                    if (j11 < Y()) {
                        iVar.b();
                    }
                } else {
                    iVar.b();
                    jk.l<E, e0> lVar = this.f53761b;
                    if (lVar != null && (d10 = y.d(lVar, L0, null, 2, null)) != null) {
                        throw d10;
                    }
                }
            }
        }
    }

    protected final Throwable O() {
        return (Throwable) f53758k.get(this);
    }

    public final void R0(long j10) {
        int i10;
        long j11;
        long v10;
        boolean z10;
        long v11;
        long j12;
        long v12;
        if (k0()) {
            return;
        }
        do {
        } while (M() <= j10);
        i10 = uk.b.f53784c;
        for (int i11 = 0; i11 < i10; i11++) {
            long M = M();
            if (M == (f53754g.get(this) & 4611686018427387903L) && M == M()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53754g;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            v10 = uk.b.v(j11 & 4611686018427387903L, true);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, v10));
        while (true) {
            long M2 = M();
            long j13 = f53754g.get(this);
            long j14 = j13 & 4611686018427387903L;
            if ((4611686018427387904L & j13) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (M2 == j14 && M2 == M()) {
                break;
            } else if (!z10) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f53754g;
                v11 = uk.b.v(j14, true);
                atomicLongFieldUpdater2.compareAndSet(this, j13, v11);
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater3 = f53754g;
        do {
            j12 = atomicLongFieldUpdater3.get(this);
            v12 = uk.b.v(j12 & 4611686018427387903L, false);
        } while (!atomicLongFieldUpdater3.compareAndSet(this, j12, v12));
    }

    public final long U() {
        return f53752e.get(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Throwable V() {
        Throwable O = O();
        if (O == null) {
            return new ClosedSendChannelException("Channel was closed");
        }
        return O;
    }

    public final long Y() {
        return f53751d.get(this) & 1152921504606846975L;
    }

    @Override // uk.r
    public Object a(E e10, bk.e<? super e0> eVar) {
        return E0(this, e10, eVar);
    }

    public final boolean a0() {
        while (true) {
            i<E> iVar = (i) f53756i.get(this);
            long U = U();
            if (Y() <= U) {
                return false;
            }
            int i10 = uk.b.f53783b;
            long j10 = U / i10;
            if (iVar.f54889c != j10 && (iVar = J(j10, iVar)) == null) {
                if (((i) f53756i.get(this)).f54889c < j10) {
                    return false;
                }
            } else {
                iVar.b();
                if (e0(iVar, (int) (U % i10), U)) {
                    return true;
                }
                f53752e.compareAndSet(this, U, 1 + U);
            }
        }
    }

    @Override // uk.q
    public final void b(CancellationException cancellationException) {
        y(cancellationException);
    }

    @Override // uk.r
    public void g(jk.l<? super Throwable, e0> lVar) {
        g0 g0Var;
        g0 g0Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        g0 g0Var3;
        g0 g0Var4;
        if (!androidx.concurrent.futures.b.a(f53759l, this, null, lVar)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f53759l;
            do {
                Object obj = atomicReferenceFieldUpdater2.get(this);
                g0Var = uk.b.f53798q;
                if (obj == g0Var) {
                    atomicReferenceFieldUpdater = f53759l;
                    g0Var3 = uk.b.f53798q;
                    g0Var4 = uk.b.f53799r;
                } else {
                    g0Var2 = uk.b.f53799r;
                    if (obj == g0Var2) {
                        throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                    }
                    throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                }
            } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, g0Var3, g0Var4));
            lVar.invoke(O());
        }
    }

    public boolean g0() {
        return h0(f53751d.get(this));
    }

    @Override // uk.q
    public Object h(bk.e<? super g<? extends E>> eVar) {
        return y0(this, eVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bd, code lost:
        return uk.g.f53805b.c(xj.e0.f54843a);
     */
    @Override // uk.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(E r15) {
        /*
            r14 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = X()
            long r0 = r0.get(r14)
            boolean r0 = r14.G0(r0)
            if (r0 == 0) goto L15
            uk.g$b r15 = uk.g.f53805b
            java.lang.Object r15 = r15.b()
            return r15
        L15:
            xk.g0 r8 = uk.b.j()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = l()
            java.lang.Object r0 = r0.get(r14)
            uk.i r0 = (uk.i) r0
        L23:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = m()
            long r1 = r1.getAndIncrement(r14)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r9 = r1 & r3
            boolean r11 = n(r14, r1)
            int r1 = uk.b.f53783b
            long r2 = (long) r1
            long r2 = r9 / r2
            long r4 = (long) r1
            long r4 = r9 % r4
            int r12 = (int) r4
            long r4 = r0.f54889c
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L50
            uk.i r1 = d(r14, r2, r0)
            if (r1 != 0) goto L4e
            if (r11 == 0) goto L23
            goto L90
        L4e:
            r13 = r1
            goto L51
        L50:
            r13 = r0
        L51:
            r0 = r14
            r1 = r13
            r2 = r12
            r3 = r15
            r4 = r9
            r6 = r8
            r7 = r11
            int r0 = w(r0, r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto Lb2
            r1 = 1
            if (r0 == r1) goto Lb5
            r1 = 2
            if (r0 == r1) goto L8b
            r1 = 3
            if (r0 == r1) goto L7f
            r1 = 4
            if (r0 == r1) goto L73
            r1 = 5
            if (r0 == r1) goto L6e
            goto L71
        L6e:
            r13.b()
        L71:
            r0 = r13
            goto L23
        L73:
            long r0 = r14.U()
            int r15 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r15 >= 0) goto L90
            r13.b()
            goto L90
        L7f:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "unexpected"
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        L8b:
            if (r11 == 0) goto L9b
            r13.s()
        L90:
            uk.g$b r15 = uk.g.f53805b
            java.lang.Throwable r0 = r14.V()
            java.lang.Object r15 = r15.a(r0)
            goto Lbd
        L9b:
            boolean r15 = r8 instanceof sk.n2
            if (r15 == 0) goto La2
            sk.n2 r8 = (sk.n2) r8
            goto La3
        La2:
            r8 = 0
        La3:
            if (r8 == 0) goto La8
            t(r14, r8, r13, r12)
        La8:
            r13.s()
            uk.g$b r15 = uk.g.f53805b
            java.lang.Object r15 = r15.b()
            goto Lbd
        Lb2:
            r13.b()
        Lb5:
            uk.g$b r15 = uk.g.f53805b
            xj.e0 r0 = xj.e0.f54843a
            java.lang.Object r15 = r15.c(r0)
        Lbd:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.a.i(java.lang.Object):java.lang.Object");
    }

    @Override // uk.q
    public uk.e<E> iterator() {
        return new C0723a();
    }

    protected boolean j0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uk.q
    public Object o() {
        g0 g0Var;
        i iVar;
        g0 g0Var2;
        n2 n2Var;
        g0 g0Var3;
        g0 g0Var4;
        long j10 = f53752e.get(this);
        long j11 = f53751d.get(this);
        if (h0(j11)) {
            return g.f53805b.a(O());
        }
        if (j10 < (j11 & 1152921504606846975L)) {
            g0Var = uk.b.f53792k;
            i iVar2 = (i) j().get(this);
            while (!g0()) {
                long andIncrement = k().getAndIncrement(this);
                int i10 = uk.b.f53783b;
                long j12 = andIncrement / i10;
                int i11 = (int) (andIncrement % i10);
                if (iVar2.f54889c != j12) {
                    i J = J(j12, iVar2);
                    if (J == null) {
                        continue;
                    } else {
                        iVar = J;
                    }
                } else {
                    iVar = iVar2;
                }
                Object L0 = L0(iVar, i11, andIncrement, g0Var);
                g0Var2 = uk.b.f53794m;
                if (L0 != g0Var2) {
                    g0Var3 = uk.b.f53796o;
                    if (L0 != g0Var3) {
                        g0Var4 = uk.b.f53795n;
                        if (L0 != g0Var4) {
                            iVar.b();
                            return g.f53805b.c(L0);
                        }
                        throw new IllegalStateException("unexpected".toString());
                    }
                    if (andIncrement < Y()) {
                        iVar.b();
                    }
                    iVar2 = iVar;
                } else {
                    if (g0Var instanceof n2) {
                        n2Var = (n2) g0Var;
                    } else {
                        n2Var = null;
                    }
                    if (n2Var != null) {
                        w0(n2Var, iVar, i11);
                    }
                    R0(andIncrement);
                    iVar.s();
                    return g.f53805b.b();
                }
            }
            return g.f53805b.a(O());
        }
        return g.f53805b.b();
    }

    @Override // uk.r
    public boolean p(Throwable th2) {
        return C(th2, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x01e9, code lost:
        r3 = (uk.i) r3.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01f0, code lost:
        if (r3 != null) goto L109;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e9 A[EDGE_INSN: B:112:0x01e9->B:94:0x01e9 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.a.toString():java.lang.String");
    }

    public boolean y(Throwable th2) {
        if (th2 == null) {
            th2 = new CancellationException("Channel was cancelled");
        }
        return C(th2, true);
    }

    @Override // uk.r
    public boolean z() {
        return i0(f53751d.get(this));
    }

    protected void q0() {
    }

    protected void u0() {
    }

    protected void v0() {
    }
}
