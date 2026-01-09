package xk;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: LockFreeLinkedList.kt */
/* loaded from: classes5.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f54930a = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "_next$volatile");

    /* renamed from: b  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f54931b = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "_prev$volatile");

    /* renamed from: c  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f54932c = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes5.dex */
    public static abstract class a extends xk.b<r> {

        /* renamed from: b  reason: collision with root package name */
        public final r f54933b;

        /* renamed from: c  reason: collision with root package name */
        public r f54934c;

        public a(r rVar) {
            this.f54933b = rVar;
        }

        @Override // xk.b
        /* renamed from: f */
        public void b(r rVar, Object obj) {
            boolean z10;
            r rVar2;
            if (obj == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                rVar2 = this.f54933b;
            } else {
                rVar2 = this.f54934c;
            }
            if (rVar2 != null && androidx.concurrent.futures.b.a(r.i(), rVar, this, rVar2) && z10) {
                r rVar3 = this.f54933b;
                r rVar4 = this.f54934c;
                kotlin.jvm.internal.r.d(rVar4);
                rVar3.m(rVar4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class b extends kotlin.jvm.internal.z {
        b(Object obj) {
            super(obj, sk.j0.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
        }

        @Override // pk.h
        public Object get() {
            return sk.j0.a(this.receiver);
        }
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater i() {
        return f54930a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
        if (androidx.concurrent.futures.b.a(xk.r.f54930a, r3, r2, ((xk.a0) r4).f54883a) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final xk.r k(xk.z r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = r()
            java.lang.Object r0 = r0.get(r7)
            xk.r r0 = (xk.r) r0
            r1 = 0
            r2 = r0
        Lc:
            r3 = r1
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = q()
            java.lang.Object r4 = r4.get(r2)
            if (r4 != r7) goto L26
            if (r0 != r2) goto L1a
            return r2
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = r()
            boolean r0 = androidx.concurrent.futures.b.a(r1, r7, r0, r2)
            if (r0 != 0) goto L25
            goto L0
        L25:
            return r2
        L26:
            boolean r5 = r7.t()
            if (r5 == 0) goto L2d
            return r1
        L2d:
            if (r4 != r8) goto L30
            return r2
        L30:
            boolean r5 = r4 instanceof xk.z
            if (r5 == 0) goto L3a
            xk.z r4 = (xk.z) r4
            r4.a(r2)
            goto L0
        L3a:
            boolean r5 = r4 instanceof xk.a0
            if (r5 == 0) goto L5c
            if (r3 == 0) goto L51
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = q()
            xk.a0 r4 = (xk.a0) r4
            xk.r r4 = r4.f54883a
            boolean r2 = androidx.concurrent.futures.b.a(r5, r3, r2, r4)
            if (r2 != 0) goto L4f
            goto L0
        L4f:
            r2 = r3
            goto Lc
        L51:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = r()
            java.lang.Object r2 = r4.get(r2)
            xk.r r2 = (xk.r) r2
            goto Ld
        L5c:
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            kotlin.jvm.internal.r.e(r4, r3)
            r3 = r4
            xk.r r3 = (xk.r) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: xk.r.k(xk.z):xk.r");
    }

    private final r l(r rVar) {
        while (rVar.t()) {
            rVar = (r) f54931b.get(rVar);
        }
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(r rVar) {
        r rVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f54931b;
        do {
            rVar2 = (r) atomicReferenceFieldUpdater.get(rVar);
            if (n() != rVar) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f54931b, rVar, rVar2, this));
        if (t()) {
            rVar.k(null);
        }
    }

    private final a0 w() {
        a0 a0Var = (a0) f54932c.get(this);
        if (a0Var == null) {
            a0 a0Var2 = new a0(this);
            f54932c.set(this, a0Var2);
            return a0Var2;
        }
        return a0Var;
    }

    public final boolean j(r rVar) {
        f54931b.set(rVar, this);
        f54930a.set(rVar, this);
        while (n() == this) {
            if (androidx.concurrent.futures.b.a(f54930a, this, this, rVar)) {
                rVar.m(this);
                return true;
            }
        }
        return false;
    }

    public final Object n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f54930a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof z)) {
                return obj;
            }
            ((z) obj).a(this);
        }
    }

    public final r o() {
        a0 a0Var;
        r rVar;
        Object n10 = n();
        if (n10 instanceof a0) {
            a0Var = (a0) n10;
        } else {
            a0Var = null;
        }
        if (a0Var == null || (rVar = a0Var.f54883a) == null) {
            kotlin.jvm.internal.r.e(n10, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            return (r) n10;
        }
        return rVar;
    }

    public final r p() {
        r k10 = k(null);
        if (k10 == null) {
            return l((r) f54931b.get(this));
        }
        return k10;
    }

    public boolean t() {
        return n() instanceof a0;
    }

    public String toString() {
        return new b(this) + '@' + sk.j0.b(this);
    }

    public boolean u() {
        if (v() == null) {
            return true;
        }
        return false;
    }

    public final r v() {
        Object n10;
        r rVar;
        do {
            n10 = n();
            if (n10 instanceof a0) {
                return ((a0) n10).f54883a;
            }
            if (n10 == this) {
                return (r) n10;
            }
            kotlin.jvm.internal.r.e(n10, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            rVar = (r) n10;
        } while (!androidx.concurrent.futures.b.a(f54930a, this, n10, rVar.w()));
        rVar.k(null);
        return null;
    }

    public final int x(r rVar, r rVar2, a aVar) {
        f54931b.set(rVar, this);
        f54930a.set(rVar, rVar2);
        aVar.f54934c = rVar2;
        if (!androidx.concurrent.futures.b.a(f54930a, this, rVar2, aVar)) {
            return 0;
        }
        if (aVar.a(this) == null) {
            return 1;
        }
        return 2;
    }
}
