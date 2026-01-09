package lj;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.util.Log;
import com.google.common.base.o;
import io.grpc.ConnectivityState;
import io.grpc.ManagedChannelProvider;
import io.grpc.MethodDescriptor;
import io.grpc.f;
import io.grpc.n0;
import io.grpc.o0;
import io.grpc.v;
/* compiled from: AndroidChannelBuilder.java */
/* loaded from: classes5.dex */
public final class a extends v<a> {

    /* renamed from: c  reason: collision with root package name */
    private static final ManagedChannelProvider f48555c = j();

    /* renamed from: a  reason: collision with root package name */
    private final o0<?> f48556a;

    /* renamed from: b  reason: collision with root package name */
    private Context f48557b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AndroidChannelBuilder.java */
    /* loaded from: classes5.dex */
    public static final class b extends n0 {

        /* renamed from: a  reason: collision with root package name */
        private final n0 f48558a;

        /* renamed from: b  reason: collision with root package name */
        private final Context f48559b;

        /* renamed from: c  reason: collision with root package name */
        private final ConnectivityManager f48560c;

        /* renamed from: d  reason: collision with root package name */
        private final Object f48561d = new Object();

        /* renamed from: e  reason: collision with root package name */
        private Runnable f48562e;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AndroidChannelBuilder.java */
        /* renamed from: lj.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class RunnableC0625a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ c f48563a;

            RunnableC0625a(c cVar) {
                this.f48563a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f48560c.unregisterNetworkCallback(this.f48563a);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AndroidChannelBuilder.java */
        /* renamed from: lj.a$b$b  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class RunnableC0626b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d f48565a;

            RunnableC0626b(d dVar) {
                this.f48565a = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f48559b.unregisterReceiver(this.f48565a);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: AndroidChannelBuilder.java */
        /* loaded from: classes5.dex */
        public class c extends ConnectivityManager.NetworkCallback {
            private c() {
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                b.this.f48558a.i();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onBlockedStatusChanged(Network network, boolean z10) {
                if (!z10) {
                    b.this.f48558a.i();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: AndroidChannelBuilder.java */
        /* loaded from: classes5.dex */
        public class d extends BroadcastReceiver {

            /* renamed from: a  reason: collision with root package name */
            private boolean f48568a;

            private d() {
                this.f48568a = false;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean z10;
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                boolean z11 = this.f48568a;
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f48568a = z10;
                if (z10 && !z11) {
                    b.this.f48558a.i();
                }
            }
        }

        b(n0 n0Var, Context context) {
            this.f48558a = n0Var;
            this.f48559b = context;
            if (context != null) {
                this.f48560c = (ConnectivityManager) context.getSystemService("connectivity");
                try {
                    p();
                    return;
                } catch (SecurityException e10) {
                    Log.w("AndroidChannelBuilder", "Failed to configure network monitoring. Does app have ACCESS_NETWORK_STATE permission?", e10);
                    return;
                }
            }
            this.f48560c = null;
        }

        private void p() {
            if (this.f48560c != null) {
                c cVar = new c();
                this.f48560c.registerDefaultNetworkCallback(cVar);
                this.f48562e = new RunnableC0625a(cVar);
                return;
            }
            d dVar = new d();
            this.f48559b.registerReceiver(dVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f48562e = new RunnableC0626b(dVar);
        }

        private void q() {
            synchronized (this.f48561d) {
                Runnable runnable = this.f48562e;
                if (runnable != null) {
                    runnable.run();
                    this.f48562e = null;
                }
            }
        }

        @Override // io.grpc.d
        public String a() {
            return this.f48558a.a();
        }

        @Override // io.grpc.d
        public <RequestT, ResponseT> f<RequestT, ResponseT> h(MethodDescriptor<RequestT, ResponseT> methodDescriptor, io.grpc.c cVar) {
            return this.f48558a.h(methodDescriptor, cVar);
        }

        @Override // io.grpc.n0
        public void i() {
            this.f48558a.i();
        }

        @Override // io.grpc.n0
        public ConnectivityState j(boolean z10) {
            return this.f48558a.j(z10);
        }

        @Override // io.grpc.n0
        public void k(ConnectivityState connectivityState, Runnable runnable) {
            this.f48558a.k(connectivityState, runnable);
        }

        @Override // io.grpc.n0
        public n0 l() {
            q();
            return this.f48558a.l();
        }
    }

    private a(o0<?> o0Var) {
        this.f48556a = (o0) o.o(o0Var, "delegateBuilder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:18:0x0035
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    private static io.grpc.ManagedChannelProvider j() {
        /*
            java.lang.String r0 = "AndroidChannelBuilder"
            r1 = 0
            java.lang.Class<io.grpc.okhttp.d> r2 = io.grpc.okhttp.d.class
            java.lang.Class<io.grpc.ManagedChannelProvider> r3 = io.grpc.ManagedChannelProvider.class
            java.lang.Class r2 = r2.asSubclass(r3)     // Catch: java.lang.ClassCastException -> L2e
            r3 = 0
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L27
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch: java.lang.Exception -> L27
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L27
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.Exception -> L27
            io.grpc.ManagedChannelProvider r2 = (io.grpc.ManagedChannelProvider) r2     // Catch: java.lang.Exception -> L27
            boolean r3 = io.grpc.e0.a(r2)
            if (r3 != 0) goto L26
            java.lang.String r2 = "OkHttpChannelProvider.isAvailable() returned false"
            android.util.Log.w(r0, r2)
            return r1
        L26:
            return r2
        L27:
            r2 = move-exception
            java.lang.String r3 = "Failed to construct OkHttpChannelProvider"
            android.util.Log.w(r0, r3, r2)
            return r1
        L2e:
            r2 = move-exception
            java.lang.String r3 = "Couldn't cast OkHttpChannelProvider to ManagedChannelProvider"
            android.util.Log.w(r0, r3, r2)
            return r1
        L35:
            r2 = move-exception
            java.lang.String r3 = "Failed to find OkHttpChannelProvider"
            android.util.Log.w(r0, r3, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: lj.a.j():io.grpc.ManagedChannelProvider");
    }

    public static a k(o0<?> o0Var) {
        return new a(o0Var);
    }

    @Override // io.grpc.o0
    public n0 a() {
        return new b(this.f48556a.a(), this.f48557b);
    }

    @Override // io.grpc.v
    protected o0<?> e() {
        return this.f48556a;
    }

    public a i(Context context) {
        this.f48557b = context;
        return this;
    }
}
