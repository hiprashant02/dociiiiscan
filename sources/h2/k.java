package h2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import j2.o;
import j2.p;
import kotlin.jvm.internal.r;
/* compiled from: NetworkStateTracker.kt */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private static final String f44125a;

    static {
        String i10 = androidx.work.n.i("NetworkStateTracker");
        r.f(i10, "tagWithPrefix(\"NetworkStateTracker\")");
        f44125a = i10;
    }

    public static final h<f2.c> a(Context context, k2.b taskExecutor) {
        r.g(context, "context");
        r.g(taskExecutor, "taskExecutor");
        return new j(context, taskExecutor);
    }

    public static final f2.c c(ConnectivityManager connectivityManager) {
        boolean z10;
        r.g(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z11 = true;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean d10 = d(connectivityManager);
        boolean a10 = androidx.core.net.a.a(connectivityManager);
        if (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) {
            z11 = false;
        }
        return new f2.c(z10, d10, a10, z11);
    }

    public static final boolean d(ConnectivityManager connectivityManager) {
        r.g(connectivityManager, "<this>");
        try {
            NetworkCapabilities a10 = o.a(connectivityManager, p.a(connectivityManager));
            if (a10 == null) {
                return false;
            }
            return o.b(a10, 16);
        } catch (SecurityException e10) {
            androidx.work.n.e().d(f44125a, "Unable to validate active network", e10);
            return false;
        }
    }
}
