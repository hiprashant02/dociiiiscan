package com.vungle.ads.internal.executor;

import com.vungle.ads.internal.util.o;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: FutureResult.kt */
/* loaded from: classes5.dex */
public final class b<T> implements Future<T> {
    public static final a Companion = new a(null);
    private static final String TAG = b.class.getSimpleName();
    private final Future<T> future;

    /* compiled from: FutureResult.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final String getTAG() {
            return b.TAG;
        }
    }

    public b(Future<T> future) {
        this.future = future;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        Future<T> future = this.future;
        if (future != null) {
            return future.cancel(z10);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public T get() {
        try {
            Future<T> future = this.future;
            if (future != null) {
                return future.get();
            }
            return null;
        } catch (InterruptedException unused) {
            o.a aVar = o.Companion;
            String TAG2 = TAG;
            r.f(TAG2, "TAG");
            aVar.w(TAG2, "future.get() Interrupted on Thread " + Thread.currentThread().getName());
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e10) {
            o.a aVar2 = o.Companion;
            String TAG3 = TAG;
            r.f(TAG3, "TAG");
            aVar2.e(TAG3, "error on execution", e10);
            return null;
        }
    }

    public final Future<T> getFuture() {
        return this.future;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        Future<T> future = this.future;
        if (future != null) {
            return future.isCancelled();
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Future<T> future = this.future;
        if (future != null) {
            return future.isDone();
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public T get(long j10, TimeUnit unit) {
        r.g(unit, "unit");
        try {
            Future<T> future = this.future;
            if (future != null) {
                return future.get(j10, unit);
            }
            return null;
        } catch (InterruptedException unused) {
            o.a aVar = o.Companion;
            String TAG2 = TAG;
            r.f(TAG2, "TAG");
            aVar.w(TAG2, "future.get() Interrupted on Thread " + Thread.currentThread().getName());
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e10) {
            o.a aVar2 = o.Companion;
            String TAG3 = TAG;
            r.f(TAG3, "TAG");
            aVar2.e(TAG3, "error on execution", e10);
            return null;
        } catch (TimeoutException e11) {
            o.a aVar3 = o.Companion;
            String TAG4 = TAG;
            r.f(TAG4, "TAG");
            aVar3.e(TAG4, "error on timeout", e11);
            r.f(TAG4, "TAG");
            aVar3.w(TAG4, "future.get() Timeout on Thread " + Thread.currentThread().getName());
            return null;
        }
    }
}
