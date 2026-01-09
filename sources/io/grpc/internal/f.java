package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.grpc.internal.MessageDeframer;
import io.grpc.internal.d2;
import io.grpc.internal.g;
import java.io.Closeable;
import java.io.InputStream;
/* compiled from: ApplicationThreadDeframer.java */
/* loaded from: classes5.dex */
public class f implements x {

    /* renamed from: a  reason: collision with root package name */
    private final MessageDeframer.b f45707a;

    /* renamed from: b  reason: collision with root package name */
    private final io.grpc.internal.g f45708b;

    /* renamed from: c  reason: collision with root package name */
    private final MessageDeframer f45709c;

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes5.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f45710a;

        a(int i10) {
            this.f45710a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.this.f45709c.isClosed()) {
                return;
            }
            try {
                f.this.f45709c.b(this.f45710a);
            } catch (Throwable th2) {
                f.this.f45708b.c(th2);
                f.this.f45709c.close();
            }
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes5.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o1 f45712a;

        b(o1 o1Var) {
            this.f45712a = o1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f.this.f45709c.f(this.f45712a);
            } catch (Throwable th2) {
                f.this.f45708b.c(th2);
                f.this.f45709c.close();
            }
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes5.dex */
    class c implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o1 f45714a;

        c(o1 o1Var) {
            this.f45714a = o1Var;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f45714a.close();
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes5.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f45709c.k();
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes5.dex */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f45709c.close();
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* renamed from: io.grpc.internal.f$f  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private class C0586f extends g implements Closeable {

        /* renamed from: d  reason: collision with root package name */
        private final Closeable f45718d;

        public C0586f(Runnable runnable, Closeable closeable) {
            super(f.this, runnable, null);
            this.f45718d = closeable;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f45718d.close();
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes5.dex */
    private class g implements d2.a {

        /* renamed from: a  reason: collision with root package name */
        private final Runnable f45720a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f45721b;

        /* synthetic */ g(f fVar, Runnable runnable, a aVar) {
            this(runnable);
        }

        private void b() {
            if (!this.f45721b) {
                this.f45720a.run();
                this.f45721b = true;
            }
        }

        @Override // io.grpc.internal.d2.a
        public InputStream next() {
            b();
            return f.this.f45708b.f();
        }

        private g(Runnable runnable) {
            this.f45721b = false;
            this.f45720a = runnable;
        }
    }

    /* compiled from: ApplicationThreadDeframer.java */
    /* loaded from: classes5.dex */
    interface h extends g.d {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(MessageDeframer.b bVar, h hVar, MessageDeframer messageDeframer) {
        a2 a2Var = new a2((MessageDeframer.b) com.google.common.base.o.o(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER));
        this.f45707a = a2Var;
        io.grpc.internal.g gVar = new io.grpc.internal.g(a2Var, hVar);
        this.f45708b = gVar;
        messageDeframer.y(gVar);
        this.f45709c = messageDeframer;
    }

    @Override // io.grpc.internal.x
    public void b(int i10) {
        this.f45707a.a(new g(this, new a(i10), null));
    }

    @Override // io.grpc.internal.x
    public void c(int i10) {
        this.f45709c.c(i10);
    }

    @Override // io.grpc.internal.x, java.lang.AutoCloseable
    public void close() {
        this.f45709c.T();
        this.f45707a.a(new g(this, new e(), null));
    }

    @Override // io.grpc.internal.x
    public void d(io.grpc.r rVar) {
        this.f45709c.d(rVar);
    }

    @Override // io.grpc.internal.x
    public void f(o1 o1Var) {
        this.f45707a.a(new C0586f(new b(o1Var), new c(o1Var)));
    }

    @Override // io.grpc.internal.x
    public void k() {
        this.f45707a.a(new g(this, new d(), null));
    }
}
