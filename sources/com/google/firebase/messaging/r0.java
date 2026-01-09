package com.google.firebase.messaging;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;
/* compiled from: RequestDeduplicator.java */
/* loaded from: classes2.dex */
public class r0 {

    /* renamed from: a */
    private final Executor f19589a;

    /* renamed from: b */
    private final Map<String, Task<String>> f19590b = new androidx.collection.a();

    /* compiled from: RequestDeduplicator.java */
    /* loaded from: classes2.dex */
    public interface a {
        Task<String> start();
    }

    public r0(Executor executor) {
        this.f19589a = executor;
    }

    public /* synthetic */ Task c(String str, Task task) {
        synchronized (this) {
            this.f19590b.remove(str);
        }
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized Task<String> b(String str, a aVar) {
        Task<String> task = this.f19590b.get(str);
        if (task != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return task;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        Task continueWithTask = aVar.start().continueWithTask(this.f19589a, new q0(this, str));
        this.f19590b.put(str, continueWithTask);
        return continueWithTask;
    }
}
