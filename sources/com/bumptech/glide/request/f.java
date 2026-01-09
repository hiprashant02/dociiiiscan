package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.ironsource.b9;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import t3.l;
/* compiled from: RequestFutureTarget.java */
/* loaded from: classes.dex */
public class f<R> implements d<R>, g<R> {

    /* renamed from: k  reason: collision with root package name */
    private static final a f9996k = new a();

    /* renamed from: a  reason: collision with root package name */
    private final int f9997a;

    /* renamed from: b  reason: collision with root package name */
    private final int f9998b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f9999c;

    /* renamed from: d  reason: collision with root package name */
    private final a f10000d;

    /* renamed from: e  reason: collision with root package name */
    private R f10001e;

    /* renamed from: f  reason: collision with root package name */
    private e f10002f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10003g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f10004h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f10005i;

    /* renamed from: j  reason: collision with root package name */
    private GlideException f10006j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestFutureTarget.java */
    /* loaded from: classes.dex */
    public static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j10) {
            obj.wait(j10);
        }
    }

    public f(int i10, int i11) {
        this(i10, i11, true, f9996k);
    }

    private synchronized R k(Long l10) {
        if (this.f9999c && !isDone()) {
            l.a();
        }
        if (!this.f10003g) {
            if (!this.f10005i) {
                if (this.f10004h) {
                    return this.f10001e;
                }
                if (l10 == null) {
                    this.f10000d.b(this, 0L);
                } else if (l10.longValue() > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long longValue = l10.longValue() + currentTimeMillis;
                    while (!isDone() && currentTimeMillis < longValue) {
                        this.f10000d.b(this, longValue - currentTimeMillis);
                        currentTimeMillis = System.currentTimeMillis();
                    }
                }
                if (!Thread.interrupted()) {
                    if (!this.f10005i) {
                        if (!this.f10003g) {
                            if (this.f10004h) {
                                return this.f10001e;
                            }
                            throw new TimeoutException();
                        }
                        throw new CancellationException();
                    }
                    throw new ExecutionException(this.f10006j);
                }
                throw new InterruptedException();
            }
            throw new ExecutionException(this.f10006j);
        }
        throw new CancellationException();
    }

    @Override // q3.h
    public synchronized void a(R r10, r3.f<? super R> fVar) {
    }

    @Override // com.bumptech.glide.request.g
    public synchronized boolean b(R r10, Object obj, q3.h<R> hVar, DataSource dataSource, boolean z10) {
        this.f10004h = true;
        this.f10001e = r10;
        this.f10000d.a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.g
    public synchronized boolean c(GlideException glideException, Object obj, q3.h<R> hVar, boolean z10) {
        this.f10005i = true;
        this.f10006j = glideException;
        this.f10000d.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.f10003g = true;
            this.f10000d.a(this);
            e eVar = null;
            if (z10) {
                e eVar2 = this.f10002f;
                this.f10002f = null;
                eVar = eVar2;
            }
            if (eVar != null) {
                eVar.clear();
            }
            return true;
        }
    }

    @Override // q3.h
    public synchronized e e() {
        return this.f10002f;
    }

    @Override // java.util.concurrent.Future
    public R get() {
        try {
            return k(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // q3.h
    public synchronized void h(e eVar) {
        this.f10002f = eVar;
    }

    @Override // q3.h
    public synchronized void i(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f10003g;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        boolean z10;
        if (!this.f10003g && !this.f10004h) {
            if (!this.f10005i) {
                z10 = false;
            }
        }
        z10 = true;
        return z10;
    }

    @Override // q3.h
    public void j(q3.g gVar) {
        gVar.e(this.f9997a, this.f9998b);
    }

    public String toString() {
        e eVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            eVar = null;
            if (this.f10003g) {
                str = "CANCELLED";
            } else if (this.f10005i) {
                str = "FAILURE";
            } else if (this.f10004h) {
                str = "SUCCESS";
            } else {
                str = "PENDING";
                eVar = this.f10002f;
            }
        }
        if (eVar != null) {
            return str2 + str + ", request=[" + eVar + "]]";
        }
        return str2 + str + b9.i.f23668e;
    }

    f(int i10, int i11, boolean z10, a aVar) {
        this.f9997a = i10;
        this.f9998b = i11;
        this.f9999c = z10;
        this.f10000d = aVar;
    }

    @Override // java.util.concurrent.Future
    public R get(long j10, TimeUnit timeUnit) {
        return k(Long.valueOf(timeUnit.toMillis(j10)));
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
    }

    @Override // q3.h
    public void d(Drawable drawable) {
    }

    @Override // q3.h
    public void f(Drawable drawable) {
    }

    @Override // q3.h
    public void g(q3.g gVar) {
    }
}
