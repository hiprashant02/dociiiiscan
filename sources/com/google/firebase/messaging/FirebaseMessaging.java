package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.messaging.v0;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class FirebaseMessaging {

    /* renamed from: o */
    private static final long f19419o = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: p */
    private static v0 f19420p;

    /* renamed from: q */
    static ga.f f19421q;

    /* renamed from: r */
    static ScheduledExecutorService f19422r;

    /* renamed from: a */
    private final com.google.firebase.e f19423a;

    /* renamed from: b */
    private final zc.a f19424b;

    /* renamed from: c */
    private final bd.e f19425c;

    /* renamed from: d */
    private final Context f19426d;

    /* renamed from: e */
    private final b0 f19427e;

    /* renamed from: f */
    private final r0 f19428f;

    /* renamed from: g */
    private final a f19429g;

    /* renamed from: h */
    private final Executor f19430h;

    /* renamed from: i */
    private final Executor f19431i;

    /* renamed from: j */
    private final Executor f19432j;

    /* renamed from: k */
    private final Task<a1> f19433k;

    /* renamed from: l */
    private final g0 f19434l;

    /* renamed from: m */
    private boolean f19435m;

    /* renamed from: n */
    private final Application.ActivityLifecycleCallbacks f19436n;

    /* loaded from: classes2.dex */
    public class a {

        /* renamed from: a */
        private final pc.d f19437a;

        /* renamed from: b */
        private boolean f19438b;

        /* renamed from: c */
        private pc.b<com.google.firebase.b> f19439c;

        /* renamed from: d */
        private Boolean f19440d;

        a(pc.d dVar) {
            FirebaseMessaging.this = r1;
            this.f19437a = dVar;
        }

        public /* synthetic */ void d(pc.a aVar) {
            if (c()) {
                FirebaseMessaging.this.E();
            }
        }

        private Boolean e() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context k10 = FirebaseMessaging.this.f19423a.k();
            SharedPreferences sharedPreferences = k10.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = k10.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(k10.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
                }
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void b() {
            if (this.f19438b) {
                return;
            }
            Boolean e10 = e();
            this.f19440d = e10;
            if (e10 == null) {
                y yVar = new y(this);
                this.f19439c = yVar;
                this.f19437a.b(com.google.firebase.b.class, yVar);
            }
            this.f19438b = true;
        }

        synchronized boolean c() {
            boolean t10;
            b();
            Boolean bool = this.f19440d;
            if (bool != null) {
                t10 = bool.booleanValue();
            } else {
                t10 = FirebaseMessaging.this.f19423a.t();
            }
            return t10;
        }
    }

    public FirebaseMessaging(com.google.firebase.e eVar, zc.a aVar, ad.b<id.i> bVar, ad.b<HeartBeatInfo> bVar2, bd.e eVar2, ga.f fVar, pc.d dVar) {
        this(eVar, aVar, bVar, bVar2, eVar2, fVar, dVar, new g0(eVar.k()));
    }

    public /* synthetic */ void A() {
        m0.c(this.f19426d);
    }

    public static /* synthetic */ Task B(String str, a1 a1Var) {
        return a1Var.r(str);
    }

    private synchronized void D() {
        if (!this.f19435m) {
            G(0L);
        }
    }

    public void E() {
        zc.a aVar = this.f19424b;
        if (aVar != null) {
            aVar.b();
        } else if (H(q())) {
            D();
        }
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(com.google.firebase.e eVar) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) eVar.j(FirebaseMessaging.class);
            Preconditions.checkNotNull(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public static synchronized FirebaseMessaging m() {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = getInstance(com.google.firebase.e.l());
        }
        return firebaseMessaging;
    }

    private static synchronized v0 n(Context context) {
        v0 v0Var;
        synchronized (FirebaseMessaging.class) {
            if (f19420p == null) {
                f19420p = new v0(context);
            }
            v0Var = f19420p;
        }
        return v0Var;
    }

    private String o() {
        if ("[DEFAULT]".equals(this.f19423a.m())) {
            return "";
        }
        return this.f19423a.o();
    }

    public static ga.f r() {
        return f19421q;
    }

    private void s(String str) {
        if ("[DEFAULT]".equals(this.f19423a.m())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.f19423a.m());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new m(this.f19426d).i(intent);
        }
    }

    public /* synthetic */ Task v(String str, v0.a aVar) {
        return this.f19427e.e().onSuccessTask(this.f19432j, new x(this, str, aVar));
    }

    public /* synthetic */ Task w(String str, v0.a aVar, String str2) {
        n(this.f19426d).f(o(), str, str2, this.f19434l.a());
        if (aVar == null || !str2.equals(aVar.f19643a)) {
            s(str2);
        }
        return Tasks.forResult(str2);
    }

    public /* synthetic */ void x(TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(j());
        } catch (Exception e10) {
            taskCompletionSource.setException(e10);
        }
    }

    public /* synthetic */ void y() {
        if (t()) {
            E();
        }
    }

    public /* synthetic */ void z(a1 a1Var) {
        if (t()) {
            a1Var.q();
        }
    }

    public synchronized void C(boolean z10) {
        this.f19435m = z10;
    }

    public Task<Void> F(String str) {
        return this.f19433k.onSuccessTask(new w(str));
    }

    public synchronized void G(long j10) {
        k(new w0(this, Math.min(Math.max(30L, 2 * j10), f19419o)), j10);
        this.f19435m = true;
    }

    boolean H(v0.a aVar) {
        if (aVar != null && !aVar.b(this.f19434l.a())) {
            return false;
        }
        return true;
    }

    public String j() {
        zc.a aVar = this.f19424b;
        if (aVar != null) {
            try {
                return (String) Tasks.await(aVar.c());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IOException(e10);
            }
        }
        v0.a q10 = q();
        if (!H(q10)) {
            return q10.f19643a;
        }
        String c10 = g0.c(this.f19423a);
        try {
            return (String) Tasks.await(this.f19428f.b(c10, new u(this, c10, q10)));
        } catch (InterruptedException | ExecutionException e11) {
            throw new IOException(e11);
        }
    }

    public void k(Runnable runnable, long j10) {
        synchronized (FirebaseMessaging.class) {
            if (f19422r == null) {
                f19422r = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("TAG"));
            }
            f19422r.schedule(runnable, j10, TimeUnit.SECONDS);
        }
    }

    public Context l() {
        return this.f19426d;
    }

    public Task<String> p() {
        zc.a aVar = this.f19424b;
        if (aVar != null) {
            return aVar.c();
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f19430h.execute(new v(this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    v0.a q() {
        return n(this.f19426d).d(o(), g0.c(this.f19423a));
    }

    public boolean t() {
        return this.f19429g.c();
    }

    public boolean u() {
        return this.f19434l.g();
    }

    FirebaseMessaging(com.google.firebase.e eVar, zc.a aVar, ad.b<id.i> bVar, ad.b<HeartBeatInfo> bVar2, bd.e eVar2, ga.f fVar, pc.d dVar, g0 g0Var) {
        this(eVar, aVar, eVar2, fVar, dVar, g0Var, new b0(eVar, g0Var, bVar, bVar2, eVar2), n.f(), n.c(), n.b());
    }

    FirebaseMessaging(com.google.firebase.e eVar, zc.a aVar, bd.e eVar2, ga.f fVar, pc.d dVar, g0 g0Var, b0 b0Var, Executor executor, Executor executor2, Executor executor3) {
        this.f19435m = false;
        f19421q = fVar;
        this.f19423a = eVar;
        this.f19424b = aVar;
        this.f19425c = eVar2;
        this.f19429g = new a(dVar);
        Context k10 = eVar.k();
        this.f19426d = k10;
        p pVar = new p();
        this.f19436n = pVar;
        this.f19434l = g0Var;
        this.f19431i = executor;
        this.f19427e = b0Var;
        this.f19428f = new r0(executor);
        this.f19430h = executor2;
        this.f19432j = executor3;
        Context k11 = eVar.k();
        if (k11 instanceof Application) {
            ((Application) k11).registerActivityLifecycleCallbacks(pVar);
        } else {
            Log.w("FirebaseMessaging", "Context " + k11 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            aVar.a(new q(this));
        }
        executor2.execute(new r(this));
        Task<a1> f10 = a1.f(this, g0Var, b0Var, k10, n.g());
        this.f19433k = f10;
        f10.addOnSuccessListener(executor2, new s(this));
        executor2.execute(new t(this));
    }
}
