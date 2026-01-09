package com.bumptech.glide.manager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import com.bumptech.glide.manager.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import t3.f;
/* compiled from: SingletonConnectivityReceiver.java */
/* loaded from: classes.dex */
final class q {

    /* renamed from: d  reason: collision with root package name */
    private static volatile q f9923d;

    /* renamed from: a  reason: collision with root package name */
    private final c f9924a;

    /* renamed from: b  reason: collision with root package name */
    final Set<b.a> f9925b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private boolean f9926c;

    /* compiled from: SingletonConnectivityReceiver.java */
    /* loaded from: classes.dex */
    class a implements f.b<ConnectivityManager> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f9927a;

        a(Context context) {
            this.f9927a = context;
        }

        @Override // t3.f.b
        /* renamed from: a */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f9927a.getSystemService("connectivity");
        }
    }

    /* compiled from: SingletonConnectivityReceiver.java */
    /* loaded from: classes.dex */
    class b implements b.a {
        b() {
        }

        @Override // com.bumptech.glide.manager.b.a
        public void a(boolean z10) {
            ArrayList<b.a> arrayList;
            t3.l.b();
            synchronized (q.this) {
                arrayList = new ArrayList(q.this.f9925b);
            }
            for (b.a aVar : arrayList) {
                aVar.a(z10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SingletonConnectivityReceiver.java */
    /* loaded from: classes.dex */
    public interface c {
        boolean register();

        void unregister();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SingletonConnectivityReceiver.java */
    /* loaded from: classes.dex */
    public static final class d implements c {

        /* renamed from: a  reason: collision with root package name */
        boolean f9930a;

        /* renamed from: b  reason: collision with root package name */
        final b.a f9931b;

        /* renamed from: c  reason: collision with root package name */
        private final f.b<ConnectivityManager> f9932c;

        /* renamed from: d  reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f9933d = new a();

        /* compiled from: SingletonConnectivityReceiver.java */
        /* loaded from: classes.dex */
        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: SingletonConnectivityReceiver.java */
            /* renamed from: com.bumptech.glide.manager.q$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class RunnableC0163a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ boolean f9935a;

                RunnableC0163a(boolean z10) {
                    this.f9935a = z10;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.f9935a);
                }
            }

            a() {
            }

            private void b(boolean z10) {
                t3.l.v(new RunnableC0163a(z10));
            }

            void a(boolean z10) {
                t3.l.b();
                d dVar = d.this;
                boolean z11 = dVar.f9930a;
                dVar.f9930a = z10;
                if (z11 != z10) {
                    dVar.f9931b.a(z10);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                b(false);
            }
        }

        d(f.b<ConnectivityManager> bVar, b.a aVar) {
            this.f9932c = bVar;
            this.f9931b = aVar;
        }

        @Override // com.bumptech.glide.manager.q.c
        public boolean register() {
            boolean z10;
            if (this.f9932c.get().getActiveNetwork() != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f9930a = z10;
            try {
                this.f9932c.get().registerDefaultNetworkCallback(this.f9933d);
                return true;
            } catch (RuntimeException e10) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e10);
                }
                return false;
            }
        }

        @Override // com.bumptech.glide.manager.q.c
        public void unregister() {
            this.f9932c.get().unregisterNetworkCallback(this.f9933d);
        }
    }

    private q(Context context) {
        this.f9924a = new d(t3.f.a(new a(context)), new b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q a(Context context) {
        if (f9923d == null) {
            synchronized (q.class) {
                if (f9923d == null) {
                    f9923d = new q(context.getApplicationContext());
                }
            }
        }
        return f9923d;
    }

    private void b() {
        if (!this.f9926c && !this.f9925b.isEmpty()) {
            this.f9926c = this.f9924a.register();
        }
    }

    private void c() {
        if (this.f9926c && this.f9925b.isEmpty()) {
            this.f9924a.unregister();
            this.f9926c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void d(b.a aVar) {
        this.f9925b.add(aVar);
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void e(b.a aVar) {
        this.f9925b.remove(aVar);
        c();
    }
}
