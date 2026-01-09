package com.google.mlkit.common.sdkinternal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zza;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
/* compiled from: com.google.mlkit:common@@18.8.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class g {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f20175b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private static g f20176c;

    /* renamed from: a  reason: collision with root package name */
    private final Handler f20177a;

    private g(Looper looper) {
        this.f20177a = new zza(looper);
    }

    @KeepForSdk
    public static g a() {
        g gVar;
        synchronized (f20175b) {
            if (f20176c == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                f20176c = new g(handlerThread.getLooper());
            }
            gVar = f20176c;
        }
        return gVar;
    }

    @KeepForSdk
    public static Executor d() {
        return zzh.zza;
    }

    @KeepForSdk
    public <ResultT> Task<ResultT> b(Callable<ResultT> callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c(new s(callable, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @KeepForSdk
    public void c(Runnable runnable) {
        d().execute(runnable);
    }
}
