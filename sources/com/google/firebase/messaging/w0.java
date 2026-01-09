package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SyncTask.java */
/* loaded from: classes2.dex */
public class w0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final long f19647a;

    /* renamed from: b  reason: collision with root package name */
    private final PowerManager.WakeLock f19648b;

    /* renamed from: c  reason: collision with root package name */
    private final FirebaseMessaging f19649c;
    @VisibleForTesting

    /* renamed from: d  reason: collision with root package name */
    ExecutorService f19650d = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("firebase-iid-executor"));

    /* compiled from: SyncTask.java */
    @VisibleForTesting
    /* loaded from: classes2.dex */
    static class a extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private w0 f19651a;

        public a(w0 w0Var) {
            this.f19651a = w0Var;
        }

        public void a() {
            if (w0.c()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            this.f19651a.b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            w0 w0Var = this.f19651a;
            if (w0Var == null || !w0Var.d()) {
                return;
            }
            if (w0.c()) {
                Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
            }
            this.f19651a.f19649c.k(this.f19651a, 0L);
            this.f19651a.b().unregisterReceiver(this);
            this.f19651a = null;
        }
    }

    @VisibleForTesting
    public w0(FirebaseMessaging firebaseMessaging, long j10) {
        this.f19649c = firebaseMessaging;
        this.f19647a = j10;
        PowerManager.WakeLock newWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f19648b = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    static boolean c() {
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            return false;
        }
        return true;
    }

    Context b() {
        return this.f19649c.l();
    }

    boolean d() {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
        if (connectivityManager != null) {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } else {
            networkInfo = null;
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    @VisibleForTesting
    boolean e() {
        try {
            if (this.f19649c.j() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Token successfully retrieved");
                return true;
            } else {
                return true;
            }
        } catch (IOException e10) {
            if (b0.g(e10.getMessage())) {
                Log.w("FirebaseMessaging", "Token retrieval failed: " + e10.getMessage() + ". Will retry token retrieval");
                return false;
            } else if (e10.getMessage() == null) {
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            } else {
                throw e10;
            }
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (s0.b().e(b())) {
            this.f19648b.acquire();
        }
        try {
            try {
                this.f19649c.C(true);
            } catch (IOException e10) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e10.getMessage() + ". Won't retry the operation.");
                this.f19649c.C(false);
                if (!s0.b().e(b())) {
                    return;
                }
            }
            if (!this.f19649c.u()) {
                this.f19649c.C(false);
                if (s0.b().e(b())) {
                    this.f19648b.release();
                }
            } else if (s0.b().d(b()) && !d()) {
                new a(this).a();
                if (s0.b().e(b())) {
                    this.f19648b.release();
                }
            } else {
                if (e()) {
                    this.f19649c.C(false);
                } else {
                    this.f19649c.G(this.f19647a);
                }
                if (!s0.b().e(b())) {
                    return;
                }
                this.f19648b.release();
            }
        } catch (Throwable th2) {
            if (s0.b().e(b())) {
                this.f19648b.release();
            }
            throw th2;
        }
    }
}
