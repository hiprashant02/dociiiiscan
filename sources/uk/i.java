package uk;

import java.util.concurrent.atomic.AtomicReferenceArray;
import xk.d0;
/* compiled from: BufferedChannel.kt */
/* loaded from: classes5.dex */
public final class i<E> extends d0<i<E>> {

    /* renamed from: e  reason: collision with root package name */
    private final a<E> f53809e;

    /* renamed from: f  reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f53810f;

    public i(long j10, i<E> iVar, a<E> aVar, int i10) {
        super(j10, iVar, i10);
        this.f53809e = aVar;
        this.f53810f = new AtomicReferenceArray(b.f53783b * 2);
    }

    private final void D(int i10, Object obj) {
        y().set(i10 * 2, obj);
    }

    private final /* synthetic */ AtomicReferenceArray y() {
        return this.f53810f;
    }

    public final Object A(int i10) {
        return y().get((i10 * 2) + 1);
    }

    public final void B(int i10, boolean z10) {
        if (z10) {
            x().R0((this.f54889c * b.f53783b) + i10);
        }
        s();
    }

    public final E C(int i10) {
        E z10 = z(i10);
        v(i10);
        return z10;
    }

    public final void E(int i10, Object obj) {
        y().set((i10 * 2) + 1, obj);
    }

    public final void F(int i10, E e10) {
        D(i10, e10);
    }

    @Override // xk.d0
    public int q() {
        return b.f53783b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
        v(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0066, code lost:
        if (r0 == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
        r4 = x().f53761b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006e, code lost:
        if (r4 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0070, code lost:
        xk.y.b(r4, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
        return;
     */
    @Override // xk.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void r(int r4, java.lang.Throwable r5, bk.i r6) {
        /*
            r3 = this;
            int r5 = uk.b.f53783b
            if (r4 < r5) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r4 = r4 - r5
        La:
            java.lang.Object r5 = r3.z(r4)
        Le:
            java.lang.Object r1 = r3.A(r4)
            boolean r2 = r1 instanceof sk.n2
            if (r2 != 0) goto L74
            boolean r2 = r1 instanceof uk.s
            if (r2 == 0) goto L1b
            goto L74
        L1b:
            xk.g0 r2 = uk.b.j()
            if (r1 == r2) goto L63
            xk.g0 r2 = uk.b.i()
            if (r1 != r2) goto L28
            goto L63
        L28:
            xk.g0 r2 = uk.b.p()
            if (r1 == r2) goto Le
            xk.g0 r2 = uk.b.q()
            if (r1 != r2) goto L35
            goto Le
        L35:
            xk.g0 r4 = uk.b.f()
            if (r1 == r4) goto L62
            xk.g0 r4 = uk.b.f53785d
            if (r1 != r4) goto L40
            goto L62
        L40:
            xk.g0 r4 = uk.b.z()
            if (r1 != r4) goto L47
            return
        L47:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "unexpected state: "
            r5.append(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L62:
            return
        L63:
            r3.v(r4)
            if (r0 == 0) goto L73
            uk.a r4 = r3.x()
            jk.l<E, xj.e0> r4 = r4.f53761b
            if (r4 == 0) goto L73
            xk.y.b(r4, r5, r6)
        L73:
            return
        L74:
            if (r0 == 0) goto L7b
            xk.g0 r2 = uk.b.j()
            goto L7f
        L7b:
            xk.g0 r2 = uk.b.i()
        L7f:
            boolean r1 = r3.u(r4, r1, r2)
            if (r1 == 0) goto Le
            r3.v(r4)
            r1 = r0 ^ 1
            r3.B(r4, r1)
            if (r0 == 0) goto L9a
            uk.a r4 = r3.x()
            jk.l<E, xj.e0> r4 = r4.f53761b
            if (r4 == 0) goto L9a
            xk.y.b(r4, r5, r6)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.i.r(int, java.lang.Throwable, bk.i):void");
    }

    public final boolean u(int i10, Object obj, Object obj2) {
        return h.a(y(), (i10 * 2) + 1, obj, obj2);
    }

    public final void v(int i10) {
        D(i10, null);
    }

    public final Object w(int i10, Object obj) {
        return y().getAndSet((i10 * 2) + 1, obj);
    }

    public final a<E> x() {
        a<E> aVar = this.f53809e;
        kotlin.jvm.internal.r.d(aVar);
        return aVar;
    }

    public final E z(int i10) {
        return (E) y().get(i10 * 2);
    }
}
