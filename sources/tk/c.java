package tk;

import android.os.Handler;
import android.os.Looper;
import bk.i;
import java.util.concurrent.CancellationException;
import jk.l;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import ok.g;
import sk.m;
import sk.r1;
import sk.u0;
import xj.e0;
/* compiled from: HandlerDispatcher.kt */
/* loaded from: classes5.dex */
public final class c extends d {

    /* renamed from: c  reason: collision with root package name */
    private final Handler f53079c;

    /* renamed from: d  reason: collision with root package name */
    private final String f53080d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f53081e;

    /* renamed from: f  reason: collision with root package name */
    private final c f53082f;

    /* compiled from: Runnable.kt */
    /* loaded from: classes5.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f53083a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f53084b;

        public a(m mVar, c cVar) {
            this.f53083a = mVar;
            this.f53084b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f53083a.m(this.f53084b, e0.f54843a);
        }
    }

    /* compiled from: HandlerDispatcher.kt */
    /* loaded from: classes5.dex */
    static final class b extends s implements l<Throwable, e0> {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Runnable f53086f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Runnable runnable) {
            super(1);
            this.f53086f = runnable;
        }

        public final void b(Throwable th2) {
            c.this.f53079c.removeCallbacks(this.f53086f);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(Throwable th2) {
            b(th2);
            return e0.f54843a;
        }
    }

    private c(Handler handler, String str, boolean z10) {
        super(null);
        this.f53079c = handler;
        this.f53080d = str;
        this.f53081e = z10;
        this.f53082f = z10 ? this : new c(handler, str, true);
    }

    private final void T0(i iVar, Runnable runnable) {
        r1.c(iVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        u0.b().s0(iVar, runnable);
    }

    @Override // sk.d0
    public boolean B0(i iVar) {
        if (this.f53081e && r.b(Looper.myLooper(), this.f53079c.getLooper())) {
            return false;
        }
        return true;
    }

    @Override // sk.z1
    /* renamed from: X0 */
    public c G0() {
        return this.f53082f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (cVar.f53079c == this.f53079c && cVar.f53081e == this.f53081e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int identityHashCode = System.identityHashCode(this.f53079c);
        if (this.f53081e) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return identityHashCode ^ i10;
    }

    @Override // sk.o0
    public void q(long j10, m<? super e0> mVar) {
        long e10;
        a aVar = new a(mVar, this);
        Handler handler = this.f53079c;
        e10 = g.e(j10, 4611686018427387903L);
        if (handler.postDelayed(aVar, e10)) {
            mVar.l(new b(aVar));
        } else {
            T0(mVar.getContext(), aVar);
        }
    }

    @Override // sk.d0
    public void s0(i iVar, Runnable runnable) {
        if (!this.f53079c.post(runnable)) {
            T0(iVar, runnable);
        }
    }

    @Override // sk.z1, sk.d0
    public String toString() {
        String I0 = I0();
        if (I0 == null) {
            String str = this.f53080d;
            if (str == null) {
                str = this.f53079c.toString();
            }
            if (this.f53081e) {
                return str + ".immediate";
            }
            return str;
        }
        return I0;
    }

    public /* synthetic */ c(Handler handler, String str, int i10, j jVar) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public c(Handler handler, String str) {
        this(handler, str, false);
    }
}
