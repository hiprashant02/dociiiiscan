package zk;

import java.util.concurrent.Executor;
import sk.d0;
import sk.e1;
import xk.h0;
import xk.j0;
/* compiled from: Dispatcher.kt */
/* loaded from: classes5.dex */
public final class a extends e1 implements Executor {

    /* renamed from: d  reason: collision with root package name */
    public static final a f56806d = new a();

    /* renamed from: e  reason: collision with root package name */
    private static final d0 f56807e;

    static {
        int b10;
        int e10;
        l lVar = l.f56827c;
        b10 = ok.g.b(64, h0.a());
        e10 = j0.e("kotlinx.coroutines.io.parallelism", b10, 0, 0, 12, null);
        f56807e = lVar.C0(e10);
    }

    private a() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        s0(bk.j.f7725a, runnable);
    }

    @Override // sk.d0
    public void s0(bk.i iVar, Runnable runnable) {
        f56807e.s0(iVar, runnable);
    }

    @Override // sk.d0
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // sk.d0
    public void u0(bk.i iVar, Runnable runnable) {
        f56807e.u0(iVar, runnable);
    }
}
