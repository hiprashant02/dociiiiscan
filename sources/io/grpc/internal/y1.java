package io.grpc.internal;

import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* compiled from: SharedResourceHolder.java */
/* loaded from: classes5.dex */
public final class y1 {

    /* renamed from: d  reason: collision with root package name */
    private static final y1 f46205d = new y1(new a());

    /* renamed from: a  reason: collision with root package name */
    private final IdentityHashMap<d<?>, c> f46206a = new IdentityHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final e f46207b;

    /* renamed from: c  reason: collision with root package name */
    private ScheduledExecutorService f46208c;

    /* compiled from: SharedResourceHolder.java */
    /* loaded from: classes5.dex */
    class a implements e {
        a() {
        }

        @Override // io.grpc.internal.y1.e
        public ScheduledExecutorService a() {
            return Executors.newSingleThreadScheduledExecutor(GrpcUtil.i("grpc-shared-destroyer-%d", true));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SharedResourceHolder.java */
    /* loaded from: classes5.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f46209a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f46210b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f46211c;

        b(c cVar, d dVar, Object obj) {
            this.f46209a = cVar;
            this.f46210b = dVar;
            this.f46211c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (y1.this) {
                if (this.f46209a.f46214b == 0) {
                    this.f46210b.b(this.f46211c);
                    y1.this.f46206a.remove(this.f46210b);
                    if (y1.this.f46206a.isEmpty()) {
                        y1.this.f46208c.shutdown();
                        y1.this.f46208c = null;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SharedResourceHolder.java */
    /* loaded from: classes5.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final Object f46213a;

        /* renamed from: b  reason: collision with root package name */
        int f46214b;

        /* renamed from: c  reason: collision with root package name */
        ScheduledFuture<?> f46215c;

        c(Object obj) {
            this.f46213a = obj;
        }
    }

    /* compiled from: SharedResourceHolder.java */
    /* loaded from: classes5.dex */
    public interface d<T> {
        void b(T t10);

        T create();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SharedResourceHolder.java */
    /* loaded from: classes5.dex */
    public interface e {
        ScheduledExecutorService a();
    }

    y1(e eVar) {
        this.f46207b = eVar;
    }

    public static <T> T d(d<T> dVar) {
        return (T) f46205d.e(dVar);
    }

    public static <T> T f(d<T> dVar, T t10) {
        return (T) f46205d.g(dVar, t10);
    }

    synchronized <T> T e(d<T> dVar) {
        c cVar;
        cVar = this.f46206a.get(dVar);
        if (cVar == null) {
            cVar = new c(dVar.create());
            this.f46206a.put(dVar, cVar);
        }
        ScheduledFuture<?> scheduledFuture = cVar.f46215c;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            cVar.f46215c = null;
        }
        cVar.f46214b++;
        return (T) cVar.f46213a;
    }

    synchronized <T> T g(d<T> dVar, T t10) {
        boolean z10;
        boolean z11;
        c cVar = this.f46206a.get(dVar);
        if (cVar != null) {
            boolean z12 = false;
            if (t10 == cVar.f46213a) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.e(z10, "Releasing the wrong instance");
            if (cVar.f46214b > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            com.google.common.base.o.u(z11, "Refcount has already reached zero");
            int i10 = cVar.f46214b - 1;
            cVar.f46214b = i10;
            if (i10 == 0) {
                if (cVar.f46215c == null) {
                    z12 = true;
                }
                com.google.common.base.o.u(z12, "Destroy task already scheduled");
                if (this.f46208c == null) {
                    this.f46208c = this.f46207b.a();
                }
                cVar.f46215c = this.f46208c.schedule(new y0(new b(cVar, dVar, t10)), 1L, TimeUnit.SECONDS);
            }
        } else {
            throw new IllegalArgumentException("No cached instance found for " + dVar);
        }
        return null;
    }
}
