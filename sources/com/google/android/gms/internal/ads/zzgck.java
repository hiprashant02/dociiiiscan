package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgck {
    public static zzgcd zza(ExecutorService executorService) {
        zzgcd zzgcgVar;
        if (executorService instanceof zzgcd) {
            return (zzgcd) executorService;
        }
        if (executorService instanceof ScheduledExecutorService) {
            zzgcgVar = new zzgcj((ScheduledExecutorService) executorService);
        } else {
            zzgcgVar = new zzgcg(executorService);
        }
        return zzgcgVar;
    }

    public static zzgce zzb(ScheduledExecutorService scheduledExecutorService) {
        return new zzgcj(scheduledExecutorService);
    }

    public static Executor zzc() {
        return zzgbg.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Executor zzd(Executor executor, zzgag zzgagVar) {
        executor.getClass();
        if (executor == zzgbg.INSTANCE) {
            return executor;
        }
        return new zzgcf(executor, zzgagVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zze(Executor executor, zzgag zzgagVar, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (RejectedExecutionException e10) {
            zzgagVar.zzd(e10);
        }
    }
}
