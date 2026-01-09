package androidx.concurrent.futures;

import com.google.common.util.concurrent.f;
import com.ironsource.b9;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: CallbackToFutureAdapter.java */
/* loaded from: classes.dex */
public final class c {

    /* compiled from: CallbackToFutureAdapter.java */
    /* loaded from: classes.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        Object f3691a;

        /* renamed from: b  reason: collision with root package name */
        d<T> f3692b;

        /* renamed from: c  reason: collision with root package name */
        private androidx.concurrent.futures.d<Void> f3693c = androidx.concurrent.futures.d.s();

        /* renamed from: d  reason: collision with root package name */
        private boolean f3694d;

        a() {
        }

        private void e() {
            this.f3691a = null;
            this.f3692b = null;
            this.f3693c = null;
        }

        public void a(Runnable runnable, Executor executor) {
            androidx.concurrent.futures.d<Void> dVar = this.f3693c;
            if (dVar != null) {
                dVar.addListener(runnable, executor);
            }
        }

        void b() {
            this.f3691a = null;
            this.f3692b = null;
            this.f3693c.o(null);
        }

        public boolean c(T t10) {
            boolean z10 = true;
            this.f3694d = true;
            d<T> dVar = this.f3692b;
            z10 = (dVar == null || !dVar.b(t10)) ? false : false;
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean d() {
            boolean z10 = true;
            this.f3694d = true;
            d<T> dVar = this.f3692b;
            z10 = (dVar == null || !dVar.a(true)) ? false : false;
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean f(Throwable th2) {
            boolean z10 = true;
            this.f3694d = true;
            d<T> dVar = this.f3692b;
            z10 = (dVar == null || !dVar.c(th2)) ? false : false;
            if (z10) {
                e();
            }
            return z10;
        }

        protected void finalize() {
            androidx.concurrent.futures.d<Void> dVar;
            d<T> dVar2 = this.f3692b;
            if (dVar2 != null && !dVar2.isDone()) {
                dVar2.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f3691a));
            }
            if (!this.f3694d && (dVar = this.f3693c) != null) {
                dVar.o(null);
            }
        }
    }

    /* compiled from: CallbackToFutureAdapter.java */
    /* loaded from: classes.dex */
    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* compiled from: CallbackToFutureAdapter.java */
    /* renamed from: androidx.concurrent.futures.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0040c<T> {
        Object a(a<T> aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CallbackToFutureAdapter.java */
    /* loaded from: classes.dex */
    public static final class d<T> implements f<T> {

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<a<T>> f3695a;

        /* renamed from: b  reason: collision with root package name */
        private final androidx.concurrent.futures.a<T> f3696b = new a();

        /* compiled from: CallbackToFutureAdapter.java */
        /* loaded from: classes.dex */
        class a extends androidx.concurrent.futures.a<T> {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String l() {
                a<T> aVar = d.this.f3695a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f3691a + b9.i.f23668e;
            }
        }

        d(a<T> aVar) {
            this.f3695a = new WeakReference<>(aVar);
        }

        boolean a(boolean z10) {
            return this.f3696b.cancel(z10);
        }

        @Override // com.google.common.util.concurrent.f
        public void addListener(Runnable runnable, Executor executor) {
            this.f3696b.addListener(runnable, executor);
        }

        boolean b(T t10) {
            return this.f3696b.o(t10);
        }

        boolean c(Throwable th2) {
            return this.f3696b.p(th2);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            a<T> aVar = this.f3695a.get();
            boolean cancel = this.f3696b.cancel(z10);
            if (cancel && aVar != null) {
                aVar.b();
            }
            return cancel;
        }

        @Override // java.util.concurrent.Future
        public T get() {
            return this.f3696b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f3696b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f3696b.isDone();
        }

        public String toString() {
            return this.f3696b.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long j10, TimeUnit timeUnit) {
            return this.f3696b.get(j10, timeUnit);
        }
    }

    public static <T> f<T> a(InterfaceC0040c<T> interfaceC0040c) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f3692b = dVar;
        aVar.f3691a = interfaceC0040c.getClass();
        try {
            Object a10 = interfaceC0040c.a(aVar);
            if (a10 != null) {
                aVar.f3691a = a10;
            }
        } catch (Exception e10) {
            dVar.c(e10);
        }
        return dVar;
    }
}
