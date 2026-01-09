package io.grpc.okhttp;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.common.base.o;
import io.grpc.internal.w1;
import io.grpc.okhttp.b;
import java.io.IOException;
import java.net.Socket;
import okio.b0;
import okio.e0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AsyncSink.java */
/* loaded from: classes5.dex */
public final class a implements b0 {

    /* renamed from: c  reason: collision with root package name */
    private final w1 f46336c;

    /* renamed from: d  reason: collision with root package name */
    private final b.a f46337d;

    /* renamed from: h  reason: collision with root package name */
    private b0 f46341h;

    /* renamed from: i  reason: collision with root package name */
    private Socket f46342i;

    /* renamed from: a  reason: collision with root package name */
    private final Object f46334a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final okio.e f46335b = new okio.e();

    /* renamed from: e  reason: collision with root package name */
    private boolean f46338e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f46339f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f46340g = false;

    /* compiled from: AsyncSink.java */
    /* renamed from: io.grpc.okhttp.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    class C0590a extends d {

        /* renamed from: b  reason: collision with root package name */
        final rj.b f46343b;

        C0590a() {
            super(a.this, null);
            this.f46343b = rj.c.e();
        }

        @Override // io.grpc.okhttp.a.d
        public void a() {
            rj.c.f("WriteRunnable.runWrite");
            rj.c.d(this.f46343b);
            okio.e eVar = new okio.e();
            try {
                synchronized (a.this.f46334a) {
                    eVar.write(a.this.f46335b, a.this.f46335b.k());
                    a.this.f46338e = false;
                }
                a.this.f46341h.write(eVar, eVar.C0());
            } finally {
                rj.c.h("WriteRunnable.runWrite");
            }
        }
    }

    /* compiled from: AsyncSink.java */
    /* loaded from: classes5.dex */
    class b extends d {

        /* renamed from: b  reason: collision with root package name */
        final rj.b f46345b;

        b() {
            super(a.this, null);
            this.f46345b = rj.c.e();
        }

        @Override // io.grpc.okhttp.a.d
        public void a() {
            rj.c.f("WriteRunnable.runFlush");
            rj.c.d(this.f46345b);
            okio.e eVar = new okio.e();
            try {
                synchronized (a.this.f46334a) {
                    eVar.write(a.this.f46335b, a.this.f46335b.C0());
                    a.this.f46339f = false;
                }
                a.this.f46341h.write(eVar, eVar.C0());
                a.this.f46341h.flush();
            } finally {
                rj.c.h("WriteRunnable.runFlush");
            }
        }
    }

    /* compiled from: AsyncSink.java */
    /* loaded from: classes5.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f46335b.close();
            try {
                if (a.this.f46341h != null) {
                    a.this.f46341h.close();
                }
            } catch (IOException e10) {
                a.this.f46337d.a(e10);
            }
            try {
                if (a.this.f46342i != null) {
                    a.this.f46342i.close();
                }
            } catch (IOException e11) {
                a.this.f46337d.a(e11);
            }
        }
    }

    /* compiled from: AsyncSink.java */
    /* loaded from: classes5.dex */
    private abstract class d implements Runnable {
        private d() {
        }

        public abstract void a();

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (a.this.f46341h != null) {
                    a();
                    return;
                }
                throw new IOException("Unable to perform write due to unavailable sink.");
            } catch (Exception e10) {
                a.this.f46337d.a(e10);
            }
        }

        /* synthetic */ d(a aVar, C0590a c0590a) {
            this();
        }
    }

    private a(w1 w1Var, b.a aVar) {
        this.f46336c = (w1) o.o(w1Var, "executor");
        this.f46337d = (b.a) o.o(aVar, "exceptionHandler");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a s(w1 w1Var, b.a aVar) {
        return new a(w1Var, aVar);
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f46340g) {
            return;
        }
        this.f46340g = true;
        this.f46336c.execute(new c());
    }

    @Override // okio.b0, java.io.Flushable
    public void flush() {
        if (!this.f46340g) {
            rj.c.f("AsyncSink.flush");
            try {
                synchronized (this.f46334a) {
                    if (this.f46339f) {
                        return;
                    }
                    this.f46339f = true;
                    this.f46336c.execute(new b());
                    return;
                }
            } finally {
                rj.c.h("AsyncSink.flush");
            }
        }
        throw new IOException("closed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(b0 b0Var, Socket socket) {
        boolean z10;
        if (this.f46341h == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        o.u(z10, "AsyncSink's becomeConnected should only be called once.");
        this.f46341h = (b0) o.o(b0Var, "sink");
        this.f46342i = (Socket) o.o(socket, "socket");
    }

    @Override // okio.b0
    public e0 timeout() {
        return e0.NONE;
    }

    @Override // okio.b0
    public void write(okio.e eVar, long j10) {
        o.o(eVar, BoxEvent.FIELD_SOURCE);
        if (!this.f46340g) {
            rj.c.f("AsyncSink.write");
            try {
                synchronized (this.f46334a) {
                    this.f46335b.write(eVar, j10);
                    if (!this.f46338e && !this.f46339f && this.f46335b.k() > 0) {
                        this.f46338e = true;
                        this.f46336c.execute(new C0590a());
                        return;
                    }
                    return;
                }
            } finally {
                rj.c.h("AsyncSink.write");
            }
        }
        throw new IOException("closed");
    }
}
