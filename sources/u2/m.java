package u2;

import android.os.SystemClock;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.android.volley.f;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* compiled from: RequestFuture.java */
/* loaded from: classes.dex */
public class m<T> implements Future<T>, f.b<T>, f.a {

    /* renamed from: a  reason: collision with root package name */
    private Request<?> f53316a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f53317b = false;

    /* renamed from: c  reason: collision with root package name */
    private T f53318c;

    /* renamed from: d  reason: collision with root package name */
    private VolleyError f53319d;

    private m() {
    }

    private synchronized T c(Long l10) {
        if (this.f53319d == null) {
            if (this.f53317b) {
                return this.f53318c;
            }
            if (l10 == null) {
                while (!isDone()) {
                    wait(0L);
                }
            } else if (l10.longValue() > 0) {
                long uptimeMillis = SystemClock.uptimeMillis();
                long longValue = l10.longValue() + uptimeMillis;
                while (!isDone() && uptimeMillis < longValue) {
                    wait(longValue - uptimeMillis);
                    uptimeMillis = SystemClock.uptimeMillis();
                }
            }
            if (this.f53319d == null) {
                if (this.f53317b) {
                    return this.f53318c;
                }
                throw new TimeoutException();
            }
            throw new ExecutionException(this.f53319d);
        }
        throw new ExecutionException(this.f53319d);
    }

    public static <E> m<E> d() {
        return new m<>();
    }

    @Override // com.android.volley.f.b
    public synchronized void a(T t10) {
        this.f53317b = true;
        this.f53318c = t10;
        notifyAll();
    }

    @Override // com.android.volley.f.a
    public synchronized void b(VolleyError volleyError) {
        this.f53319d = volleyError;
        notifyAll();
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean cancel(boolean z10) {
        if (this.f53316a == null) {
            return false;
        }
        if (isDone()) {
            return false;
        }
        this.f53316a.c();
        return true;
    }

    @Override // java.util.concurrent.Future
    public T get() {
        try {
            return c(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        Request<?> request = this.f53316a;
        if (request == null) {
            return false;
        }
        return request.A();
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        boolean z10;
        if (!this.f53317b && this.f53319d == null) {
            if (!isCancelled()) {
                z10 = false;
            }
        }
        z10 = true;
        return z10;
    }

    @Override // java.util.concurrent.Future
    public T get(long j10, TimeUnit timeUnit) {
        return c(Long.valueOf(TimeUnit.MILLISECONDS.convert(j10, timeUnit)));
    }
}
