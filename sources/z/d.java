package z;

import androidx.concurrent.futures.c;
import com.ironsource.b9;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: FutureChain.java */
/* loaded from: classes.dex */
public class d<V> implements com.google.common.util.concurrent.f<V> {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.common.util.concurrent.f<V> f55448a;

    /* renamed from: b  reason: collision with root package name */
    c.a<V> f55449b;

    /* compiled from: FutureChain.java */
    /* loaded from: classes.dex */
    class a implements c.InterfaceC0040c<V> {
        a() {
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0040c
        public Object a(c.a<V> aVar) {
            boolean z10;
            if (d.this.f55449b == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "The result can only set once!");
            d.this.f55449b = aVar;
            return "FutureChain[" + d.this + b9.i.f23668e;
        }
    }

    d(com.google.common.util.concurrent.f<V> fVar) {
        this.f55448a = (com.google.common.util.concurrent.f) androidx.core.util.i.g(fVar);
    }

    public static <V> d<V> a(com.google.common.util.concurrent.f<V> fVar) {
        if (fVar instanceof d) {
            return (d) fVar;
        }
        return new d<>(fVar);
    }

    @Override // com.google.common.util.concurrent.f
    public void addListener(Runnable runnable, Executor executor) {
        this.f55448a.addListener(runnable, executor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(V v10) {
        c.a<V> aVar = this.f55449b;
        if (aVar != null) {
            return aVar.c(v10);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(Throwable th2) {
        c.a<V> aVar = this.f55449b;
        if (aVar != null) {
            return aVar.f(th2);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f55448a.cancel(z10);
    }

    public final <T> d<T> d(m.a<? super V, T> aVar, Executor executor) {
        return (d) n.G(this, aVar, executor);
    }

    public final <T> d<T> e(z.a<? super V, T> aVar, Executor executor) {
        return (d) n.H(this, aVar, executor);
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.f55448a.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f55448a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f55448a.isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        return this.f55448a.get(j10, timeUnit);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d() {
        this.f55448a = androidx.concurrent.futures.c.a(new a());
    }
}
