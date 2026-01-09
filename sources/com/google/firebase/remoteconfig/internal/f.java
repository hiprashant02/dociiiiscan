package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* compiled from: ConfigCacheClient.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: d */
    private static final Map<String, f> f19745d = new HashMap();

    /* renamed from: e */
    private static final Executor f19746e = new p1.b();

    /* renamed from: a */
    private final Executor f19747a;

    /* renamed from: b */
    private final s f19748b;

    /* renamed from: c */
    private Task<g> f19749c = null;

    /* compiled from: ConfigCacheClient.java */
    /* loaded from: classes2.dex */
    public static class b<TResult> implements OnSuccessListener<TResult>, OnFailureListener, OnCanceledListener {

        /* renamed from: a */
        private final CountDownLatch f19750a;

        private b() {
            this.f19750a = new CountDownLatch(1);
        }

        public boolean a(long j10, TimeUnit timeUnit) {
            return this.f19750a.await(j10, timeUnit);
        }

        @Override // com.google.android.gms.tasks.OnCanceledListener
        public void onCanceled() {
            this.f19750a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception exc) {
            this.f19750a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public void onSuccess(TResult tresult) {
            this.f19750a.countDown();
        }
    }

    private f(Executor executor, s sVar) {
        this.f19747a = executor;
        this.f19748b = sVar;
    }

    private static <TResult> TResult c(Task<TResult> task, long j10, TimeUnit timeUnit) {
        b bVar = new b();
        Executor executor = f19746e;
        task.addOnSuccessListener(executor, bVar);
        task.addOnFailureListener(executor, bVar);
        task.addOnCanceledListener(executor, bVar);
        if (bVar.a(j10, timeUnit)) {
            if (task.isSuccessful()) {
                return task.getResult();
            }
            throw new ExecutionException(task.getException());
        }
        throw new TimeoutException("Task await timed out.");
    }

    public static synchronized f h(Executor executor, s sVar) {
        f fVar;
        synchronized (f.class) {
            String b10 = sVar.b();
            Map<String, f> map = f19745d;
            if (!map.containsKey(b10)) {
                map.put(b10, new f(executor, sVar));
            }
            fVar = map.get(b10);
        }
        return fVar;
    }

    public /* synthetic */ Void i(g gVar) {
        return this.f19748b.e(gVar);
    }

    public /* synthetic */ Task j(boolean z10, g gVar, Void r32) {
        if (z10) {
            m(gVar);
        }
        return Tasks.forResult(gVar);
    }

    private synchronized void m(g gVar) {
        this.f19749c = Tasks.forResult(gVar);
    }

    public void d() {
        synchronized (this) {
            this.f19749c = Tasks.forResult(null);
        }
        this.f19748b.a();
    }

    public synchronized Task<g> e() {
        Task<g> task = this.f19749c;
        if (task == null || (task.isComplete() && !this.f19749c.isSuccessful())) {
            Executor executor = this.f19747a;
            s sVar = this.f19748b;
            Objects.requireNonNull(sVar);
            this.f19749c = Tasks.call(executor, new c(sVar));
        }
        return this.f19749c;
    }

    public g f() {
        return g(5L);
    }

    g g(long j10) {
        synchronized (this) {
            Task<g> task = this.f19749c;
            if (task != null && task.isSuccessful()) {
                return this.f19749c.getResult();
            }
            try {
                return (g) c(e(), j10, TimeUnit.SECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException e10) {
                Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e10);
                return null;
            }
        }
    }

    public Task<g> k(g gVar) {
        return l(gVar, true);
    }

    public Task<g> l(g gVar, boolean z10) {
        return Tasks.call(this.f19747a, new d(this, gVar)).onSuccessTask(this.f19747a, new e(this, z10, gVar));
    }
}
