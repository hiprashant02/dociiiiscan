package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdwi {
    private final ScheduledExecutorService zza;
    private final zzgcd zzb;
    private final zzgcd zzc;
    private final zzdxd zzd;
    private final zzhes zze;

    public zzdwi(ScheduledExecutorService scheduledExecutorService, zzgcd zzgcdVar, zzgcd zzgcdVar2, zzdxd zzdxdVar, zzhes zzhesVar) {
        this.zza = scheduledExecutorService;
        this.zzb = zzgcdVar;
        this.zzc = zzgcdVar2;
        this.zzd = zzdxdVar;
        this.zze = zzhesVar;
    }

    public static /* synthetic */ zzdxr zza(zzdwi zzdwiVar, zzbuy zzbuyVar) {
        return (zzdxr) zzdwiVar.zzd.zza(zzbuyVar).get(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfF)).intValue(), TimeUnit.SECONDS);
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzb(zzdwi zzdwiVar, zzbuy zzbuyVar, int i10, Throwable th2) {
        Bundle bundle;
        if (zzbuyVar != null && (bundle = zzbuyVar.zzm) != null) {
            bundle.putBoolean("ls", true);
        }
        return zzgbs.zzn(((zzdyu) zzdwiVar.zze.zzb()).zzd(zzbuyVar, i10), new zzdwf(zzbuyVar), zzdwiVar.zzb);
    }

    public final com.google.common.util.concurrent.f zzc(zzbuy zzbuyVar) {
        com.google.common.util.concurrent.f zza;
        String str = zzbuyVar.zzd;
        com.google.android.gms.ads.internal.zzv.zzq();
        if (com.google.android.gms.ads.internal.util.zzs.zzD(str)) {
            zza = zzgbs.zzg(new zzdxq(1));
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzhw)).booleanValue()) {
                zza = this.zzc.zzb(new zzdwg(this, zzbuyVar));
            } else {
                zza = this.zzd.zza(zzbuyVar);
            }
        }
        int callingUid = Binder.getCallingUid();
        zzgbj zzE = zzgbj.zzE(zza);
        zzbbz zzbbzVar = zzbci.zzfF;
        return (zzgbj) zzgbs.zzf((zzgbj) zzgbs.zzo(zzE, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)).intValue(), TimeUnit.SECONDS, this.zza), Throwable.class, new zzdwh(this, zzbuyVar, callingUid), this.zzb);
    }
}
