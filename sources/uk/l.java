package uk;

import kotlin.jvm.internal.g0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.internal.UndeliveredElementException;
import sk.n2;
import uk.g;
import xj.e0;
import xk.y;
/* compiled from: ConflatedBufferedChannel.kt */
/* loaded from: classes5.dex */
public class l<E> extends a<E> {

    /* renamed from: m  reason: collision with root package name */
    private final int f53811m;

    /* renamed from: n  reason: collision with root package name */
    private final BufferOverflow f53812n;

    public l(int i10, BufferOverflow bufferOverflow, jk.l<? super E, e0> lVar) {
        super(i10, lVar);
        boolean z10;
        this.f53811m = i10;
        this.f53812n = bufferOverflow;
        if (bufferOverflow != BufferOverflow.SUSPEND) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 >= 1) {
                return;
            }
            throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + g0.b(a.class).e() + " instead").toString());
    }

    static /* synthetic */ <E> Object S0(l<E> lVar, E e10, bk.e<? super e0> eVar) {
        UndeliveredElementException d10;
        Object V0 = lVar.V0(e10, true);
        if (V0 instanceof g.a) {
            g.e(V0);
            jk.l<E, e0> lVar2 = lVar.f53761b;
            if (lVar2 != null && (d10 = y.d(lVar2, e10, null, 2, null)) != null) {
                xj.f.a(d10, lVar.V());
                throw d10;
            }
            throw lVar.V();
        }
        return e0.f54843a;
    }

    private final Object T0(E e10, boolean z10) {
        jk.l<E, e0> lVar;
        UndeliveredElementException d10;
        Object i10 = super.i(e10);
        if (!g.i(i10) && !g.h(i10)) {
            if (z10 && (lVar = this.f53761b) != null && (d10 = y.d(lVar, e10, null, 2, null)) != null) {
                throw d10;
            }
            return g.f53805b.c(e0.f54843a);
        }
        return i10;
    }

    private final Object U0(E e10) {
        i iVar;
        n2 n2Var;
        xk.g0 g0Var = b.f53785d;
        i iVar2 = (i) a.l().get(this);
        while (true) {
            long andIncrement = a.m().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean i02 = i0(andIncrement);
            int i10 = b.f53783b;
            long j11 = j10 / i10;
            int i11 = (int) (j10 % i10);
            if (iVar2.f54889c != j11) {
                i K = K(j11, iVar2);
                if (K == null) {
                    if (i02) {
                        return g.f53805b.a(V());
                    }
                } else {
                    iVar = K;
                }
            } else {
                iVar = iVar2;
            }
            int N0 = N0(iVar, i11, e10, j10, g0Var, i02);
            if (N0 != 0) {
                if (N0 != 1) {
                    if (N0 != 2) {
                        if (N0 != 3) {
                            if (N0 != 4) {
                                if (N0 == 5) {
                                    iVar.b();
                                }
                                iVar2 = iVar;
                            } else {
                                if (j10 < U()) {
                                    iVar.b();
                                }
                                return g.f53805b.a(V());
                            }
                        } else {
                            throw new IllegalStateException("unexpected".toString());
                        }
                    } else if (i02) {
                        iVar.s();
                        return g.f53805b.a(V());
                    } else {
                        if (g0Var instanceof n2) {
                            n2Var = (n2) g0Var;
                        } else {
                            n2Var = null;
                        }
                        if (n2Var != null) {
                            x0(n2Var, iVar, i11);
                        }
                        G((iVar.f54889c * i10) + i11);
                        return g.f53805b.c(e0.f54843a);
                    }
                } else {
                    return g.f53805b.c(e0.f54843a);
                }
            } else {
                iVar.b();
                return g.f53805b.c(e0.f54843a);
            }
        }
    }

    private final Object V0(E e10, boolean z10) {
        if (this.f53812n == BufferOverflow.DROP_LATEST) {
            return T0(e10, z10);
        }
        return U0(e10);
    }

    @Override // uk.a, uk.r
    public Object a(E e10, bk.e<? super e0> eVar) {
        return S0(this, e10, eVar);
    }

    @Override // uk.a, uk.r
    public Object i(E e10) {
        return V0(e10, false);
    }

    @Override // uk.a
    protected boolean j0() {
        if (this.f53812n == BufferOverflow.DROP_OLDEST) {
            return true;
        }
        return false;
    }
}
