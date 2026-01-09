package sk;
/* compiled from: CoroutineContext.kt */
/* loaded from: classes5.dex */
public final class l2<T> extends xk.c0<T> {

    /* renamed from: e  reason: collision with root package name */
    private final ThreadLocal<xj.o<bk.i, Object>> f52552e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public l2(bk.i r3, bk.e<? super T> r4) {
        /*
            r2 = this;
            sk.m2 r0 = sk.m2.f52555a
            bk.i$b r1 = r3.c(r0)
            if (r1 != 0) goto Ld
            bk.i r0 = r3.a0(r0)
            goto Le
        Ld:
            r0 = r3
        Le:
            r2.<init>(r0, r4)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f52552e = r0
            bk.i r4 = r4.getContext()
            bk.f$b r0 = bk.f.V0
            bk.i$b r4 = r4.c(r0)
            boolean r4 = r4 instanceof sk.d0
            if (r4 != 0) goto L31
            r4 = 0
            java.lang.Object r4 = xk.k0.c(r3, r4)
            xk.k0.a(r3, r4)
            r2.R0(r3, r4)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sk.l2.<init>(bk.i, bk.e):void");
    }

    @Override // xk.c0, sk.a
    protected void M0(Object obj) {
        if (this.threadLocalIsSet) {
            xj.o<bk.i, Object> oVar = this.f52552e.get();
            if (oVar != null) {
                xk.k0.a(oVar.a(), oVar.b());
            }
            this.f52552e.remove();
        }
        Object a10 = a0.a(obj, this.f54886d);
        bk.e<T> eVar = this.f54886d;
        bk.i context = eVar.getContext();
        l2<?> l2Var = null;
        Object c10 = xk.k0.c(context, null);
        if (c10 != xk.k0.f54907a) {
            l2Var = c0.g(eVar, context, c10);
        }
        try {
            this.f54886d.resumeWith(a10);
            xj.e0 e0Var = xj.e0.f54843a;
        } finally {
            if (l2Var == null || l2Var.Q0()) {
                xk.k0.a(context, c10);
            }
        }
    }

    public final boolean Q0() {
        boolean z10;
        if (this.threadLocalIsSet && this.f52552e.get() == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f52552e.remove();
        return !z10;
    }

    public final void R0(bk.i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f52552e.set(xj.u.a(iVar, obj));
    }
}
