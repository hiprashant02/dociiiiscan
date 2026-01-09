package m1;

import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.concurrent.CancellationException;
import jk.l;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import sk.m0;
import xj.e0;
/* compiled from: CoroutineAdapter.kt */
/* loaded from: classes.dex */
public final class b {

    /* compiled from: CoroutineAdapter.kt */
    /* loaded from: classes.dex */
    public static final class a extends s implements l<Throwable, e0> {

        /* renamed from: e */
        final /* synthetic */ c.a<T> f48650e;

        /* renamed from: f */
        final /* synthetic */ m0<T> f48651f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(c.a<T> aVar, m0<? extends T> m0Var) {
            super(1);
            this.f48650e = aVar;
            this.f48651f = m0Var;
        }

        public final void b(Throwable th2) {
            if (th2 != null) {
                if (th2 instanceof CancellationException) {
                    this.f48650e.d();
                    return;
                } else {
                    this.f48650e.f(th2);
                    return;
                }
            }
            this.f48650e.c(this.f48651f.f());
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(Throwable th2) {
            b(th2);
            return e0.f54843a;
        }
    }

    public static final <T> f<T> b(m0<? extends T> m0Var, Object obj) {
        r.g(m0Var, "<this>");
        f<T> a10 = c.a(new m1.a(m0Var, obj));
        r.f(a10, "getFuture { completer ->…        }\n    }\n    tag\n}");
        return a10;
    }

    public static /* synthetic */ f c(m0 m0Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return b(m0Var, obj);
    }

    public static final Object d(m0 this_asListenableFuture, Object obj, c.a completer) {
        r.g(this_asListenableFuture, "$this_asListenableFuture");
        r.g(completer, "completer");
        this_asListenableFuture.c0(new a(completer, this_asListenableFuture));
        return obj;
    }
}
