package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TopicsSyncTask.java */
/* loaded from: classes2.dex */
public class b1 implements Runnable {

    /* renamed from: f  reason: collision with root package name */
    private static final Object f19483f = new Object();

    /* renamed from: g  reason: collision with root package name */
    private static Boolean f19484g;

    /* renamed from: h  reason: collision with root package name */
    private static Boolean f19485h;

    /* renamed from: a  reason: collision with root package name */
    private final Context f19486a;

    /* renamed from: b  reason: collision with root package name */
    private final g0 f19487b;

    /* renamed from: c  reason: collision with root package name */
    private final PowerManager.WakeLock f19488c;

    /* renamed from: d  reason: collision with root package name */
    private final a1 f19489d;

    /* renamed from: e  reason: collision with root package name */
    private final long f19490e;

    /* compiled from: TopicsSyncTask.java */
    /* loaded from: classes2.dex */
    class a extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private b1 f19491a;

        public a(b1 b1Var) {
            this.f19491a = b1Var;
        }

        public void a() {
            if (b1.b()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            b1.this.f19486a.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            b1 b1Var = this.f19491a;
            if (b1Var == null) {
                return;
            }
            if (!b1Var.i()) {
                return;
            }
            if (b1.b()) {
                Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
            }
            this.f19491a.f19489d.m(this.f19491a, 0L);
            context.unregisterReceiver(this);
            this.f19491a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b1(a1 a1Var, Context context, g0 g0Var, long j10) {
        this.f19489d = a1Var;
        this.f19486a = context;
        this.f19490e = j10;
        this.f19487b = g0Var;
        this.f19488c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    static /* synthetic */ boolean b() {
        return j();
    }

    private static String e(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    private static boolean f(Context context) {
        boolean booleanValue;
        boolean booleanValue2;
        synchronized (f19483f) {
            Boolean bool = f19485h;
            if (bool == null) {
                booleanValue = g(context, "android.permission.ACCESS_NETWORK_STATE", bool);
            } else {
                booleanValue = bool.booleanValue();
            }
            Boolean valueOf = Boolean.valueOf(booleanValue);
            f19485h = valueOf;
            booleanValue2 = valueOf.booleanValue();
        }
        return booleanValue2;
    }

    private static boolean g(Context context, String str, Boolean bool) {
        boolean z10;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context.checkCallingOrSelfPermission(str) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", e(str));
        }
        return z10;
    }

    private static boolean h(Context context) {
        boolean booleanValue;
        boolean booleanValue2;
        synchronized (f19483f) {
            Boolean bool = f19484g;
            if (bool == null) {
                booleanValue = g(context, "android.permission.WAKE_LOCK", bool);
            } else {
                booleanValue = bool.booleanValue();
            }
            Boolean valueOf = Boolean.valueOf(booleanValue);
            f19484g = valueOf;
            booleanValue2 = valueOf.booleanValue();
        }
        return booleanValue2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean i() {
        NetworkInfo networkInfo;
        boolean z10;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f19486a.getSystemService("connectivity");
        if (connectivityManager != null) {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } else {
            networkInfo = null;
        }
        if (networkInfo != null) {
            if (networkInfo.isConnected()) {
                z10 = true;
            }
        }
        z10 = false;
        return z10;
    }

    private static boolean j() {
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        PowerManager.WakeLock wakeLock;
        if (h(this.f19486a)) {
            this.f19488c.acquire(e.f19506a);
        }
        try {
            try {
                try {
                    this.f19489d.o(true);
                } catch (Throwable th2) {
                    if (h(this.f19486a)) {
                        try {
                            this.f19488c.release();
                        } catch (RuntimeException unused) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e10.getMessage());
                this.f19489d.o(false);
                if (h(this.f19486a)) {
                    wakeLock = this.f19488c;
                } else {
                    return;
                }
            }
            if (!this.f19487b.g()) {
                this.f19489d.o(false);
                if (h(this.f19486a)) {
                    try {
                        this.f19488c.release();
                    } catch (RuntimeException unused2) {
                        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                    }
                }
            } else if (f(this.f19486a) && !i()) {
                new a(this).a();
                if (h(this.f19486a)) {
                    try {
                        this.f19488c.release();
                    } catch (RuntimeException unused3) {
                        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                    }
                }
            } else {
                if (this.f19489d.s()) {
                    this.f19489d.o(false);
                } else {
                    this.f19489d.t(this.f19490e);
                }
                if (h(this.f19486a)) {
                    wakeLock = this.f19488c;
                    wakeLock.release();
                }
            }
        } catch (RuntimeException unused4) {
            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        }
    }
}
