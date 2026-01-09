package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.b0;
import androidx.work.impl.n0;
import androidx.work.impl.o0;
import androidx.work.impl.p0;
import androidx.work.impl.u;
import androidx.work.n;
import i2.m;
import j2.e0;
import j2.y;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: SystemAlarmDispatcher.java */
/* loaded from: classes.dex */
public class g implements androidx.work.impl.f {

    /* renamed from: l  reason: collision with root package name */
    static final String f7085l = n.i("SystemAlarmDispatcher");

    /* renamed from: a  reason: collision with root package name */
    final Context f7086a;

    /* renamed from: b  reason: collision with root package name */
    final k2.b f7087b;

    /* renamed from: c  reason: collision with root package name */
    private final e0 f7088c;

    /* renamed from: d  reason: collision with root package name */
    private final u f7089d;

    /* renamed from: e  reason: collision with root package name */
    private final p0 f7090e;

    /* renamed from: f  reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f7091f;

    /* renamed from: g  reason: collision with root package name */
    final List<Intent> f7092g;

    /* renamed from: h  reason: collision with root package name */
    Intent f7093h;

    /* renamed from: i  reason: collision with root package name */
    private c f7094i;

    /* renamed from: j  reason: collision with root package name */
    private b0 f7095j;

    /* renamed from: k  reason: collision with root package name */
    private final n0 f7096k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor a10;
            d dVar;
            synchronized (g.this.f7092g) {
                g gVar = g.this;
                gVar.f7093h = gVar.f7092g.get(0);
            }
            Intent intent = g.this.f7093h;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = g.this.f7093h.getIntExtra("KEY_START_ID", 0);
                n e10 = n.e();
                String str = g.f7085l;
                e10.a(str, "Processing command " + g.this.f7093h + ", " + intExtra);
                Context context = g.this.f7086a;
                PowerManager.WakeLock b10 = y.b(context, action + " (" + intExtra + ")");
                try {
                    n e11 = n.e();
                    e11.a(str, "Acquiring operation wake lock (" + action + ") " + b10);
                    b10.acquire();
                    g gVar2 = g.this;
                    gVar2.f7091f.o(gVar2.f7093h, intExtra, gVar2);
                    n e12 = n.e();
                    e12.a(str, "Releasing operation wake lock (" + action + ") " + b10);
                    b10.release();
                    a10 = g.this.f7087b.a();
                    dVar = new d(g.this);
                } catch (Throwable th2) {
                    try {
                        n e13 = n.e();
                        String str2 = g.f7085l;
                        e13.d(str2, "Unexpected error in onHandleIntent", th2);
                        n e14 = n.e();
                        e14.a(str2, "Releasing operation wake lock (" + action + ") " + b10);
                        b10.release();
                        a10 = g.this.f7087b.a();
                        dVar = new d(g.this);
                    } catch (Throwable th3) {
                        n e15 = n.e();
                        String str3 = g.f7085l;
                        e15.a(str3, "Releasing operation wake lock (" + action + ") " + b10);
                        b10.release();
                        g.this.f7087b.a().execute(new d(g.this));
                        throw th3;
                    }
                }
                a10.execute(dVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final g f7098a;

        /* renamed from: b  reason: collision with root package name */
        private final Intent f7099b;

        /* renamed from: c  reason: collision with root package name */
        private final int f7100c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(g gVar, Intent intent, int i10) {
            this.f7098a = gVar;
            this.f7099b = intent;
            this.f7100c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7098a.a(this.f7099b, this.f7100c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public interface c {
        void b();
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    static class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final g f7101a;

        d(g gVar) {
            this.f7101a = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7101a.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(Context context) {
        this(context, null, null, null);
    }

    private void b() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Needs to be invoked on the main thread.");
    }

    private boolean j(String str) {
        b();
        synchronized (this.f7092g) {
            for (Intent intent : this.f7092g) {
                if (str.equals(intent.getAction())) {
                    return true;
                }
            }
            return false;
        }
    }

    private void l() {
        b();
        PowerManager.WakeLock b10 = y.b(this.f7086a, "ProcessCommand");
        try {
            b10.acquire();
            this.f7090e.v().d(new a());
        } finally {
            b10.release();
        }
    }

    public boolean a(Intent intent, int i10) {
        n e10 = n.e();
        String str = f7085l;
        e10.a(str, "Adding command " + intent + " (" + i10 + ")");
        b();
        String action = intent.getAction();
        boolean z10 = false;
        if (TextUtils.isEmpty(action)) {
            n.e().k(str, "Unknown command. Ignoring");
            return false;
        } else if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && j("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        } else {
            intent.putExtra("KEY_START_ID", i10);
            synchronized (this.f7092g) {
                if (!this.f7092g.isEmpty()) {
                    z10 = true;
                }
                this.f7092g.add(intent);
                if (!z10) {
                    l();
                }
            }
            return true;
        }
    }

    void c() {
        n e10 = n.e();
        String str = f7085l;
        e10.a(str, "Checking if commands are complete.");
        b();
        synchronized (this.f7092g) {
            if (this.f7093h != null) {
                n e11 = n.e();
                e11.a(str, "Removing command " + this.f7093h);
                if (this.f7092g.remove(0).equals(this.f7093h)) {
                    this.f7093h = null;
                } else {
                    throw new IllegalStateException("Dequeue-d command is not the first.");
                }
            }
            k2.a c10 = this.f7087b.c();
            if (!this.f7091f.n() && this.f7092g.isEmpty() && !c10.T()) {
                n.e().a(str, "No more commands & intents.");
                c cVar = this.f7094i;
                if (cVar != null) {
                    cVar.b();
                }
            } else if (!this.f7092g.isEmpty()) {
                l();
            }
        }
    }

    @Override // androidx.work.impl.f
    public void d(m mVar, boolean z10) {
        this.f7087b.a().execute(new b(this, androidx.work.impl.background.systemalarm.b.c(this.f7086a, mVar, z10), 0));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u e() {
        return this.f7089d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k2.b f() {
        return this.f7087b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p0 g() {
        return this.f7090e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e0 h() {
        return this.f7088c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n0 i() {
        return this.f7096k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        n.e().a(f7085l, "Destroying SystemAlarmDispatcher");
        this.f7089d.p(this);
        this.f7094i = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(c cVar) {
        if (this.f7094i != null) {
            n.e().c(f7085l, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.f7094i = cVar;
        }
    }

    g(Context context, u uVar, p0 p0Var, n0 n0Var) {
        Context applicationContext = context.getApplicationContext();
        this.f7086a = applicationContext;
        this.f7095j = new b0();
        p0Var = p0Var == null ? p0.p(context) : p0Var;
        this.f7090e = p0Var;
        this.f7091f = new androidx.work.impl.background.systemalarm.b(applicationContext, p0Var.n().a(), this.f7095j);
        this.f7088c = new e0(p0Var.n().k());
        uVar = uVar == null ? p0Var.r() : uVar;
        this.f7089d = uVar;
        k2.b v10 = p0Var.v();
        this.f7087b = v10;
        this.f7096k = n0Var == null ? new o0(uVar, v10) : n0Var;
        uVar.e(this);
        this.f7092g = new ArrayList();
        this.f7093h = null;
    }
}
