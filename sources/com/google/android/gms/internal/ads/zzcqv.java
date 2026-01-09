package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcqv {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final com.google.common.util.concurrent.f zzc;
    private volatile boolean zzd = true;

    public zzcqv(Executor executor, ScheduledExecutorService scheduledExecutorService, com.google.common.util.concurrent.f fVar) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = fVar;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zza(zzcqv zzcqvVar, zzgbo zzgboVar, com.google.common.util.concurrent.f fVar, zzcqg zzcqgVar) {
        if (zzcqgVar != null) {
            zzgboVar.zzb(zzcqgVar);
        }
        return zzgbs.zzo(fVar, ((Long) zzbev.zza.zze()).longValue(), TimeUnit.MILLISECONDS, zzcqvVar.zzb);
    }

    public static /* bridge */ /* synthetic */ void zzc(zzcqv zzcqvVar, List list, zzgbo zzgboVar) {
        if (list != null && !list.isEmpty()) {
            com.google.common.util.concurrent.f zzh = zzgbs.zzh(null);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                zzcqr zzcqrVar = new zzcqr(zzgboVar);
                Executor executor = zzcqvVar.zza;
                zzh = zzgbs.zzn(zzgbs.zzf(zzh, Throwable.class, zzcqrVar, executor), new zzcqs(zzcqvVar, zzgboVar, (com.google.common.util.concurrent.f) it2.next()), executor);
            }
            zzgbs.zzr(zzh, new zzcqu(zzcqvVar, zzgboVar), zzcqvVar.zza);
            return;
        }
        zzcqvVar.zza.execute(new zzcqq(zzgboVar));
    }

    public final void zze(zzgbo zzgboVar) {
        zzgbs.zzr(this.zzc, new zzcqt(this, zzgboVar), this.zza);
    }

    public final boolean zzf() {
        return this.zzd;
    }
}
