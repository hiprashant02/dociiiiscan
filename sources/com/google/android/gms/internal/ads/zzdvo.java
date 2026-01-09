package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdvo {
    private final zzgcd zza;
    private final zzgcd zzb;
    private final zzdwx zzc;
    private final zzhes zzd;

    public zzdvo(zzgcd zzgcdVar, zzgcd zzgcdVar2, zzdwx zzdwxVar, zzhes zzhesVar) {
        this.zza = zzgcdVar;
        this.zzb = zzgcdVar2;
        this.zzc = zzdwxVar;
        this.zzd = zzhesVar;
    }

    public static /* synthetic */ zzdxr zza(zzdvo zzdvoVar, zzbuy zzbuyVar) {
        return (zzdxr) zzdvoVar.zzc.zza(zzbuyVar).get(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfF)).intValue(), TimeUnit.SECONDS);
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzb(zzdvo zzdvoVar, zzbuy zzbuyVar, int i10, zzdxq zzdxqVar) {
        Bundle bundle;
        if (zzbuyVar != null && (bundle = zzbuyVar.zzm) != null) {
            bundle.putBoolean("ls", true);
        }
        return zzgbs.zzn(((zzdyu) zzdvoVar.zzd.zzb()).zzc(zzbuyVar, i10), new zzdvk(zzbuyVar), zzdvoVar.zzb);
    }

    public final com.google.common.util.concurrent.f zzc(zzbuy zzbuyVar) {
        com.google.common.util.concurrent.f zzf;
        String str = zzbuyVar.zzd;
        com.google.android.gms.ads.internal.zzv.zzq();
        if (com.google.android.gms.ads.internal.util.zzs.zzD(str)) {
            zzf = zzgbs.zzg(new zzdxq(1));
        } else {
            zzf = zzgbs.zzf(this.zza.zzb(new zzdvl(this, zzbuyVar)), ExecutionException.class, new zzdvm(), this.zzb);
        }
        return zzgbs.zzf(zzf, zzdxq.class, new zzdvn(this, zzbuyVar, Binder.getCallingUid()), this.zzb);
    }
}
