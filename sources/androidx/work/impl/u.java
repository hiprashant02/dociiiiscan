package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.impl.w0;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
/* compiled from: Processor.java */
/* loaded from: classes.dex */
public class u implements androidx.work.impl.foreground.a {

    /* renamed from: l  reason: collision with root package name */
    private static final String f7216l = androidx.work.n.i("Processor");

    /* renamed from: b  reason: collision with root package name */
    private Context f7218b;

    /* renamed from: c  reason: collision with root package name */
    private androidx.work.b f7219c;

    /* renamed from: d  reason: collision with root package name */
    private k2.b f7220d;

    /* renamed from: e  reason: collision with root package name */
    private WorkDatabase f7221e;

    /* renamed from: g  reason: collision with root package name */
    private Map<String, w0> f7223g = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private Map<String, w0> f7222f = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    private Set<String> f7225i = new HashSet();

    /* renamed from: j  reason: collision with root package name */
    private final List<f> f7226j = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    private PowerManager.WakeLock f7217a = null;

    /* renamed from: k  reason: collision with root package name */
    private final Object f7227k = new Object();

    /* renamed from: h  reason: collision with root package name */
    private Map<String, Set<a0>> f7224h = new HashMap();

    public u(Context context, androidx.work.b bVar, k2.b bVar2, WorkDatabase workDatabase) {
        this.f7218b = context;
        this.f7219c = bVar;
        this.f7220d = bVar2;
        this.f7221e = workDatabase;
    }

    private w0 f(String str) {
        boolean z10;
        w0 remove = this.f7222f.remove(str);
        if (remove != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            remove = this.f7223g.remove(str);
        }
        this.f7224h.remove(str);
        if (z10) {
            u();
        }
        return remove;
    }

    private w0 h(String str) {
        w0 w0Var = this.f7222f.get(str);
        if (w0Var == null) {
            return this.f7223g.get(str);
        }
        return w0Var;
    }

    private static boolean i(String str, w0 w0Var, int i10) {
        if (w0Var != null) {
            w0Var.g(i10);
            androidx.work.n e10 = androidx.work.n.e();
            String str2 = f7216l;
            e10.a(str2, "WorkerWrapper interrupted for " + str);
            return true;
        }
        androidx.work.n e11 = androidx.work.n.e();
        String str3 = f7216l;
        e11.a(str3, "WorkerWrapper could not be found for " + str);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(i2.m mVar, boolean z10) {
        synchronized (this.f7227k) {
            for (f fVar : this.f7226j) {
                fVar.d(mVar, z10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ i2.u m(ArrayList arrayList, String str) {
        arrayList.addAll(this.f7221e.K().b(str));
        return this.f7221e.J().g(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(com.google.common.util.concurrent.f fVar, w0 w0Var) {
        boolean z10;
        try {
            z10 = ((Boolean) fVar.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            z10 = true;
        }
        o(w0Var, z10);
    }

    private void o(w0 w0Var, boolean z10) {
        synchronized (this.f7227k) {
            i2.m d10 = w0Var.d();
            String b10 = d10.b();
            if (h(b10) == w0Var) {
                f(b10);
            }
            androidx.work.n e10 = androidx.work.n.e();
            String str = f7216l;
            e10.a(str, getClass().getSimpleName() + TokenAuthenticationScheme.SCHEME_DELIMITER + b10 + " executed; reschedule = " + z10);
            for (f fVar : this.f7226j) {
                fVar.d(d10, z10);
            }
        }
    }

    private void q(final i2.m mVar, final boolean z10) {
        this.f7220d.a().execute(new Runnable() { // from class: androidx.work.impl.t
            @Override // java.lang.Runnable
            public final void run() {
                u.this.l(mVar, z10);
            }
        });
    }

    private void u() {
        synchronized (this.f7227k) {
            if (!(!this.f7222f.isEmpty())) {
                this.f7218b.startService(androidx.work.impl.foreground.b.g(this.f7218b));
                PowerManager.WakeLock wakeLock = this.f7217a;
                if (wakeLock != null) {
                    wakeLock.release();
                    this.f7217a = null;
                }
            }
        }
    }

    @Override // androidx.work.impl.foreground.a
    public void a(String str, androidx.work.g gVar) {
        synchronized (this.f7227k) {
            androidx.work.n e10 = androidx.work.n.e();
            String str2 = f7216l;
            e10.f(str2, "Moving WorkSpec (" + str + ") to the foreground");
            w0 remove = this.f7223g.remove(str);
            if (remove != null) {
                if (this.f7217a == null) {
                    PowerManager.WakeLock b10 = j2.y.b(this.f7218b, "ProcessorForegroundLck");
                    this.f7217a = b10;
                    b10.acquire();
                }
                this.f7222f.put(str, remove);
                androidx.core.content.b.startForegroundService(this.f7218b, androidx.work.impl.foreground.b.f(this.f7218b, remove.d(), gVar));
            }
        }
    }

    public void e(f fVar) {
        synchronized (this.f7227k) {
            this.f7226j.add(fVar);
        }
    }

    public i2.u g(String str) {
        synchronized (this.f7227k) {
            w0 h10 = h(str);
            if (h10 != null) {
                return h10.e();
            }
            return null;
        }
    }

    public boolean j(String str) {
        boolean contains;
        synchronized (this.f7227k) {
            contains = this.f7225i.contains(str);
        }
        return contains;
    }

    public boolean k(String str) {
        boolean z10;
        synchronized (this.f7227k) {
            if (h(str) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    public void p(f fVar) {
        synchronized (this.f7227k) {
            this.f7226j.remove(fVar);
        }
    }

    public boolean r(a0 a0Var) {
        return s(a0Var, null);
    }

    public boolean s(a0 a0Var, WorkerParameters.a aVar) {
        i2.m a10 = a0Var.a();
        final String b10 = a10.b();
        final ArrayList arrayList = new ArrayList();
        i2.u uVar = (i2.u) this.f7221e.A(new Callable() { // from class: androidx.work.impl.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                i2.u m10;
                m10 = u.this.m(arrayList, b10);
                return m10;
            }
        });
        if (uVar == null) {
            androidx.work.n e10 = androidx.work.n.e();
            String str = f7216l;
            e10.k(str, "Didn't find WorkSpec for id " + a10);
            q(a10, false);
            return false;
        }
        synchronized (this.f7227k) {
            if (k(b10)) {
                Set<a0> set = this.f7224h.get(b10);
                if (set.iterator().next().a().a() == a10.a()) {
                    set.add(a0Var);
                    androidx.work.n e11 = androidx.work.n.e();
                    String str2 = f7216l;
                    e11.a(str2, "Work " + a10 + " is already enqueued for processing");
                } else {
                    q(a10, false);
                }
                return false;
            } else if (uVar.f() != a10.a()) {
                q(a10, false);
                return false;
            } else {
                final w0 b11 = new w0.c(this.f7218b, this.f7219c, this.f7220d, this, this.f7221e, uVar, arrayList).c(aVar).b();
                final com.google.common.util.concurrent.f<Boolean> c10 = b11.c();
                c10.addListener(new Runnable() { // from class: androidx.work.impl.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        u.this.n(c10, b11);
                    }
                }, this.f7220d.a());
                this.f7223g.put(b10, b11);
                HashSet hashSet = new HashSet();
                hashSet.add(a0Var);
                this.f7224h.put(b10, hashSet);
                this.f7220d.c().execute(b11);
                androidx.work.n e12 = androidx.work.n.e();
                String str3 = f7216l;
                e12.a(str3, getClass().getSimpleName() + ": processing " + a10);
                return true;
            }
        }
    }

    public boolean t(String str, int i10) {
        w0 f10;
        synchronized (this.f7227k) {
            androidx.work.n e10 = androidx.work.n.e();
            String str2 = f7216l;
            e10.a(str2, "Processor cancelling " + str);
            this.f7225i.add(str);
            f10 = f(str);
        }
        return i(str, f10, i10);
    }

    public boolean v(a0 a0Var, int i10) {
        w0 f10;
        String b10 = a0Var.a().b();
        synchronized (this.f7227k) {
            f10 = f(b10);
        }
        return i(b10, f10, i10);
    }

    public boolean w(a0 a0Var, int i10) {
        String b10 = a0Var.a().b();
        synchronized (this.f7227k) {
            if (this.f7222f.get(b10) != null) {
                androidx.work.n e10 = androidx.work.n.e();
                String str = f7216l;
                e10.a(str, "Ignored stopWork. WorkerWrapper " + b10 + " is in foreground");
                return false;
            }
            Set<a0> set = this.f7224h.get(b10);
            if (set != null && set.contains(a0Var)) {
                return i(b10, f(b10), i10);
            }
            return false;
        }
    }
}
