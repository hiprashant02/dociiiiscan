package j2;

import android.net.ConnectivityManager;
/* compiled from: NetworkApi24.kt */
/* loaded from: classes.dex */
public final class q {
    public static final void a(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        kotlin.jvm.internal.r.g(connectivityManager, "<this>");
        kotlin.jvm.internal.r.g(networkCallback, "networkCallback");
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }
}
