package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.lifecycle.a;
import com.ironsource.ok;
import com.ironsource.pk;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public class b implements Application.ActivityLifecycleCallbacks {

    /* renamed from: m */
    private static final b f25168m = new b();

    /* renamed from: n */
    private static AtomicBoolean f25169n = new AtomicBoolean(false);

    /* renamed from: o */
    static final long f25170o = 700;

    /* renamed from: a */
    private int f25171a = 0;

    /* renamed from: b */
    private int f25172b = 0;

    /* renamed from: c */
    private boolean f25173c = true;

    /* renamed from: d */
    private boolean f25174d = true;

    /* renamed from: e */
    private pk f25175e = pk.NONE;

    /* renamed from: f */
    private final List<ok> f25176f = new CopyOnWriteArrayList();

    /* renamed from: g */
    private final Runnable f25177g = new c(this);

    /* renamed from: h */
    private final Runnable f25178h = new d(this);

    /* renamed from: i */
    private final Runnable f25179i = new e(this);

    /* renamed from: j */
    private final Runnable f25180j = new f(this);

    /* renamed from: k */
    private final Runnable f25181k = new g(this);

    /* renamed from: l */
    private final a.InterfaceC0406a f25182l = new a();

    public /* synthetic */ void f() {
        a();
        b();
    }

    public /* synthetic */ void g() {
        for (ok okVar : this.f25176f) {
            okVar.d();
        }
    }

    public /* synthetic */ void h() {
        for (ok okVar : this.f25176f) {
            okVar.b();
        }
    }

    public /* synthetic */ void i() {
        for (ok okVar : this.f25176f) {
            okVar.a();
        }
    }

    public /* synthetic */ void j() {
        for (ok okVar : this.f25176f) {
            okVar.c();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        com.ironsource.lifecycle.a.b(activity);
        com.ironsource.lifecycle.a a10 = com.ironsource.lifecycle.a.a(activity);
        if (a10 != null) {
            a10.d(this.f25182l);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        d(activity);
    }

    private void a() {
        if (this.f25172b == 0) {
            this.f25173c = true;
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f25178h);
            this.f25175e = pk.PAUSED;
        }
    }

    private void b() {
        if (this.f25171a == 0 && this.f25173c) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f25179i);
            this.f25174d = true;
            this.f25175e = pk.STOPPED;
        }
    }

    public static b d() {
        return f25168m;
    }

    public pk c() {
        return this.f25175e;
    }

    public boolean e() {
        return this.f25175e == pk.STOPPED;
    }

    void a(Activity activity) {
        int i10 = this.f25172b - 1;
        this.f25172b = i10;
        if (i10 == 0) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(this.f25177g, f25170o);
        }
    }

    void b(Activity activity) {
        int i10 = this.f25172b + 1;
        this.f25172b = i10;
        if (i10 == 1) {
            if (!this.f25173c) {
                IronSourceThreadManager.INSTANCE.removeUiThreadTask(this.f25177g);
                return;
            }
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f25180j);
            this.f25173c = false;
            this.f25175e = pk.RESUMED;
        }
    }

    void c(Activity activity) {
        int i10 = this.f25171a + 1;
        this.f25171a = i10;
        if (i10 == 1 && this.f25174d) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f25181k);
            this.f25174d = false;
            this.f25175e = pk.STARTED;
        }
    }

    void d(Activity activity) {
        this.f25171a--;
        b();
    }

    public void a(Context context) {
        Application application;
        if (!f25169n.compareAndSet(false, true) || (application = (Application) context.getApplicationContext()) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
    }

    public void b(ok okVar) {
        if (this.f25176f.contains(okVar)) {
            this.f25176f.remove(okVar);
        }
    }

    public void a(ok okVar) {
        if (!IronsourceLifecycleProvider.a() || okVar == null || this.f25176f.contains(okVar)) {
            return;
        }
        this.f25176f.add(okVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements a.InterfaceC0406a {
        a() {
            b.this = r1;
        }

        @Override // com.ironsource.lifecycle.a.InterfaceC0406a
        public void a(Activity activity) {
            b.this.c(activity);
        }

        @Override // com.ironsource.lifecycle.a.InterfaceC0406a
        public void onResume(Activity activity) {
            b.this.b(activity);
        }

        @Override // com.ironsource.lifecycle.a.InterfaceC0406a
        public void b(Activity activity) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
