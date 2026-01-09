package h2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import j2.o;
import j2.q;
import kotlin.jvm.internal.r;
/* compiled from: NetworkStateTracker.kt */
/* loaded from: classes.dex */
public final class j extends h<f2.c> {

    /* renamed from: f  reason: collision with root package name */
    private final ConnectivityManager f44122f;

    /* renamed from: g  reason: collision with root package name */
    private final a f44123g;

    /* compiled from: NetworkStateTracker.kt */
    /* loaded from: classes.dex */
    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
            String str;
            r.g(network, "network");
            r.g(capabilities, "capabilities");
            androidx.work.n e10 = androidx.work.n.e();
            str = k.f44125a;
            e10.a(str, "Network capabilities changed: " + capabilities);
            j jVar = j.this;
            jVar.g(k.c(jVar.f44122f));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            String str;
            r.g(network, "network");
            androidx.work.n e10 = androidx.work.n.e();
            str = k.f44125a;
            e10.a(str, "Network connection lost");
            j jVar = j.this;
            jVar.g(k.c(jVar.f44122f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, k2.b taskExecutor) {
        super(context, taskExecutor);
        r.g(context, "context");
        r.g(taskExecutor, "taskExecutor");
        Object systemService = d().getSystemService("connectivity");
        r.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f44122f = (ConnectivityManager) systemService;
        this.f44123g = new a();
    }

    @Override // h2.h
    public void h() {
        String str;
        String str2;
        String str3;
        try {
            androidx.work.n e10 = androidx.work.n.e();
            str3 = k.f44125a;
            e10.a(str3, "Registering network callback");
            q.a(this.f44122f, this.f44123g);
        } catch (IllegalArgumentException e11) {
            androidx.work.n e12 = androidx.work.n.e();
            str2 = k.f44125a;
            e12.d(str2, "Received exception while registering network callback", e11);
        } catch (SecurityException e13) {
            androidx.work.n e14 = androidx.work.n.e();
            str = k.f44125a;
            e14.d(str, "Received exception while registering network callback", e13);
        }
    }

    @Override // h2.h
    public void i() {
        String str;
        String str2;
        String str3;
        try {
            androidx.work.n e10 = androidx.work.n.e();
            str3 = k.f44125a;
            e10.a(str3, "Unregistering network callback");
            o.c(this.f44122f, this.f44123g);
        } catch (IllegalArgumentException e11) {
            androidx.work.n e12 = androidx.work.n.e();
            str2 = k.f44125a;
            e12.d(str2, "Received exception while unregistering network callback", e11);
        } catch (SecurityException e13) {
            androidx.work.n e14 = androidx.work.n.e();
            str = k.f44125a;
            e14.d(str, "Received exception while unregistering network callback", e13);
        }
    }

    @Override // h2.h
    /* renamed from: k */
    public f2.c e() {
        return k.c(this.f44122f);
    }
}
