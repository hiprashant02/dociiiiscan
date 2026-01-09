package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzffj {
    final /* synthetic */ zzffl zza;
    private final Object zzb;
    private final String zzc;
    private final com.google.common.util.concurrent.f zzd;
    private final List zze;
    private final com.google.common.util.concurrent.f zzf;

    private zzffj(zzffl zzfflVar, Object obj, String str, com.google.common.util.concurrent.f fVar, List list, com.google.common.util.concurrent.f fVar2) {
        this.zza = zzfflVar;
        this.zzb = obj;
        this.zzc = str;
        this.zzd = fVar;
        this.zze = list;
        this.zzf = fVar2;
    }

    public final zzfez zza() {
        zzffm zzffmVar;
        Object obj = this.zzb;
        String str = this.zzc;
        if (str == null) {
            str = this.zza.zzf(obj);
        }
        zzfez zzfezVar = new zzfez(obj, str, this.zzf);
        zzffmVar = this.zza.zzd;
        zzffmVar.zza(zzfezVar);
        com.google.common.util.concurrent.f fVar = this.zzd;
        zzffh zzffhVar = new zzffh(this, zzfezVar);
        zzgcd zzgcdVar = zzbzk.zzg;
        fVar.addListener(zzffhVar, zzgcdVar);
        zzgbs.zzr(zzfezVar, new zzffi(this, zzfezVar), zzgcdVar);
        return zzfezVar;
    }

    public final zzffj zzb(Object obj) {
        return this.zza.zzb(obj, zza());
    }

    public final zzffj zzc(Class cls, zzgaz zzgazVar) {
        zzgcd zzgcdVar;
        zzffl zzfflVar = this.zza;
        zzgcdVar = zzfflVar.zzb;
        return new zzffj(zzfflVar, this.zzb, this.zzc, this.zzd, this.zze, zzgbs.zzf(this.zzf, cls, zzgazVar, zzgcdVar));
    }

    public final zzffj zzd(com.google.common.util.concurrent.f fVar) {
        return zzg(new zzffg(fVar), zzbzk.zzg);
    }

    public final zzffj zze(zzfex zzfexVar) {
        return zzf(new zzfff(zzfexVar));
    }

    public final zzffj zzf(zzgaz zzgazVar) {
        zzgcd zzgcdVar;
        zzgcdVar = this.zza.zzb;
        return zzg(zzgazVar, zzgcdVar);
    }

    public final zzffj zzg(zzgaz zzgazVar, Executor executor) {
        return new zzffj(this.zza, this.zzb, this.zzc, this.zzd, this.zze, zzgbs.zzn(this.zzf, zzgazVar, executor));
    }

    public final zzffj zzh(String str) {
        return new zzffj(this.zza, this.zzb, str, this.zzd, this.zze, this.zzf);
    }

    public final zzffj zzi(long j10, TimeUnit timeUnit) {
        ScheduledExecutorService scheduledExecutorService;
        zzffl zzfflVar = this.zza;
        scheduledExecutorService = zzfflVar.zzc;
        return new zzffj(zzfflVar, this.zzb, this.zzc, this.zzd, this.zze, zzgbs.zzo(this.zzf, j10, timeUnit, scheduledExecutorService));
    }
}
