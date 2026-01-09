package com.google.firebase.firestore.remote;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Bundle;
import com.google.firebase.firestore.remote.ConnectivityMonitor;
import com.google.firebase.firestore.util.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: AndroidConnectivityMonitor.java */
/* loaded from: classes2.dex */
public final class j implements ConnectivityMonitor {

    /* renamed from: a */
    private final Context f19192a;

    /* renamed from: b */
    private final ConnectivityManager f19193b;

    /* renamed from: c */
    private Runnable f19194c;

    /* renamed from: d */
    private final List<xc.h<ConnectivityMonitor.NetworkStatus>> f19195d = new ArrayList();

    /* compiled from: AndroidConnectivityMonitor.java */
    /* loaded from: classes2.dex */
    public class c extends ConnectivityManager.NetworkCallback {
        private c() {
            j.this = r1;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            j.this.k(true);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            j.this.k(false);
        }

        /* synthetic */ c(j jVar, a aVar) {
            this();
        }
    }

    public j(Context context) {
        boolean z10;
        if (context != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Context must be non-null", new Object[0]);
        this.f19192a = context;
        this.f19193b = (ConnectivityManager) context.getSystemService("connectivity");
        f();
        g();
    }

    private void f() {
        Application application = (Application) this.f19192a.getApplicationContext();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        application.registerActivityLifecycleCallbacks(new a(atomicBoolean));
        application.registerComponentCallbacks(new b(atomicBoolean));
    }

    private void g() {
        if (this.f19193b != null) {
            c cVar = new c(this, null);
            this.f19193b.registerDefaultNetworkCallback(cVar);
            this.f19194c = new h(this, cVar);
            return;
        }
        d dVar = new d(this, null);
        this.f19192a.registerReceiver(dVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f19194c = new i(this, dVar);
    }

    public boolean h() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f19192a.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public /* synthetic */ void i(c cVar) {
        this.f19193b.unregisterNetworkCallback(cVar);
    }

    public /* synthetic */ void j(d dVar) {
        this.f19192a.unregisterReceiver(dVar);
    }

    public void k(boolean z10) {
        ConnectivityMonitor.NetworkStatus networkStatus;
        synchronized (this.f19195d) {
            for (xc.h<ConnectivityMonitor.NetworkStatus> hVar : this.f19195d) {
                if (z10) {
                    networkStatus = ConnectivityMonitor.NetworkStatus.REACHABLE;
                } else {
                    networkStatus = ConnectivityMonitor.NetworkStatus.UNREACHABLE;
                }
                hVar.accept(networkStatus);
            }
        }
    }

    @Override // com.google.firebase.firestore.remote.ConnectivityMonitor
    public void a(xc.h<ConnectivityMonitor.NetworkStatus> hVar) {
        synchronized (this.f19195d) {
            this.f19195d.add(hVar);
        }
    }

    public void l() {
        Logger.a("AndroidConnectivityMonitor", "App has entered the foreground.", new Object[0]);
        if (h()) {
            k(true);
        }
    }

    /* compiled from: AndroidConnectivityMonitor.java */
    /* loaded from: classes2.dex */
    public class d extends BroadcastReceiver {

        /* renamed from: a */
        private boolean f19201a;

        private d() {
            j.this = r1;
            this.f19201a = false;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean h10 = j.this.h();
            if (j.this.h() && !this.f19201a) {
                j.this.k(true);
            } else if (!h10 && this.f19201a) {
                j.this.k(false);
            }
            this.f19201a = h10;
        }

        /* synthetic */ d(j jVar, a aVar) {
            this();
        }
    }

    /* compiled from: AndroidConnectivityMonitor.java */
    /* loaded from: classes2.dex */
    public class b implements ComponentCallbacks2 {

        /* renamed from: a */
        final /* synthetic */ AtomicBoolean f19198a;

        b(AtomicBoolean atomicBoolean) {
            j.this = r1;
            this.f19198a = atomicBoolean;
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            if (i10 == 20) {
                this.f19198a.set(true);
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }
    }

    /* compiled from: AndroidConnectivityMonitor.java */
    /* loaded from: classes2.dex */
    public class a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        final /* synthetic */ AtomicBoolean f19196a;

        a(AtomicBoolean atomicBoolean) {
            j.this = r1;
            this.f19196a = atomicBoolean;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (this.f19196a.compareAndSet(true, false)) {
                j.this.l();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (this.f19196a.compareAndSet(true, false)) {
                j.this.l();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f19196a.compareAndSet(true, false)) {
                j.this.l();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
