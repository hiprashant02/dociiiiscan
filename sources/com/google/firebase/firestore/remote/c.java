package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.firestore.util.Logger;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.p0;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import wc.o;
/* compiled from: AbstractStream.java */
/* loaded from: classes2.dex */
public abstract class c<ReqT, RespT, CallbackT extends wc.o> {

    /* renamed from: n */
    private static final long f19158n;

    /* renamed from: o */
    private static final long f19159o;

    /* renamed from: p */
    private static final long f19160p;

    /* renamed from: q */
    private static final long f19161q;

    /* renamed from: r */
    private static final long f19162r;

    /* renamed from: a */
    private AsyncQueue.b f19163a;

    /* renamed from: b */
    private AsyncQueue.b f19164b;

    /* renamed from: c */
    private final o f19165c;

    /* renamed from: d */
    private final MethodDescriptor<ReqT, RespT> f19166d;

    /* renamed from: f */
    private final AsyncQueue f19168f;

    /* renamed from: g */
    private final AsyncQueue.TimerId f19169g;

    /* renamed from: h */
    private final AsyncQueue.TimerId f19170h;

    /* renamed from: k */
    private io.grpc.f<ReqT, RespT> f19173k;

    /* renamed from: l */
    final com.google.firebase.firestore.util.c f19174l;

    /* renamed from: m */
    final CallbackT f19175m;

    /* renamed from: i */
    private Stream$State f19171i = Stream$State.Initial;

    /* renamed from: j */
    private long f19172j = 0;

    /* renamed from: e */
    private final c<ReqT, RespT, CallbackT>.b f19167e = new b();

    /* compiled from: AbstractStream.java */
    /* loaded from: classes2.dex */
    public class a {

        /* renamed from: a */
        private final long f19176a;

        a(long j10) {
            c.this = r1;
            this.f19176a = j10;
        }

        void a(Runnable runnable) {
            c.this.f19168f.p();
            if (c.this.f19172j == this.f19176a) {
                runnable.run();
            } else {
                Logger.a(c.this.getClass().getSimpleName(), "stream callback skipped by CloseGuardedRunner.", new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbstractStream.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        b() {
            c.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.j();
        }
    }

    /* compiled from: AbstractStream.java */
    /* renamed from: com.google.firebase.firestore.remote.c$c */
    /* loaded from: classes2.dex */
    public class C0363c implements q<RespT> {

        /* renamed from: a */
        private final c<ReqT, RespT, CallbackT>.a f19179a;

        C0363c(c<ReqT, RespT, CallbackT>.a aVar) {
            c.this = r1;
            this.f19179a = aVar;
        }

        public /* synthetic */ void i(Status status) {
            if (status.o()) {
                Logger.a(c.this.getClass().getSimpleName(), "(%x) Stream closed.", Integer.valueOf(System.identityHashCode(c.this)));
            } else {
                Logger.d(c.this.getClass().getSimpleName(), "(%x) Stream closed with status: %s.", Integer.valueOf(System.identityHashCode(c.this)), status);
            }
            c.this.k(status);
        }

        public /* synthetic */ void j(p0 p0Var) {
            if (Logger.c()) {
                HashMap hashMap = new HashMap();
                for (String str : p0Var.j()) {
                    if (k.f19203e.contains(str.toLowerCase(Locale.ENGLISH))) {
                        hashMap.put(str, (String) p0Var.g(p0.g.e(str, p0.f46499e)));
                    }
                }
                if (!hashMap.isEmpty()) {
                    Logger.a(c.this.getClass().getSimpleName(), "(%x) Stream received headers: %s", Integer.valueOf(System.identityHashCode(c.this)), hashMap);
                }
            }
        }

        public /* synthetic */ void k(Object obj) {
            if (Logger.c()) {
                Logger.a(c.this.getClass().getSimpleName(), "(%x) Stream received: %s", Integer.valueOf(System.identityHashCode(c.this)), obj);
            }
            c.this.r(obj);
        }

        public /* synthetic */ void l() {
            Logger.a(c.this.getClass().getSimpleName(), "(%x) Stream is open", Integer.valueOf(System.identityHashCode(c.this)));
            c.this.s();
        }

        @Override // com.google.firebase.firestore.remote.q
        public void a(Status status) {
            this.f19179a.a(new e(this, status));
        }

        @Override // com.google.firebase.firestore.remote.q
        public void b() {
            this.f19179a.a(new d(this));
        }

        @Override // com.google.firebase.firestore.remote.q
        public void c(p0 p0Var) {
            this.f19179a.a(new g(this, p0Var));
        }

        @Override // com.google.firebase.firestore.remote.q
        public void d(RespT respt) {
            this.f19179a.a(new f(this, respt));
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f19158n = timeUnit.toMillis(1L);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        f19159o = timeUnit2.toMillis(1L);
        f19160p = timeUnit2.toMillis(1L);
        f19161q = timeUnit.toMillis(10L);
        f19162r = timeUnit.toMillis(10L);
    }

    public c(o oVar, MethodDescriptor<ReqT, RespT> methodDescriptor, AsyncQueue asyncQueue, AsyncQueue.TimerId timerId, AsyncQueue.TimerId timerId2, AsyncQueue.TimerId timerId3, CallbackT callbackt) {
        this.f19165c = oVar;
        this.f19166d = methodDescriptor;
        this.f19168f = asyncQueue;
        this.f19169g = timerId2;
        this.f19170h = timerId3;
        this.f19175m = callbackt;
        this.f19174l = new com.google.firebase.firestore.util.c(asyncQueue, timerId, f19158n, 1.5d, f19159o);
    }

    private void g() {
        AsyncQueue.b bVar = this.f19163a;
        if (bVar != null) {
            bVar.c();
            this.f19163a = null;
        }
    }

    private void h() {
        AsyncQueue.b bVar = this.f19164b;
        if (bVar != null) {
            bVar.c();
            this.f19164b = null;
        }
    }

    private void i(Stream$State stream$State, Status status) {
        boolean z10;
        xc.b.d(n(), "Only started streams should be closed.", new Object[0]);
        Stream$State stream$State2 = Stream$State.Error;
        if (stream$State != stream$State2 && !status.o()) {
            z10 = false;
        } else {
            z10 = true;
        }
        xc.b.d(z10, "Can't provide an error when not in an error state.", new Object[0]);
        this.f19168f.p();
        if (k.d(status)) {
            xc.w.o(new IllegalStateException("The Cloud Firestore client failed to establish a secure connection. This is likely a problem with your app, rather than with Cloud Firestore itself. See https://bit.ly/2XFpdma for instructions on how to enable TLS on Android 4.x devices.", status.l()));
        }
        h();
        g();
        this.f19174l.c();
        this.f19172j++;
        Status.Code m10 = status.m();
        if (m10 == Status.Code.OK) {
            this.f19174l.f();
        } else if (m10 == Status.Code.RESOURCE_EXHAUSTED) {
            Logger.a(getClass().getSimpleName(), "(%x) Using maximum backoff delay to prevent overloading the backend.", Integer.valueOf(System.identityHashCode(this)));
            this.f19174l.g();
        } else if (m10 == Status.Code.UNAUTHENTICATED && this.f19171i != Stream$State.Healthy) {
            this.f19165c.d();
        } else if (m10 == Status.Code.UNAVAILABLE && ((status.l() instanceof UnknownHostException) || (status.l() instanceof ConnectException))) {
            this.f19174l.h(f19162r);
        }
        if (stream$State != stream$State2) {
            Logger.a(getClass().getSimpleName(), "(%x) Performing stream teardown", Integer.valueOf(System.identityHashCode(this)));
            w();
        }
        if (this.f19173k != null) {
            if (status.o()) {
                Logger.a(getClass().getSimpleName(), "(%x) Closing stream client-side", Integer.valueOf(System.identityHashCode(this)));
                this.f19173k.b();
            }
            this.f19173k = null;
        }
        this.f19171i = stream$State;
        this.f19175m.a(status);
    }

    public void j() {
        if (m()) {
            i(Stream$State.Initial, Status.f45239f);
        }
    }

    public /* synthetic */ void o() {
        if (m()) {
            this.f19171i = Stream$State.Healthy;
        }
    }

    public /* synthetic */ void p() {
        boolean z10;
        Stream$State stream$State = this.f19171i;
        if (stream$State == Stream$State.Backoff) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "State should still be backoff but was %s", stream$State);
        this.f19171i = Stream$State.Initial;
        u();
        xc.b.d(n(), "Stream should have started", new Object[0]);
    }

    public void s() {
        this.f19171i = Stream$State.Open;
        this.f19175m.b();
        if (this.f19163a == null) {
            this.f19163a = this.f19168f.h(this.f19170h, f19161q, new com.google.firebase.firestore.remote.b(this));
        }
    }

    private void t() {
        boolean z10;
        if (this.f19171i == Stream$State.Error) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Should only perform backoff in an error state", new Object[0]);
        this.f19171i = Stream$State.Backoff;
        this.f19174l.b(new com.google.firebase.firestore.remote.a(this));
    }

    void k(Status status) {
        xc.b.d(n(), "Can't handle server close on non-started stream!", new Object[0]);
        i(Stream$State.Error, status);
    }

    public void l() {
        xc.b.d(!n(), "Can only inhibit backoff after in a stopped state", new Object[0]);
        this.f19168f.p();
        this.f19171i = Stream$State.Initial;
        this.f19174l.f();
    }

    public boolean m() {
        this.f19168f.p();
        Stream$State stream$State = this.f19171i;
        if (stream$State != Stream$State.Open && stream$State != Stream$State.Healthy) {
            return false;
        }
        return true;
    }

    public boolean n() {
        this.f19168f.p();
        Stream$State stream$State = this.f19171i;
        if (stream$State != Stream$State.Starting && stream$State != Stream$State.Backoff && !m()) {
            return false;
        }
        return true;
    }

    public void q() {
        if (m() && this.f19164b == null) {
            this.f19164b = this.f19168f.h(this.f19169g, f19160p, this.f19167e);
        }
    }

    public abstract void r(RespT respt);

    public void u() {
        boolean z10;
        boolean z11;
        this.f19168f.p();
        boolean z12 = true;
        if (this.f19173k == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Last call still set", new Object[0]);
        if (this.f19164b == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        xc.b.d(z11, "Idle timer still set", new Object[0]);
        Stream$State stream$State = this.f19171i;
        if (stream$State == Stream$State.Error) {
            t();
            return;
        }
        if (stream$State != Stream$State.Initial) {
            z12 = false;
        }
        xc.b.d(z12, "Already started", new Object[0]);
        this.f19173k = this.f19165c.g(this.f19166d, new C0363c(new a(this.f19172j)));
        this.f19171i = Stream$State.Starting;
    }

    public void v() {
        if (n()) {
            i(Stream$State.Initial, Status.f45239f);
        }
    }

    public void x(ReqT reqt) {
        this.f19168f.p();
        Logger.a(getClass().getSimpleName(), "(%x) Stream sending: %s", Integer.valueOf(System.identityHashCode(this)), reqt);
        h();
        this.f19173k.d(reqt);
    }

    protected void w() {
    }
}
