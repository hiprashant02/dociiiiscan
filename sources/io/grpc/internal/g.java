package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.grpc.internal.MessageDeframer;
import io.grpc.internal.d2;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ApplicationThreadDeframerListener.java */
/* loaded from: classes5.dex */
public final class g implements MessageDeframer.b {

    /* renamed from: a  reason: collision with root package name */
    private final d f45743a;

    /* renamed from: b  reason: collision with root package name */
    private final MessageDeframer.b f45744b;

    /* renamed from: c  reason: collision with root package name */
    private final Queue<InputStream> f45745c = new ArrayDeque();

    /* compiled from: ApplicationThreadDeframerListener.java */
    /* loaded from: classes5.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f45746a;

        a(int i10) {
            this.f45746a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f45744b.b(this.f45746a);
        }
    }

    /* compiled from: ApplicationThreadDeframerListener.java */
    /* loaded from: classes5.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f45748a;

        b(boolean z10) {
            this.f45748a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f45744b.d(this.f45748a);
        }
    }

    /* compiled from: ApplicationThreadDeframerListener.java */
    /* loaded from: classes5.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Throwable f45750a;

        c(Throwable th2) {
            this.f45750a = th2;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f45744b.c(this.f45750a);
        }
    }

    /* compiled from: ApplicationThreadDeframerListener.java */
    /* loaded from: classes5.dex */
    public interface d {
        void e(Runnable runnable);
    }

    public g(MessageDeframer.b bVar, d dVar) {
        this.f45744b = (MessageDeframer.b) com.google.common.base.o.o(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f45743a = (d) com.google.common.base.o.o(dVar, "transportExecutor");
    }

    @Override // io.grpc.internal.MessageDeframer.b
    public void a(d2.a aVar) {
        while (true) {
            InputStream next = aVar.next();
            if (next != null) {
                this.f45745c.add(next);
            } else {
                return;
            }
        }
    }

    @Override // io.grpc.internal.MessageDeframer.b
    public void b(int i10) {
        this.f45743a.e(new a(i10));
    }

    @Override // io.grpc.internal.MessageDeframer.b
    public void c(Throwable th2) {
        this.f45743a.e(new c(th2));
    }

    @Override // io.grpc.internal.MessageDeframer.b
    public void d(boolean z10) {
        this.f45743a.e(new b(z10));
    }

    public InputStream f() {
        return this.f45745c.poll();
    }
}
