package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.b;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.n;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
/* compiled from: WorkManagerImpl.java */
/* loaded from: classes.dex */
public class p0 extends WorkManager {

    /* renamed from: k  reason: collision with root package name */
    private static final String f7177k = androidx.work.n.i("WorkManagerImpl");

    /* renamed from: l  reason: collision with root package name */
    private static p0 f7178l = null;

    /* renamed from: m  reason: collision with root package name */
    private static p0 f7179m = null;

    /* renamed from: n  reason: collision with root package name */
    private static final Object f7180n = new Object();

    /* renamed from: a  reason: collision with root package name */
    private Context f7181a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.work.b f7182b;

    /* renamed from: c  reason: collision with root package name */
    private WorkDatabase f7183c;

    /* renamed from: d  reason: collision with root package name */
    private k2.b f7184d;

    /* renamed from: e  reason: collision with root package name */
    private List<w> f7185e;

    /* renamed from: f  reason: collision with root package name */
    private u f7186f;

    /* renamed from: g  reason: collision with root package name */
    private j2.s f7187g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f7188h = false;

    /* renamed from: i  reason: collision with root package name */
    private BroadcastReceiver.PendingResult f7189i;

    /* renamed from: j  reason: collision with root package name */
    private final h2.n f7190j;

    /* compiled from: WorkManagerImpl.java */
    /* loaded from: classes.dex */
    static class a {
        static boolean a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public p0(Context context, androidx.work.b bVar, k2.b bVar2, WorkDatabase workDatabase, List<w> list, u uVar, h2.n nVar) {
        Context applicationContext = context.getApplicationContext();
        if (!a.a(applicationContext)) {
            androidx.work.n.h(new n.a(bVar.j()));
            this.f7181a = applicationContext;
            this.f7184d = bVar2;
            this.f7183c = workDatabase;
            this.f7186f = uVar;
            this.f7190j = nVar;
            this.f7182b = bVar;
            this.f7185e = list;
            this.f7187g = new j2.s(workDatabase);
            z.g(list, this.f7186f, bVar2.c(), this.f7183c, bVar);
            this.f7184d.d(new ForceStopRunnable(applicationContext, this));
            return;
        }
        throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0016, code lost:
        r3 = r3.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
        if (androidx.work.impl.p0.f7179m != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
        androidx.work.impl.p0.f7179m = androidx.work.impl.q0.c(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
        androidx.work.impl.p0.f7178l = androidx.work.impl.p0.f7179m;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void j(android.content.Context r3, androidx.work.b r4) {
        /*
            java.lang.Object r0 = androidx.work.impl.p0.f7180n
            monitor-enter(r0)
            androidx.work.impl.p0 r1 = androidx.work.impl.p0.f7178l     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L14
            androidx.work.impl.p0 r2 = androidx.work.impl.p0.f7179m     // Catch: java.lang.Throwable -> L2a
            if (r2 != 0) goto Lc
            goto L14
        Lc:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2a
            java.lang.String r4 = "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L2a
            throw r3     // Catch: java.lang.Throwable -> L2a
        L14:
            if (r1 != 0) goto L28
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L2a
            androidx.work.impl.p0 r1 = androidx.work.impl.p0.f7179m     // Catch: java.lang.Throwable -> L2a
            if (r1 != 0) goto L24
            androidx.work.impl.p0 r3 = androidx.work.impl.q0.c(r3, r4)     // Catch: java.lang.Throwable -> L2a
            androidx.work.impl.p0.f7179m = r3     // Catch: java.lang.Throwable -> L2a
        L24:
            androidx.work.impl.p0 r3 = androidx.work.impl.p0.f7179m     // Catch: java.lang.Throwable -> L2a
            androidx.work.impl.p0.f7178l = r3     // Catch: java.lang.Throwable -> L2a
        L28:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            return
        L2a:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.p0.j(android.content.Context, androidx.work.b):void");
    }

    @Deprecated
    public static p0 o() {
        synchronized (f7180n) {
            p0 p0Var = f7178l;
            if (p0Var != null) {
                return p0Var;
            }
            return f7179m;
        }
    }

    public static p0 p(Context context) {
        p0 o10;
        synchronized (f7180n) {
            o10 = o();
            if (o10 == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof b.c) {
                    j(applicationContext, ((b.c) applicationContext).a());
                    o10 = p(applicationContext);
                } else {
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            }
        }
        return o10;
    }

    @Override // androidx.work.WorkManager
    public androidx.work.q a(String str) {
        j2.c d10 = j2.c.d(str, this);
        this.f7184d.d(d10);
        return d10.e();
    }

    @Override // androidx.work.WorkManager
    public androidx.work.q b(String str) {
        j2.c c10 = j2.c.c(str, this, true);
        this.f7184d.d(c10);
        return c10.e();
    }

    @Override // androidx.work.WorkManager
    public androidx.work.q d(List<? extends androidx.work.w> list) {
        if (!list.isEmpty()) {
            return new c0(this, list).a();
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    @Override // androidx.work.WorkManager
    public androidx.work.q e(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, androidx.work.r rVar) {
        if (existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.UPDATE) {
            return u0.c(this, str, rVar);
        }
        return l(str, existingPeriodicWorkPolicy, rVar).a();
    }

    @Override // androidx.work.WorkManager
    public androidx.work.q g(String str, ExistingWorkPolicy existingWorkPolicy, List<androidx.work.p> list) {
        return new c0(this, str, existingWorkPolicy, list).a();
    }

    @Override // androidx.work.WorkManager
    public LiveData<List<WorkInfo>> i(String str) {
        return j2.n.a(this.f7183c.J().t(str), i2.u.f44790z, this.f7184d);
    }

    public androidx.work.q k(UUID uuid) {
        j2.c b10 = j2.c.b(uuid, this);
        this.f7184d.d(b10);
        return b10.e();
    }

    public c0 l(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, androidx.work.r rVar) {
        ExistingWorkPolicy existingWorkPolicy;
        if (existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.KEEP) {
            existingWorkPolicy = ExistingWorkPolicy.KEEP;
        } else {
            existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        }
        return new c0(this, str, existingWorkPolicy, Collections.singletonList(rVar));
    }

    public Context m() {
        return this.f7181a;
    }

    public androidx.work.b n() {
        return this.f7182b;
    }

    public j2.s q() {
        return this.f7187g;
    }

    public u r() {
        return this.f7186f;
    }

    public List<w> s() {
        return this.f7185e;
    }

    public h2.n t() {
        return this.f7190j;
    }

    public WorkDatabase u() {
        return this.f7183c;
    }

    public k2.b v() {
        return this.f7184d;
    }

    public void w() {
        synchronized (f7180n) {
            this.f7188h = true;
            BroadcastReceiver.PendingResult pendingResult = this.f7189i;
            if (pendingResult != null) {
                pendingResult.finish();
                this.f7189i = null;
            }
        }
    }

    public void x() {
        androidx.work.impl.background.systemjob.g.d(m());
        u().J().m();
        z.h(n(), u(), s());
    }

    public void y(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f7180n) {
            BroadcastReceiver.PendingResult pendingResult2 = this.f7189i;
            if (pendingResult2 != null) {
                pendingResult2.finish();
            }
            this.f7189i = pendingResult;
            if (this.f7188h) {
                pendingResult.finish();
                this.f7189i = null;
            }
        }
    }

    public void z(i2.m mVar) {
        this.f7184d.d(new j2.w(this.f7186f, new a0(mVar), true));
    }
}
