package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Executor;
/* compiled from: FcmBroadcastProcessor.java */
@KeepForSdk
/* loaded from: classes2.dex */
public class m {

    /* renamed from: c */
    private static final Object f19547c = new Object();

    /* renamed from: d */
    private static i1 f19548d;

    /* renamed from: a */
    private final Context f19549a;

    /* renamed from: b */
    private final Executor f19550b = new p1.b();

    public m(Context context) {
        this.f19549a = context;
    }

    private static Task<Integer> d(Context context, Intent intent) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        if (s0.b().e(context)) {
            d1.f(context, e(context, "com.google.firebase.MESSAGING_EVENT"), intent);
        } else {
            e(context, "com.google.firebase.MESSAGING_EVENT").c(intent);
        }
        return Tasks.forResult(-1);
    }

    private static i1 e(Context context, String str) {
        i1 i1Var;
        synchronized (f19547c) {
            if (f19548d == null) {
                f19548d = new i1(context, str);
            }
            i1Var = f19548d;
        }
        return i1Var;
    }

    public static /* synthetic */ Integer f(Context context, Intent intent) {
        return Integer.valueOf(s0.b().g(context, intent));
    }

    public static /* synthetic */ Integer g(Task task) {
        return 403;
    }

    public static /* synthetic */ Task h(Context context, Intent intent, Task task) {
        if (PlatformVersion.isAtLeastO() && ((Integer) task.getResult()).intValue() == 402) {
            return d(context, intent).continueWith(new p1.b(), new l());
        }
        return task;
    }

    @KeepForSdk
    public Task<Integer> i(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return j(this.f19549a, intent);
    }

    public Task<Integer> j(Context context, Intent intent) {
        boolean z10;
        boolean z11 = true;
        if (PlatformVersion.isAtLeastO() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((intent.getFlags() & 268435456) == 0) {
            z11 = false;
        }
        if (z10 && !z11) {
            return d(context, intent);
        }
        return Tasks.call(this.f19550b, new j(context, intent)).continueWithTask(this.f19550b, new k(context, intent));
    }
}
