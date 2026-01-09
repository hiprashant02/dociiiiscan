package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeyh {
    private final zzfdc zza;
    private final zzcui zzb;
    private final Executor zzc;
    private zzeyf zzd;

    public zzeyh(zzfdc zzfdcVar, zzcui zzcuiVar, Executor executor) {
        this.zza = zzfdcVar;
        this.zzb = zzcuiVar;
        this.zzc = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    public final zzfdm zze() {
        zzfbp zzf = this.zzb.zzf();
        return this.zza.zzc(zzf.zzd, zzf.zzf, zzf.zzj);
    }

    public final com.google.common.util.concurrent.f zzc() {
        com.google.common.util.concurrent.f fVar;
        zzeyf zzeyfVar = this.zzd;
        if (zzeyfVar == null) {
            if (!((Boolean) zzbep.zza.zze()).booleanValue()) {
                zzeyf zzeyfVar2 = new zzeyf(null, zze(), null);
                this.zzd = zzeyfVar2;
                fVar = zzgbs.zzh(zzeyfVar2);
            } else {
                zzgbj zzE = zzgbj.zzE(this.zzb.zzb().zzf(this.zza.zza()));
                zzeye zzeyeVar = new zzeye(this);
                Executor executor = this.zzc;
                fVar = (zzgbj) zzgbs.zze((zzgbj) zzgbs.zzm(zzE, zzeyeVar, executor), zzdxq.class, new zzeyd(this), executor);
            }
            return zzgbs.zzm(fVar, new zzeyc(), this.zzc);
        }
        return zzgbs.zzh(zzeyfVar);
    }
}
