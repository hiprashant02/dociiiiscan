package j2;

import android.net.ConnectivityManager;
import android.net.Network;
/* compiled from: NetworkApi23.kt */
/* loaded from: classes.dex */
public final class p {
    public static final Network a(ConnectivityManager connectivityManager) {
        kotlin.jvm.internal.r.g(connectivityManager, "<this>");
        return connectivityManager.getActiveNetwork();
    }
}
