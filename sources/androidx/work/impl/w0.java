package androidx.work.impl;

import android.content.Context;
import androidx.work.WorkInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.m;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
/* compiled from: WorkerWrapper.java */
/* loaded from: classes.dex */
public class w0 implements Runnable {

    /* renamed from: s  reason: collision with root package name */
    static final String f7270s = androidx.work.n.i("WorkerWrapper");

    /* renamed from: a  reason: collision with root package name */
    Context f7271a;

    /* renamed from: b  reason: collision with root package name */
    private final String f7272b;

    /* renamed from: c  reason: collision with root package name */
    private WorkerParameters.a f7273c;

    /* renamed from: d  reason: collision with root package name */
    i2.u f7274d;

    /* renamed from: e  reason: collision with root package name */
    androidx.work.m f7275e;

    /* renamed from: f  reason: collision with root package name */
    k2.b f7276f;

    /* renamed from: h  reason: collision with root package name */
    private androidx.work.b f7278h;

    /* renamed from: i  reason: collision with root package name */
    private androidx.work.a f7279i;

    /* renamed from: j  reason: collision with root package name */
    private androidx.work.impl.foreground.a f7280j;

    /* renamed from: k  reason: collision with root package name */
    private WorkDatabase f7281k;

    /* renamed from: l  reason: collision with root package name */
    private i2.v f7282l;

    /* renamed from: m  reason: collision with root package name */
    private i2.b f7283m;

    /* renamed from: n  reason: collision with root package name */
    private List<String> f7284n;

    /* renamed from: o  reason: collision with root package name */
    private String f7285o;

    /* renamed from: g  reason: collision with root package name */
    m.a f7277g = m.a.a();

    /* renamed from: p  reason: collision with root package name */
    androidx.work.impl.utils.futures.b<Boolean> f7286p = androidx.work.impl.utils.futures.b.s();

    /* renamed from: q  reason: collision with root package name */
    final androidx.work.impl.utils.futures.b<m.a> f7287q = androidx.work.impl.utils.futures.b.s();

    /* renamed from: r  reason: collision with root package name */
    private volatile int f7288r = -256;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkerWrapper.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f7289a;

        a(com.google.common.util.concurrent.f fVar) {
            this.f7289a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w0.this.f7287q.isCancelled()) {
                return;
            }
            try {
                this.f7289a.get();
                androidx.work.n e10 = androidx.work.n.e();
                String str = w0.f7270s;
                e10.a(str, "Starting work for " + w0.this.f7274d.f44793c);
                w0 w0Var = w0.this;
                w0Var.f7287q.q(w0Var.f7275e.startWork());
            } catch (Throwable th2) {
                w0.this.f7287q.p(th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkerWrapper.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7291a;

        b(String str) {
            this.f7291a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    m.a aVar = w0.this.f7287q.get();
                    if (aVar == null) {
                        androidx.work.n e10 = androidx.work.n.e();
                        String str = w0.f7270s;
                        e10.c(str, w0.this.f7274d.f44793c + " returned a null result. Treating it as a failure.");
                    } else {
                        androidx.work.n e11 = androidx.work.n.e();
                        String str2 = w0.f7270s;
                        e11.a(str2, w0.this.f7274d.f44793c + " returned a " + aVar + ".");
                        w0.this.f7277g = aVar;
                    }
                } catch (InterruptedException e12) {
                    e = e12;
                    androidx.work.n e13 = androidx.work.n.e();
                    String str3 = w0.f7270s;
                    e13.d(str3, this.f7291a + " failed because it threw an exception/error", e);
                } catch (CancellationException e14) {
                    androidx.work.n e15 = androidx.work.n.e();
                    String str4 = w0.f7270s;
                    e15.g(str4, this.f7291a + " was cancelled", e14);
                } catch (ExecutionException e16) {
                    e = e16;
                    androidx.work.n e132 = androidx.work.n.e();
                    String str32 = w0.f7270s;
                    e132.d(str32, this.f7291a + " failed because it threw an exception/error", e);
                }
            } finally {
                w0.this.j();
            }
        }
    }

    /* compiled from: WorkerWrapper.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        Context f7293a;

        /* renamed from: b  reason: collision with root package name */
        androidx.work.m f7294b;

        /* renamed from: c  reason: collision with root package name */
        androidx.work.impl.foreground.a f7295c;

        /* renamed from: d  reason: collision with root package name */
        k2.b f7296d;

        /* renamed from: e  reason: collision with root package name */
        androidx.work.b f7297e;

        /* renamed from: f  reason: collision with root package name */
        WorkDatabase f7298f;

        /* renamed from: g  reason: collision with root package name */
        i2.u f7299g;

        /* renamed from: h  reason: collision with root package name */
        private final List<String> f7300h;

        /* renamed from: i  reason: collision with root package name */
        WorkerParameters.a f7301i = new WorkerParameters.a();

        public c(Context context, androidx.work.b bVar, k2.b bVar2, androidx.work.impl.foreground.a aVar, WorkDatabase workDatabase, i2.u uVar, List<String> list) {
            this.f7293a = context.getApplicationContext();
            this.f7296d = bVar2;
            this.f7295c = aVar;
            this.f7297e = bVar;
            this.f7298f = workDatabase;
            this.f7299g = uVar;
            this.f7300h = list;
        }

        public w0 b() {
            return new w0(this);
        }

        public c c(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f7301i = aVar;
            }
            return this;
        }
    }

    w0(c cVar) {
        this.f7271a = cVar.f7293a;
        this.f7276f = cVar.f7296d;
        this.f7280j = cVar.f7295c;
        i2.u uVar = cVar.f7299g;
        this.f7274d = uVar;
        this.f7272b = uVar.f44791a;
        this.f7273c = cVar.f7301i;
        this.f7275e = cVar.f7294b;
        androidx.work.b bVar = cVar.f7297e;
        this.f7278h = bVar;
        this.f7279i = bVar.a();
        WorkDatabase workDatabase = cVar.f7298f;
        this.f7281k = workDatabase;
        this.f7282l = workDatabase.J();
        this.f7283m = this.f7281k.E();
        this.f7284n = cVar.f7300h;
    }

    private String b(List<String> list) {
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        sb2.append(this.f7272b);
        sb2.append(", tags={ ");
        boolean z10 = true;
        for (String str : list) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        sb2.append(" } ]");
        return sb2.toString();
    }

    private void f(m.a aVar) {
        if (aVar instanceof m.a.c) {
            androidx.work.n e10 = androidx.work.n.e();
            String str = f7270s;
            e10.f(str, "Worker result SUCCESS for " + this.f7285o);
            if (this.f7274d.m()) {
                l();
            } else {
                q();
            }
        } else if (aVar instanceof m.a.b) {
            androidx.work.n e11 = androidx.work.n.e();
            String str2 = f7270s;
            e11.f(str2, "Worker result RETRY for " + this.f7285o);
            k();
        } else {
            androidx.work.n e12 = androidx.work.n.e();
            String str3 = f7270s;
            e12.f(str3, "Worker result FAILURE for " + this.f7285o);
            if (this.f7274d.m()) {
                l();
            } else {
                p();
            }
        }
    }

    private void h(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f7282l.f(str2) != WorkInfo.State.CANCELLED) {
                this.f7282l.q(WorkInfo.State.FAILED, str2);
            }
            linkedList.addAll(this.f7283m.a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(com.google.common.util.concurrent.f fVar) {
        if (this.f7287q.isCancelled()) {
            fVar.cancel(true);
        }
    }

    private void k() {
        this.f7281k.e();
        try {
            this.f7282l.q(WorkInfo.State.ENQUEUED, this.f7272b);
            this.f7282l.u(this.f7272b, this.f7279i.currentTimeMillis());
            this.f7282l.B(this.f7272b, this.f7274d.h());
            this.f7282l.n(this.f7272b, -1L);
            this.f7281k.C();
        } finally {
            this.f7281k.i();
            m(true);
        }
    }

    private void l() {
        this.f7281k.e();
        try {
            this.f7282l.u(this.f7272b, this.f7279i.currentTimeMillis());
            this.f7282l.q(WorkInfo.State.ENQUEUED, this.f7272b);
            this.f7282l.y(this.f7272b);
            this.f7282l.B(this.f7272b, this.f7274d.h());
            this.f7282l.a(this.f7272b);
            this.f7282l.n(this.f7272b, -1L);
            this.f7281k.C();
        } finally {
            this.f7281k.i();
            m(false);
        }
    }

    private void m(boolean z10) {
        this.f7281k.e();
        try {
            if (!this.f7281k.J().w()) {
                j2.r.c(this.f7271a, RescheduleReceiver.class, false);
            }
            if (z10) {
                this.f7282l.q(WorkInfo.State.ENQUEUED, this.f7272b);
                this.f7282l.c(this.f7272b, this.f7288r);
                this.f7282l.n(this.f7272b, -1L);
            }
            this.f7281k.C();
            this.f7281k.i();
            this.f7286p.o(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            this.f7281k.i();
            throw th2;
        }
    }

    private void n() {
        WorkInfo.State f10 = this.f7282l.f(this.f7272b);
        if (f10 == WorkInfo.State.RUNNING) {
            androidx.work.n e10 = androidx.work.n.e();
            String str = f7270s;
            e10.a(str, "Status for " + this.f7272b + " is RUNNING; not doing any work and rescheduling for later execution");
            m(true);
            return;
        }
        androidx.work.n e11 = androidx.work.n.e();
        String str2 = f7270s;
        e11.a(str2, "Status for " + this.f7272b + " is " + f10 + " ; not doing any work");
        m(false);
    }

    private void o() {
        androidx.work.f a10;
        if (r()) {
            return;
        }
        this.f7281k.e();
        try {
            i2.u uVar = this.f7274d;
            if (uVar.f44792b != WorkInfo.State.ENQUEUED) {
                n();
                this.f7281k.C();
                androidx.work.n e10 = androidx.work.n.e();
                String str = f7270s;
                e10.a(str, this.f7274d.f44793c + " is not in ENQUEUED state. Nothing more to do");
            } else if ((uVar.m() || this.f7274d.l()) && this.f7279i.currentTimeMillis() < this.f7274d.c()) {
                androidx.work.n.e().a(f7270s, String.format("Delaying execution for %s because it is being executed before schedule.", this.f7274d.f44793c));
                m(true);
                this.f7281k.C();
            } else {
                this.f7281k.C();
                this.f7281k.i();
                if (this.f7274d.m()) {
                    a10 = this.f7274d.f44795e;
                } else {
                    androidx.work.i b10 = this.f7278h.f().b(this.f7274d.f44794d);
                    if (b10 == null) {
                        androidx.work.n e11 = androidx.work.n.e();
                        String str2 = f7270s;
                        e11.c(str2, "Could not create Input Merger " + this.f7274d.f44794d);
                        p();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f7274d.f44795e);
                    arrayList.addAll(this.f7282l.k(this.f7272b));
                    a10 = b10.a(arrayList);
                }
                androidx.work.f fVar = a10;
                UUID fromString = UUID.fromString(this.f7272b);
                List<String> list = this.f7284n;
                WorkerParameters.a aVar = this.f7273c;
                i2.u uVar2 = this.f7274d;
                WorkerParameters workerParameters = new WorkerParameters(fromString, fVar, list, aVar, uVar2.f44801k, uVar2.f(), this.f7278h.d(), this.f7276f, this.f7278h.n(), new j2.d0(this.f7281k, this.f7276f), new j2.c0(this.f7281k, this.f7280j, this.f7276f));
                if (this.f7275e == null) {
                    this.f7275e = this.f7278h.n().b(this.f7271a, this.f7274d.f44793c, workerParameters);
                }
                androidx.work.m mVar = this.f7275e;
                if (mVar == null) {
                    androidx.work.n e12 = androidx.work.n.e();
                    String str3 = f7270s;
                    e12.c(str3, "Could not create Worker " + this.f7274d.f44793c);
                    p();
                } else if (mVar.isUsed()) {
                    androidx.work.n e13 = androidx.work.n.e();
                    String str4 = f7270s;
                    e13.c(str4, "Received an already-used Worker " + this.f7274d.f44793c + "; Worker Factory should return new instances");
                    p();
                } else {
                    this.f7275e.setUsed();
                    if (s()) {
                        if (r()) {
                            return;
                        }
                        j2.b0 b0Var = new j2.b0(this.f7271a, this.f7274d, this.f7275e, workerParameters.b(), this.f7276f);
                        this.f7276f.a().execute(b0Var);
                        final com.google.common.util.concurrent.f<Void> b11 = b0Var.b();
                        this.f7287q.addListener(new Runnable() { // from class: androidx.work.impl.v0
                            @Override // java.lang.Runnable
                            public final void run() {
                                w0.this.i(b11);
                            }
                        }, new j2.x());
                        b11.addListener(new a(b11), this.f7276f.a());
                        this.f7287q.addListener(new b(this.f7285o), this.f7276f.c());
                        return;
                    }
                    n();
                }
            }
        } finally {
            this.f7281k.i();
        }
    }

    private void q() {
        this.f7281k.e();
        try {
            this.f7282l.q(WorkInfo.State.SUCCEEDED, this.f7272b);
            this.f7282l.s(this.f7272b, ((m.a.c) this.f7277g).e());
            long currentTimeMillis = this.f7279i.currentTimeMillis();
            for (String str : this.f7283m.a(this.f7272b)) {
                if (this.f7282l.f(str) == WorkInfo.State.BLOCKED && this.f7283m.b(str)) {
                    androidx.work.n e10 = androidx.work.n.e();
                    String str2 = f7270s;
                    e10.f(str2, "Setting status to enqueued for " + str);
                    this.f7282l.q(WorkInfo.State.ENQUEUED, str);
                    this.f7282l.u(str, currentTimeMillis);
                }
            }
            this.f7281k.C();
        } finally {
            this.f7281k.i();
            m(false);
        }
    }

    private boolean r() {
        if (this.f7288r == -256) {
            return false;
        }
        androidx.work.n e10 = androidx.work.n.e();
        String str = f7270s;
        e10.a(str, "Work interrupted for " + this.f7285o);
        WorkInfo.State f10 = this.f7282l.f(this.f7272b);
        if (f10 == null) {
            m(false);
        } else {
            m(!f10.isFinished());
        }
        return true;
    }

    private boolean s() {
        boolean z10;
        this.f7281k.e();
        try {
            if (this.f7282l.f(this.f7272b) == WorkInfo.State.ENQUEUED) {
                this.f7282l.q(WorkInfo.State.RUNNING, this.f7272b);
                this.f7282l.z(this.f7272b);
                this.f7282l.c(this.f7272b, -256);
                z10 = true;
            } else {
                z10 = false;
            }
            this.f7281k.C();
            return z10;
        } finally {
            this.f7281k.i();
        }
    }

    public com.google.common.util.concurrent.f<Boolean> c() {
        return this.f7286p;
    }

    public i2.m d() {
        return i2.x.a(this.f7274d);
    }

    public i2.u e() {
        return this.f7274d;
    }

    public void g(int i10) {
        this.f7288r = i10;
        r();
        this.f7287q.cancel(true);
        if (this.f7275e != null && this.f7287q.isCancelled()) {
            this.f7275e.stop(i10);
            return;
        }
        androidx.work.n.e().a(f7270s, "WorkSpec " + this.f7274d + " is already done. Not interrupting.");
    }

    void j() {
        if (!r()) {
            this.f7281k.e();
            try {
                WorkInfo.State f10 = this.f7282l.f(this.f7272b);
                this.f7281k.I().delete(this.f7272b);
                if (f10 == null) {
                    m(false);
                } else if (f10 == WorkInfo.State.RUNNING) {
                    f(this.f7277g);
                } else if (!f10.isFinished()) {
                    this.f7288r = -512;
                    k();
                }
                this.f7281k.C();
            } finally {
                this.f7281k.i();
            }
        }
    }

    void p() {
        this.f7281k.e();
        try {
            h(this.f7272b);
            androidx.work.f e10 = ((m.a.C0105a) this.f7277g).e();
            this.f7282l.B(this.f7272b, this.f7274d.h());
            this.f7282l.s(this.f7272b, e10);
            this.f7281k.C();
        } finally {
            this.f7281k.i();
            m(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f7285o = b(this.f7284n);
        o();
    }
}
