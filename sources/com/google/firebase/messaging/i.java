package com.google.firebase.messaging;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.f1;
import java.util.concurrent.ExecutorService;
/* compiled from: EnhancedIntentService.java */
/* loaded from: classes2.dex */
public abstract class i extends Service {

    /* renamed from: b */
    private Binder f19526b;

    /* renamed from: d */
    private int f19528d;

    /* renamed from: a */
    final ExecutorService f19525a = n.d();

    /* renamed from: c */
    private final Object f19527c = new Object();

    /* renamed from: e */
    private int f19529e = 0;

    /* compiled from: EnhancedIntentService.java */
    /* loaded from: classes2.dex */
    class a implements f1.a {
        a() {
            i.this = r1;
        }

        @Override // com.google.firebase.messaging.f1.a
        @KeepForSdk
        public Task<Void> a(Intent intent) {
            return i.this.j(intent);
        }
    }

    private void d(Intent intent) {
        if (intent != null) {
            d1.c(intent);
        }
        synchronized (this.f19527c) {
            int i10 = this.f19529e - 1;
            this.f19529e = i10;
            if (i10 == 0) {
                k(this.f19528d);
            }
        }
    }

    public /* synthetic */ void h(Intent intent, Task task) {
        d(intent);
    }

    public /* synthetic */ void i(Intent intent, TaskCompletionSource taskCompletionSource) {
        try {
            f(intent);
        } finally {
            taskCompletionSource.setResult(null);
        }
    }

    public Task<Void> j(Intent intent) {
        if (g(intent)) {
            return Tasks.forResult(null);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f19525a.execute(new h(this, intent, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    public abstract void f(Intent intent);

    public boolean g(Intent intent) {
        return false;
    }

    boolean k(int i10) {
        return stopSelfResult(i10);
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.f19526b == null) {
            this.f19526b = new f1(new a());
        }
        return this.f19526b;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f19525a.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        synchronized (this.f19527c) {
            this.f19528d = i11;
            this.f19529e++;
        }
        Intent e10 = e(intent);
        if (e10 == null) {
            d(intent);
            return 2;
        }
        Task<Void> j10 = j(e10);
        if (j10.isComplete()) {
            d(intent);
            return 2;
        }
        j10.addOnCompleteListener(new p1.b(), new g(this, intent));
        return 3;
    }

    protected Intent e(Intent intent) {
        return intent;
    }
}
