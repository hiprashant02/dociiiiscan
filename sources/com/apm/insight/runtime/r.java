package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
/* compiled from: ThreadWithHandler.java */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    private final HandlerThread f9272a;

    /* renamed from: d  reason: collision with root package name */
    private volatile Handler f9275d;

    /* renamed from: b  reason: collision with root package name */
    private final Queue<c> f9273b = new ConcurrentLinkedQueue();

    /* renamed from: c  reason: collision with root package name */
    private final Queue<Message> f9274c = new ConcurrentLinkedQueue();

    /* renamed from: e  reason: collision with root package name */
    private final Object f9276e = new Object();

    /* compiled from: ThreadWithHandler.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            while (!r.this.f9274c.isEmpty()) {
                if (r.this.f9275d != null) {
                    try {
                        r.this.f9275d.sendMessageAtFrontOfQueue((Message) r.this.f9274c.poll());
                    } catch (Throwable unused) {
                    }
                }
            }
            while (!r.this.f9273b.isEmpty()) {
                c cVar = (c) r.this.f9273b.poll();
                if (r.this.f9275d != null) {
                    try {
                        r.this.f9275d.sendMessageAtTime(cVar.f9281a, cVar.f9282b);
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    /* compiled from: ThreadWithHandler.java */
    /* loaded from: classes.dex */
    class b extends HandlerThread {

        /* renamed from: a  reason: collision with root package name */
        private volatile int f9278a;

        /* renamed from: b  reason: collision with root package name */
        private volatile boolean f9279b;

        b(String str) {
            super(str);
            this.f9278a = 0;
            this.f9279b = false;
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (r.this.f9276e) {
                r.this.f9275d = new Handler();
            }
            r.this.f9275d.post(new a());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th2) {
                    try {
                        com.apm.insight.b.f.a(com.apm.insight.e.g()).a().c();
                        if (this.f9278a < 5) {
                            com.apm.insight.c.a();
                            k.a(th2, "NPTH_CATCH");
                        } else if (!this.f9279b) {
                            this.f9279b = true;
                            com.apm.insight.c.a();
                            k.a(new RuntimeException(), "NPTH_ERR_MAX");
                        }
                        this.f9278a++;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadWithHandler.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        Message f9281a;

        /* renamed from: b  reason: collision with root package name */
        long f9282b;

        c(Message message, long j10) {
            this.f9281a = message;
            this.f9282b = j10;
        }
    }

    static {
        new Object() { // from class: com.apm.insight.runtime.r.1
        };
        new Object() { // from class: com.apm.insight.runtime.r.2
        };
    }

    public r(String str) {
        this.f9272a = new b(str);
    }

    public final void b() {
        this.f9272a.start();
    }

    public final HandlerThread c() {
        return this.f9272a;
    }

    private Message b(Runnable runnable) {
        return Message.obtain(this.f9275d, runnable);
    }

    public final Handler a() {
        return this.f9275d;
    }

    private boolean b(Message message, long j10) {
        if (this.f9275d == null) {
            synchronized (this.f9276e) {
                if (this.f9275d == null) {
                    this.f9273b.add(new c(message, j10));
                    return true;
                }
            }
        }
        try {
            return this.f9275d.sendMessageAtTime(message, j10);
        } catch (Throwable unused) {
            return true;
        }
    }

    public final boolean a(Runnable runnable) {
        return a(b(runnable), 0L);
    }

    public final boolean a(Runnable runnable, long j10) {
        return a(b(runnable), j10);
    }

    private boolean a(Message message, long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        return b(message, SystemClock.uptimeMillis() + j10);
    }
}
