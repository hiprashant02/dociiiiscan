package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfni {
    private final Context zza;
    private final Executor zzb;
    private final zzfmr zzc;
    private final zzfnh zzd;
    private Task zze;

    zzfni(Context context, Executor executor, zzfmr zzfmrVar, zzfmt zzfmtVar, zzfng zzfngVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzfmrVar;
        this.zzd = zzfngVar;
    }

    public static /* synthetic */ zzasu zza(zzfni zzfniVar) {
        Context context = zzfniVar.zza;
        return zzfmz.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
    }

    public static zzfni zzc(Context context, Executor executor, zzfmr zzfmrVar, zzfmt zzfmtVar) {
        zzfni zzfniVar = new zzfni(context, executor, zzfmrVar, zzfmtVar, new zzfng());
        zzfne zzfneVar = new zzfne(zzfniVar);
        Executor executor2 = zzfniVar.zzb;
        zzfniVar.zze = Tasks.call(executor2, zzfneVar).addOnFailureListener(executor2, new zzfnf(zzfniVar));
        return zzfniVar;
    }

    public static /* synthetic */ void zzd(zzfni zzfniVar, Exception exc) {
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        zzfniVar.zzc.zzc(2025, -1L, exc);
    }

    public final zzasu zzb() {
        zzfnh zzfnhVar = this.zzd;
        Task task = this.zze;
        zzasu zza = zzfnhVar.zza();
        if (!task.isSuccessful()) {
            return zza;
        }
        return (zzasu) task.getResult();
    }
}
