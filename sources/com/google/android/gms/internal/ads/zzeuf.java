package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeuf implements zzesv {
    private final zzbza zza;
    private final ScheduledExecutorService zzb;
    private final zzgcd zzc;

    public zzeuf(String str, zzbaj zzbajVar, zzbza zzbzaVar, ScheduledExecutorService scheduledExecutorService, zzgcd zzgcdVar) {
        this.zza = zzbzaVar;
        this.zzb = scheduledExecutorService;
        this.zzc = zzgcdVar;
    }

    public static /* synthetic */ zzeug zzc(zzeuf zzeufVar, Exception exc) {
        zzeufVar.zza.zzw(exc, "AppSetIdInfoGmscoreSignal");
        return new zzeug(null, -1);
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 43;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzde)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdj)).booleanValue()) {
                com.google.common.util.concurrent.f zza = zzfqs.zza(Tasks.forResult(null), null);
                zzeud zzeudVar = new zzeud();
                zzgcd zzgcdVar = this.zzc;
                com.google.common.util.concurrent.f zzn = zzgbs.zzn(zza, zzeudVar, zzgcdVar);
                if (((Boolean) zzbdv.zza.zze()).booleanValue()) {
                    zzn = zzgbs.zzo(zzn, ((Long) zzbdv.zzb.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzb);
                }
                return zzgbs.zze(zzn, Exception.class, new zzeue(this), zzgcdVar);
            }
        }
        return zzgbs.zzh(new zzeug(null, -1));
    }
}
