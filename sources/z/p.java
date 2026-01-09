package z;

import androidx.concurrent.futures.c;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ListFuture.java */
/* loaded from: classes.dex */
public class p<V> implements com.google.common.util.concurrent.f<List<V>> {

    /* renamed from: a  reason: collision with root package name */
    List<? extends com.google.common.util.concurrent.f<? extends V>> f55481a;

    /* renamed from: b  reason: collision with root package name */
    List<V> f55482b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f55483c;

    /* renamed from: d  reason: collision with root package name */
    private final AtomicInteger f55484d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.common.util.concurrent.f<List<V>> f55485e = androidx.concurrent.futures.c.a(new a());

    /* renamed from: f  reason: collision with root package name */
    c.a<List<V>> f55486f;

    /* compiled from: ListFuture.java */
    /* loaded from: classes.dex */
    class a implements c.InterfaceC0040c<List<V>> {
        a() {
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0040c
        public Object a(c.a<List<V>> aVar) {
            boolean z10;
            if (p.this.f55486f == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "The result can only set once!");
            p.this.f55486f = aVar;
            return "ListFuture[" + this + b9.i.f23668e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListFuture.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVar = p.this;
            pVar.f55482b = null;
            pVar.f55481a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListFuture.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f55489a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f55490b;

        c(int i10, com.google.common.util.concurrent.f fVar) {
            this.f55489a = i10;
            this.f55490b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.e(this.f55489a, this.f55490b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(List<? extends com.google.common.util.concurrent.f<? extends V>> list, boolean z10, Executor executor) {
        this.f55481a = (List) androidx.core.util.i.g(list);
        this.f55482b = new ArrayList(list.size());
        this.f55483c = z10;
        this.f55484d = new AtomicInteger(list.size());
        d(executor);
    }

    private void a() {
        List<? extends com.google.common.util.concurrent.f<? extends V>> list = this.f55481a;
        if (list != null && !isDone()) {
            for (com.google.common.util.concurrent.f<? extends V> fVar : list) {
                while (!fVar.isDone()) {
                    try {
                        fVar.get();
                    } catch (Error e10) {
                        throw e10;
                    } catch (InterruptedException e11) {
                        throw e11;
                    } catch (Throwable unused) {
                        if (this.f55483c) {
                            return;
                        }
                    }
                }
            }
        }
    }

    private void d(Executor executor) {
        addListener(new b(), androidx.camera.core.impl.utils.executor.a.a());
        if (this.f55481a.isEmpty()) {
            this.f55486f.c(new ArrayList(this.f55482b));
            return;
        }
        for (int i10 = 0; i10 < this.f55481a.size(); i10++) {
            this.f55482b.add(null);
        }
        List<? extends com.google.common.util.concurrent.f<? extends V>> list = this.f55481a;
        for (int i11 = 0; i11 < list.size(); i11++) {
            com.google.common.util.concurrent.f<? extends V> fVar = list.get(i11);
            fVar.addListener(new c(i11, fVar), executor);
        }
    }

    @Override // com.google.common.util.concurrent.f
    public void addListener(Runnable runnable, Executor executor) {
        this.f55485e.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    /* renamed from: b */
    public List<V> get() {
        a();
        return this.f55485e.get();
    }

    @Override // java.util.concurrent.Future
    /* renamed from: c */
    public List<V> get(long j10, TimeUnit timeUnit) {
        return this.f55485e.get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        List<? extends com.google.common.util.concurrent.f<? extends V>> list = this.f55481a;
        if (list != null) {
            for (com.google.common.util.concurrent.f<? extends V> fVar : list) {
                fVar.cancel(z10);
            }
        }
        return this.f55485e.cancel(z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void e(int i10, Future<? extends V> future) {
        c.a<List<V>> aVar;
        ArrayList arrayList;
        int decrementAndGet;
        List<V> list = this.f55482b;
        if (!isDone() && list != 0) {
            boolean z10 = true;
            try {
                try {
                    try {
                        try {
                            androidx.core.util.i.j(future.isDone(), "Tried to set value from future which is not done");
                            list.set(i10, n.m(future));
                            decrementAndGet = this.f55484d.decrementAndGet();
                            if (decrementAndGet < 0) {
                                z10 = false;
                            }
                            androidx.core.util.i.j(z10, "Less than 0 remaining futures");
                        } catch (ExecutionException e10) {
                            if (this.f55483c) {
                                this.f55486f.f(e10.getCause());
                            }
                            int decrementAndGet2 = this.f55484d.decrementAndGet();
                            if (decrementAndGet2 < 0) {
                                z10 = false;
                            }
                            androidx.core.util.i.j(z10, "Less than 0 remaining futures");
                            if (decrementAndGet2 == 0) {
                                List<V> list2 = this.f55482b;
                                if (list2 != null) {
                                    aVar = this.f55486f;
                                    arrayList = new ArrayList(list2);
                                }
                            } else {
                                return;
                            }
                        }
                    } catch (RuntimeException e11) {
                        if (this.f55483c) {
                            this.f55486f.f(e11);
                        }
                        int decrementAndGet3 = this.f55484d.decrementAndGet();
                        if (decrementAndGet3 < 0) {
                            z10 = false;
                        }
                        androidx.core.util.i.j(z10, "Less than 0 remaining futures");
                        if (decrementAndGet3 == 0) {
                            List<V> list3 = this.f55482b;
                            if (list3 != null) {
                                aVar = this.f55486f;
                                arrayList = new ArrayList(list3);
                            }
                        } else {
                            return;
                        }
                    }
                } catch (Error e12) {
                    this.f55486f.f(e12);
                    int decrementAndGet4 = this.f55484d.decrementAndGet();
                    if (decrementAndGet4 < 0) {
                        z10 = false;
                    }
                    androidx.core.util.i.j(z10, "Less than 0 remaining futures");
                    if (decrementAndGet4 == 0) {
                        List<V> list4 = this.f55482b;
                        if (list4 != null) {
                            aVar = this.f55486f;
                            arrayList = new ArrayList(list4);
                        }
                    } else {
                        return;
                    }
                } catch (CancellationException unused) {
                    if (this.f55483c) {
                        cancel(false);
                    }
                    int decrementAndGet5 = this.f55484d.decrementAndGet();
                    if (decrementAndGet5 < 0) {
                        z10 = false;
                    }
                    androidx.core.util.i.j(z10, "Less than 0 remaining futures");
                    if (decrementAndGet5 == 0) {
                        List<V> list5 = this.f55482b;
                        if (list5 != null) {
                            aVar = this.f55486f;
                            arrayList = new ArrayList(list5);
                        }
                    } else {
                        return;
                    }
                }
                if (decrementAndGet == 0) {
                    List<V> list6 = this.f55482b;
                    if (list6 != null) {
                        aVar = this.f55486f;
                        arrayList = new ArrayList(list6);
                        aVar.c(arrayList);
                        return;
                    }
                    androidx.core.util.i.i(isDone());
                    return;
                }
                return;
            } catch (Throwable th2) {
                int decrementAndGet6 = this.f55484d.decrementAndGet();
                if (decrementAndGet6 < 0) {
                    z10 = false;
                }
                androidx.core.util.i.j(z10, "Less than 0 remaining futures");
                if (decrementAndGet6 == 0) {
                    List<V> list7 = this.f55482b;
                    if (list7 != null) {
                        this.f55486f.c(new ArrayList(list7));
                    } else {
                        androidx.core.util.i.i(isDone());
                    }
                }
                throw th2;
            }
        }
        androidx.core.util.i.j(this.f55483c, "Future was done before all dependencies completed");
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f55485e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f55485e.isDone();
    }
}
