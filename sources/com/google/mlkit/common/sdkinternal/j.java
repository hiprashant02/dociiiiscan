package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzbh;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.mlkit:common@@18.8.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class j extends zzbh {

    /* renamed from: b */
    private static final ThreadLocal f20184b = new ThreadLocal();

    /* renamed from: a */
    private final ThreadPoolExecutor f20185a;

    public j() {
        ThreadFactory defaultThreadFactory = Executors.defaultThreadFactory();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new u(defaultThreadFactory));
        this.f20185a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static /* synthetic */ void b(Runnable runnable) {
        f20184b.set(new ArrayDeque());
        runnable.run();
    }

    public static void c(Deque deque, Runnable runnable) {
        Preconditions.checkNotNull(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbh, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Deque deque = (Deque) f20184b.get();
        if (deque != null && deque.size() <= 1) {
            c(deque, runnable);
        } else {
            this.f20185a.execute(new v(runnable));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbh, com.google.android.gms.internal.mlkit_common.zzaj
    protected final /* synthetic */ Object zza() {
        return this.f20185a;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbh
    protected final ExecutorService zzb() {
        return this.f20185a;
    }
}
