package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzgbe extends zzgca {
    private final Executor zza;
    final /* synthetic */ zzgbf zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgbe(zzgbf zzgbfVar, Executor executor) {
        this.zzb = zzgbfVar;
        executor.getClass();
        this.zza = executor;
    }

    abstract void zzc(Object obj);

    @Override // com.google.android.gms.internal.ads.zzgca
    final void zzd(Throwable th2) {
        zzgbf zzgbfVar = this.zzb;
        zzgbfVar.zzb = null;
        if (th2 instanceof ExecutionException) {
            zzgbfVar.zzd(((ExecutionException) th2).getCause());
        } else if (th2 instanceof CancellationException) {
            zzgbfVar.cancel(false);
        } else {
            zzgbfVar.zzd(th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    final void zze(Object obj) {
        this.zzb.zzb = null;
        zzc(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzf() {
        try {
            this.zza.execute(this);
        } catch (RejectedExecutionException e10) {
            this.zzb.zzd(e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    final boolean zzg() {
        return this.zzb.isDone();
    }
}
