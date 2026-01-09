package com.ironsource;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.ironsource.b9;
import com.ironsource.mediationsdk.logger.IronLog;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class y8 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f28468a = "NETWORK_TYPE_WIFI";

    /* renamed from: b  reason: collision with root package name */
    public static final String f28469b = "NETWORK_TYPE_VPN";

    /* renamed from: c  reason: collision with root package name */
    public static final String f28470c = "NETWORK_TYPE_ETHERNET";

    /* renamed from: d  reason: collision with root package name */
    public static final String f28471d = "NETWORK_TYPE_UNKNOWN";

    /* renamed from: e  reason: collision with root package name */
    public static final String f28472e = "notReachable";

    /* renamed from: f  reason: collision with root package name */
    public static final String f28473f = "PHONE_TYPE_NONE";

    /* renamed from: g  reason: collision with root package name */
    public static final String f28474g = "NETWORK_TYPE_GPRS";

    /* renamed from: h  reason: collision with root package name */
    public static final String f28475h = "NETWORK_TYPE_EDGE";

    /* renamed from: i  reason: collision with root package name */
    public static final String f28476i = "NETWORK_TYPE_UMTS";

    /* renamed from: j  reason: collision with root package name */
    public static final String f28477j = "NETWORK_TYPE_CDMA";

    /* renamed from: k  reason: collision with root package name */
    public static final String f28478k = "NETWORK_TYPE_EVDO_0";

    /* renamed from: l  reason: collision with root package name */
    public static final String f28479l = "NETWORK_TYPE_EVDO_A";

    /* renamed from: m  reason: collision with root package name */
    public static final String f28480m = "NETWORK_TYPE_1xRTT";

    /* renamed from: n  reason: collision with root package name */
    public static final String f28481n = "NETWORK_TYPE_HSDPA";

    /* renamed from: o  reason: collision with root package name */
    public static final String f28482o = "NETWORK_TYPE_HSUPA";

    /* renamed from: p  reason: collision with root package name */
    public static final String f28483p = "NETWORK_TYPE_HSPA";

    /* renamed from: q  reason: collision with root package name */
    public static final String f28484q = "NETWORK_TYPE_IDEN";

    /* renamed from: r  reason: collision with root package name */
    public static final String f28485r = "NETWORK_TYPE_EVDO_B";

    /* renamed from: s  reason: collision with root package name */
    public static final String f28486s = "NETWORK_TYPE_LTE";

    /* renamed from: t  reason: collision with root package name */
    public static final String f28487t = "NETWORK_TYPE_EHRPD";

    /* renamed from: u  reason: collision with root package name */
    public static final String f28488u = "NETWORK_TYPE_HSPAP";

    /* renamed from: v  reason: collision with root package name */
    public static final String f28489v = "NETWORK_TYPE_GSM";

    /* renamed from: w  reason: collision with root package name */
    public static final String f28490w = "NETWORK_TYPE_TD_SCDMA";

    /* renamed from: x  reason: collision with root package name */
    public static final String f28491x = "NETWORK_TYPE_IWLAN";

    /* renamed from: y  reason: collision with root package name */
    public static final String f28492y = "NETWORK_TYPE_LTE_CA";

    /* renamed from: z  reason: collision with root package name */
    public static final String f28493z = "NETWORK_TYPE_NR";

    public static Network a(Context context) {
        if (context == null) {
            return null;
        }
        return a((ConnectivityManager) context.getSystemService("connectivity"));
    }

    public static String b(Context context) {
        return a(a(context), context);
    }

    private static String c(Context context) {
        String a10 = x8.a(context);
        if (TextUtils.isEmpty(a10)) {
            return "none";
        }
        return a10;
    }

    public static String d(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            Network a10 = a(connectivityManager);
            if (a10 == null) {
                return f28472e;
            }
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(a10);
                if (networkCapabilities == null) {
                    return f28471d;
                }
                if (networkCapabilities.hasTransport(1)) {
                    return f28468a;
                }
                if (networkCapabilities.hasTransport(0) && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                    return a(activeNetworkInfo.getSubtype());
                }
            } catch (Throwable th2) {
                o9.d().a(th2);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("Error getting network capabilities: " + th2);
            }
        }
        return f28471d;
    }

    public static boolean e(Context context) {
        return b(context, a(context)).equals("vpn");
    }

    private static Network a(ConnectivityManager connectivityManager) {
        try {
            return connectivityManager.getActiveNetwork();
        } catch (Throwable th2) {
            o9.d().a(th2);
            return null;
        }
    }

    private static String b(Context context, Network network) {
        NetworkCapabilities networkCapabilities;
        if (network != null && context != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) == null) {
                    return "";
                }
                if (networkCapabilities.hasTransport(1)) {
                    return x8.f28357b;
                }
                if (networkCapabilities.hasTransport(0)) {
                    return x8.f28362g;
                }
                if (networkCapabilities.hasTransport(4)) {
                    return "vpn";
                }
                if (networkCapabilities.hasTransport(3)) {
                    return x8.f28360e;
                }
                if (networkCapabilities.hasTransport(5)) {
                    return x8.f28363h;
                }
                if (networkCapabilities.hasTransport(6)) {
                    return x8.f28364i;
                }
                if (networkCapabilities.hasTransport(2)) {
                    return x8.f28359d;
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }
        return "";
    }

    private static String a(int i10) {
        switch (i10) {
            case 0:
                return f28473f;
            case 1:
                return f28474g;
            case 2:
                return f28475h;
            case 3:
                return f28476i;
            case 4:
                return f28477j;
            case 5:
                return f28478k;
            case 6:
                return f28479l;
            case 7:
                return f28480m;
            case 8:
                return f28481n;
            case 9:
                return f28482o;
            case 10:
                return f28483p;
            case 11:
                return f28484q;
            case 12:
                return f28485r;
            case 13:
                return f28486s;
            case 14:
                return f28487t;
            case 15:
                return f28488u;
            case 16:
                return f28489v;
            case 17:
                return f28490w;
            case 18:
                return f28491x;
            case 19:
                return f28492y;
            case 20:
                return f28493z;
            default:
                return f28471d;
        }
    }

    public static String a(Network network, Context context) {
        if (context == null) {
            return "none";
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (network == null || connectivityManager == null) {
            return "none";
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities == null) {
                return c(context);
            }
            return networkCapabilities.hasTransport(1) ? x8.f28357b : networkCapabilities.hasTransport(0) ? x8.f28356a : c(context);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return "none";
        }
    }

    public static JSONObject a(Context context, Network network) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (network != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null) {
                    jSONObject.put("networkCapabilities", networkCapabilities.toString());
                    jSONObject.put("downloadSpeed", networkCapabilities.getLinkDownstreamBandwidthKbps());
                    jSONObject.put("uploadSpeed", networkCapabilities.getLinkUpstreamBandwidthKbps());
                    jSONObject.put(b9.i.f23699v, e(context));
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }
        return jSONObject;
    }
}
