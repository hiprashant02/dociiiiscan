package z;

import androidx.camera.core.n1;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ImmediateFuture.java */
/* loaded from: classes.dex */
public abstract class o<V> implements com.google.common.util.concurrent.f<V> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImmediateFuture.java */
    /* loaded from: classes.dex */
    public static class a<V> extends o<V> {

        /* renamed from: a  reason: collision with root package name */
        private final Throwable f55478a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Throwable th2) {
            this.f55478a = th2;
        }

        @Override // z.o, java.util.concurrent.Future
        public V get() {
            throw new ExecutionException(this.f55478a);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f55478a + "]]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImmediateFuture.java */
    /* loaded from: classes.dex */
    public static final class b<V> extends a<V> implements ScheduledFuture<V> {
        /* JADX INFO: Access modifiers changed from: package-private */
        public b(Throwable th2) {
            super(th2);
        }

        @Override // java.lang.Comparable
        /* renamed from: b */
        public int compareTo(Delayed delayed) {
            return -1;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImmediateFuture.java */
    /* loaded from: classes.dex */
    public static final class c<V> extends o<V> {

        /* renamed from: b  reason: collision with root package name */
        static final o<Object> f55479b = new c(null);

        /* renamed from: a  reason: collision with root package name */
        private final V f55480a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(V v10) {
            this.f55480a = v10;
        }

        @Override // z.o, java.util.concurrent.Future
        public V get() {
            return this.f55480a;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f55480a + "]]";
        }
    }

    o() {
    }

    public static <V> com.google.common.util.concurrent.f<V> a() {
        return c.f55479b;
    }

    @Override // com.google.common.util.concurrent.f
    public void addListener(Runnable runnable, Executor executor) {
        androidx.core.util.i.g(runnable);
        androidx.core.util.i.g(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            n1.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public abstract V get();

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        androidx.core.util.i.g(timeUnit);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}
