package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WithinAppServiceConnection.java */
/* loaded from: classes2.dex */
public class i1 implements ServiceConnection {

    /* renamed from: a */
    private final Context f19532a;

    /* renamed from: b */
    private final Intent f19533b;

    /* renamed from: c */
    private final ScheduledExecutorService f19534c;

    /* renamed from: d */
    private final Queue<a> f19535d;

    /* renamed from: e */
    private f1 f19536e;

    /* renamed from: f */
    private boolean f19537f;

    /* compiled from: WithinAppServiceConnection.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a */
        final Intent f19538a;

        /* renamed from: b */
        private final TaskCompletionSource<Void> f19539b = new TaskCompletionSource<>();

        a(Intent intent) {
            this.f19538a = intent;
        }

        public /* synthetic */ void f() {
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + this.f19538a.getAction() + " Releasing WakeLock.");
            d();
        }

        void c(ScheduledExecutorService scheduledExecutorService) {
            boolean z10;
            long j10;
            if ((this.f19538a.getFlags() & 268435456) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            g1 g1Var = new g1(this);
            if (z10) {
                j10 = d1.f19503a;
            } else {
                j10 = 9000;
            }
            e().addOnCompleteListener(scheduledExecutorService, new h1(scheduledExecutorService.schedule(g1Var, j10, TimeUnit.MILLISECONDS)));
        }

        public void d() {
            this.f19539b.trySetResult(null);
        }

        Task<Void> e() {
            return this.f19539b.getTask();
        }
    }

    public i1(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, new NamedThreadFactory("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    private void a() {
        while (!this.f19535d.isEmpty()) {
            this.f19535d.poll().d();
        }
    }

    private synchronized void b() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "flush queue called");
        }
        while (!this.f19535d.isEmpty()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "found intent to be delivered");
            }
            f1 f1Var = this.f19536e;
            if (f1Var != null && f1Var.isBinderAlive()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f19536e.c(this.f19535d.poll());
            } else {
                d();
                return;
            }
        }
    }

    private void d() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("binder is dead. start connection? ");
            sb2.append(!this.f19537f);
            Log.d("FirebaseMessaging", sb2.toString());
        }
        if (this.f19537f) {
            return;
        }
        this.f19537f = true;
        try {
        } catch (SecurityException e10) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e10);
        }
        if (ConnectionTracker.getInstance().bindService(this.f19532a, this.f19533b, this, 65)) {
            return;
        }
        Log.e("FirebaseMessaging", "binding to the service failed");
        this.f19537f = false;
        a();
    }

    public synchronized Task<Void> c(Intent intent) {
        a aVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
        }
        aVar = new a(intent);
        aVar.c(this.f19534c);
        this.f19535d.add(aVar);
        b();
        return aVar.e();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
        }
        this.f19537f = false;
        if (!(iBinder instanceof f1)) {
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            a();
            return;
        }
        this.f19536e = (f1) iBinder;
        b();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        b();
    }

    i1(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f19535d = new ArrayDeque();
        this.f19537f = false;
        Context applicationContext = context.getApplicationContext();
        this.f19532a = applicationContext;
        this.f19533b = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f19534c = scheduledExecutorService;
    }
}
