package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.inmobi.media.cc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0841cc {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap f22353a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public static C0826bc f22354b;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f22355c;

    public static void a() {
        kotlin.jvm.internal.r.f("cc", "TAG");
        b("android.intent.action.ACTION_SHUTDOWN");
        b("android.intent.action.REBOOT");
        E3 e32 = E3.f21428a;
        if (e32.H()) {
            b("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        b("android.intent.action.USER_PRESENT");
        if (e32.x()) {
            b("SYSTEM_CONNECTIVITY_CHANGE");
        } else {
            b("android.net.conn.CONNECTIVITY_CHANGE");
        }
        f22353a.clear();
    }

    public static void b() {
        kotlin.jvm.internal.r.f("cc", "TAG");
        a("android.intent.action.ACTION_SHUTDOWN");
        a("android.intent.action.REBOOT");
        E3 e32 = E3.f21428a;
        if (e32.H()) {
            a("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        a("android.intent.action.USER_PRESENT");
        if (e32.x()) {
            a("SYSTEM_CONNECTIVITY_CHANGE");
        } else {
            a("android.net.conn.CONNECTIVITY_CHANGE");
        }
    }

    public static void b(String str) {
        Context d10 = Kb.d();
        if (d10 != null) {
            if (E3.f21428a.x() && kotlin.jvm.internal.r.b("SYSTEM_CONNECTIVITY_CHANGE", str) && f22354b != null) {
                Object systemService = d10.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    C0826bc c0826bc = f22354b;
                    kotlin.jvm.internal.r.d(c0826bc);
                    connectivityManager.unregisterNetworkCallback(c0826bc);
                    f22354b = null;
                    return;
                }
                return;
            }
            ConcurrentHashMap concurrentHashMap = f22353a;
            if (concurrentHashMap.get(str) != null) {
                d10.unregisterReceiver((BroadcastReceiver) concurrentHashMap.get(str));
                concurrentHashMap.remove(str);
            }
        }
    }

    public static void a(String str) {
        Context d10 = Kb.d();
        if (d10 != null) {
            if (E3.f21428a.x() && kotlin.jvm.internal.r.b("SYSTEM_CONNECTIVITY_CHANGE", str)) {
                Object systemService = d10.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    C0826bc c0826bc = new C0826bc();
                    f22354b = c0826bc;
                    connectivityManager.registerDefaultNetworkCallback(c0826bc);
                    return;
                }
                return;
            }
            ConcurrentHashMap concurrentHashMap = f22353a;
            if (concurrentHashMap.get(str) == null) {
                C0811ac c0811ac = new C0811ac();
                concurrentHashMap.put(str, c0811ac);
                AbstractC1152y2.a(d10, c0811ac, new IntentFilter(str));
            }
        }
    }

    public static final void a(Context context, Intent intent) {
        boolean x10;
        kotlin.jvm.internal.r.f("cc", "TAG");
        if (intent.getAction() != null) {
            try {
                kotlin.jvm.internal.r.f("cc", "TAG");
                intent.getAction();
                boolean z10 = false;
                if (!kotlin.jvm.internal.r.b("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
                    x10 = kotlin.text.u.x("android.os.action.DEVICE_IDLE_MODE_CHANGED", intent.getAction(), true);
                    if (x10) {
                        Object systemService = context.getSystemService("power");
                        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                        if (powerManager != null && E3.f21428a.H()) {
                            z10 = powerManager.isDeviceIdleMode();
                        }
                        if (z10 == f22355c || !E3.f21428a.H()) {
                            return;
                        }
                        kotlin.jvm.internal.r.f("cc", "TAG");
                        Kb.f().b(new C0816b2(11, 4, String.valueOf(z10)));
                    } else if (kotlin.jvm.internal.r.b("android.intent.action.USER_PRESENT", intent.getAction())) {
                        kotlin.jvm.internal.r.f("cc", "TAG");
                        Kb.f().b(new C0816b2(100, 6, (String) null));
                    } else if (kotlin.jvm.internal.r.b("android.intent.action.ACTION_SHUTDOWN", intent.getAction())) {
                        kotlin.jvm.internal.r.f("cc", "TAG");
                        Kb.f().b(new C0816b2(1, 6, (String) null));
                        for (Map.Entry entry : f22353a.entrySet()) {
                            b((String) entry.getKey());
                        }
                        f22353a.clear();
                        f22354b = null;
                    } else if (kotlin.jvm.internal.r.b("android.intent.action.REBOOT", intent.getAction())) {
                        kotlin.jvm.internal.r.f("cc", "TAG");
                        Kb.f().b(new C0816b2(2, 6, (String) null));
                        for (Map.Entry entry2 : f22353a.entrySet()) {
                            b((String) entry2.getKey());
                        }
                        f22353a.clear();
                        f22354b = null;
                    } else {
                        kotlin.jvm.internal.r.f("cc", "TAG");
                        Kb.f().b(new C0816b2(99, 4, intent.getAction()));
                    }
                } else {
                    Object systemService2 = context.getSystemService("connectivity");
                    ConnectivityManager connectivityManager = systemService2 instanceof ConnectivityManager ? (ConnectivityManager) systemService2 : null;
                    if (connectivityManager != null) {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || activeNetworkInfo.isConnected() != f22355c) {
                            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                                z10 = true;
                            }
                            f22355c = z10;
                            kotlin.jvm.internal.r.f("cc", "TAG");
                            Kb.f().b(new C0816b2(10, 4, f22355c ? "available" : "lost"));
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }
}
