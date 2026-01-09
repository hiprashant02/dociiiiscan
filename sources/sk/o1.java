package sk;

import bk.i;
import java.util.concurrent.CancellationException;
/* compiled from: Job.kt */
/* loaded from: classes5.dex */
public interface o1 extends i.b {
    public static final b G2 = b.f52563a;

    /* compiled from: Job.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        public static /* synthetic */ void a(o1 o1Var, CancellationException cancellationException, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    cancellationException = null;
                }
                o1Var.b(cancellationException);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }

        public static <R> R b(o1 o1Var, R r10, jk.p<? super R, ? super i.b, ? extends R> pVar) {
            return (R) i.b.a.a(o1Var, r10, pVar);
        }

        public static <E extends i.b> E c(o1 o1Var, i.c<E> cVar) {
            return (E) i.b.a.b(o1Var, cVar);
        }

        public static /* synthetic */ v0 d(o1 o1Var, boolean z10, boolean z11, jk.l lVar, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    z10 = false;
                }
                if ((i10 & 2) != 0) {
                    z11 = true;
                }
                return o1Var.w(z10, z11, lVar);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
        }

        public static bk.i e(o1 o1Var, i.c<?> cVar) {
            return i.b.a.c(o1Var, cVar);
        }

        public static bk.i f(o1 o1Var, bk.i iVar) {
            return i.b.a.d(o1Var, iVar);
        }
    }

    /* compiled from: Job.kt */
    /* loaded from: classes5.dex */
    public static final class b implements i.c<o1> {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ b f52563a = new b();

        private b() {
        }
    }

    void b(CancellationException cancellationException);

    v0 c0(jk.l<? super Throwable, xj.e0> lVar);

    boolean d();

    CancellationException k();

    s q0(u uVar);

    boolean start();

    v0 w(boolean z10, boolean z11, jk.l<? super Throwable, xj.e0> lVar);
}
