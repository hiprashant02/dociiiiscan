package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.ExecutionException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdyc {
    private final zzgcd zza;
    private final zzdxh zzb;
    private final zzhes zzc;

    public zzdyc(zzgcd zzgcdVar, zzdxh zzdxhVar, zzhes zzhesVar) {
        this.zza = zzgcdVar;
        this.zzb = zzdxhVar;
        this.zzc = zzhesVar;
    }

    private final com.google.common.util.concurrent.f zzg(zzbuy zzbuyVar, zzdyb zzdybVar, zzdyb zzdybVar2, zzgaz zzgazVar) {
        com.google.common.util.concurrent.f zzf;
        String str = zzbuyVar.zzd;
        com.google.android.gms.ads.internal.zzv.zzq();
        if (com.google.android.gms.ads.internal.util.zzs.zzD(str)) {
            zzf = zzgbs.zzg(new zzdxq(1));
        } else {
            zzf = zzgbs.zzf(zzdybVar.zza(zzbuyVar), ExecutionException.class, new zzdya(), this.zza);
        }
        zzgbj zzE = zzgbj.zzE(zzf);
        zzdxy zzdxyVar = new zzdxy();
        zzgcd zzgcdVar = this.zza;
        return (zzgbj) zzgbs.zzf((zzgbj) zzgbs.zzn((zzgbj) zzgbs.zzn(zzE, zzdxyVar, zzgcdVar), zzgazVar, zzgcdVar), zzdxq.class, new zzdxz(this, zzdybVar2, zzbuyVar, zzgazVar), zzgcdVar);
    }

    public final com.google.common.util.concurrent.f zze(zzbuy zzbuyVar) {
        zzdxv zzdxvVar = new zzdxv(zzbuyVar);
        zzdxh zzdxhVar = this.zzb;
        Objects.requireNonNull(zzdxhVar);
        return zzg(zzbuyVar, new zzdxw(zzdxhVar), new zzdxx(this), zzdxvVar);
    }

    public final com.google.common.util.concurrent.f zzf(zzbuy zzbuyVar) {
        return zzg(zzbuyVar, new zzdxt(this), new zzdxu(this), new zzdxs());
    }
}
