package bi;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import android.os.Looper;
import bi.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.r;
/* compiled from: NetworkObserver.kt */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Context f7697a;

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f7698b;

    /* renamed from: c  reason: collision with root package name */
    private bi.a f7699c;

    /* renamed from: d  reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f7700d;

    /* compiled from: NetworkObserver.kt */
    /* loaded from: classes3.dex */
    public interface a {
        void onNetworkAvailable();

        void onNetworkUnavailable();
    }

    /* compiled from: NetworkObserver.kt */
    /* renamed from: bi.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0117b extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f7701a = new Handler(Looper.getMainLooper());

        C0117b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(b this$0) {
            r.g(this$0, "this$0");
            for (a aVar : this$0.c()) {
                aVar.onNetworkAvailable();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(b this$0) {
            r.g(this$0, "this$0");
            for (a aVar : this$0.c()) {
                aVar.onNetworkUnavailable();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            r.g(network, "network");
            Handler handler = this.f7701a;
            final b bVar = b.this;
            handler.post(new Runnable() { // from class: bi.c
                @Override // java.lang.Runnable
                public final void run() {
                    b.C0117b.c(b.this);
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            r.g(network, "network");
            Handler handler = this.f7701a;
            final b bVar = b.this;
            handler.post(new Runnable() { // from class: bi.d
                @Override // java.lang.Runnable
                public final void run() {
                    b.C0117b.d(b.this);
                }
            });
        }
    }

    public b(Context context) {
        r.g(context, "context");
        this.f7697a = context;
        this.f7698b = new ArrayList();
    }

    private final void b(Context context) {
        C0117b c0117b = new C0117b();
        this.f7700d = c0117b;
        Object systemService = context.getSystemService("connectivity");
        r.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ((ConnectivityManager) systemService).registerDefaultNetworkCallback(c0117b);
    }

    public final void a() {
        ConnectivityManager.NetworkCallback networkCallback = this.f7700d;
        if (networkCallback == null) {
            return;
        }
        Object systemService = this.f7697a.getSystemService("connectivity");
        r.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ((ConnectivityManager) systemService).unregisterNetworkCallback(networkCallback);
        this.f7698b.clear();
        this.f7700d = null;
        this.f7699c = null;
    }

    public final List<a> c() {
        return this.f7698b;
    }

    public final void d() {
        b(this.f7697a);
    }
}
