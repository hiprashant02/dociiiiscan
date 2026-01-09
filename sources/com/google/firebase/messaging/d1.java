package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.stats.WakeLock;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WakeLockHolder.java */
/* loaded from: classes2.dex */
public final class d1 {

    /* renamed from: a  reason: collision with root package name */
    static final long f19503a = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: b  reason: collision with root package name */
    private static final Object f19504b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private static WakeLock f19505c;

    private static void b(Context context) {
        if (f19505c == null) {
            WakeLock wakeLock = new WakeLock(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f19505c = wakeLock;
            wakeLock.setReferenceCounted(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Intent intent) {
        synchronized (f19504b) {
            if (f19505c != null && d(intent)) {
                g(intent, false);
                f19505c.release();
            }
        }
    }

    static boolean d(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(Context context, i1 i1Var, Intent intent) {
        synchronized (f19504b) {
            b(context);
            boolean d10 = d(intent);
            g(intent, true);
            if (!d10) {
                f19505c.acquire(f19503a);
            }
            i1Var.c(intent).addOnCompleteListener(new p1.b(), new c1(intent));
        }
    }

    private static void g(Intent intent, boolean z10) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ComponentName h(Context context, Intent intent) {
        synchronized (f19504b) {
            b(context);
            boolean d10 = d(intent);
            g(intent, true);
            ComponentName startService = context.startService(intent);
            if (startService == null) {
                return null;
            }
            if (!d10) {
                f19505c.acquire(f19503a);
            }
            return startService;
        }
    }
}
