package com.cv.lufick.common.helper;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
/* loaded from: classes2.dex */
public final class NetChecks {

    /* loaded from: classes2.dex */
    public enum OnlineState {
        OFFLINE,
        UNVALIDATED,
        ONLINE
    }

    public static OnlineState a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return OnlineState.OFFLINE;
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                return OnlineState.OFFLINE;
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                return OnlineState.OFFLINE;
            }
            if (!networkCapabilities.hasCapability(12)) {
                return OnlineState.OFFLINE;
            }
            if (networkCapabilities.hasCapability(16)) {
                return OnlineState.ONLINE;
            }
            return OnlineState.UNVALIDATED;
        } catch (Exception e10) {
            o6.a.h(e10);
            return OnlineState.OFFLINE;
        }
    }

    public static boolean b(Context context) {
        if (a(context) == OnlineState.ONLINE) {
            return true;
        }
        return false;
    }
}
