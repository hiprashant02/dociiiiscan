package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcrk {
    private final zzdwu zza;
    private final zzfbp zzb;
    private final zzfft zzc;
    private final zzckl zzd;
    private final zzegb zze;
    private final zzdak zzf;
    private zzfbg zzg;
    private final zzdyc zzh;
    private final zzcuf zzi;
    private final Executor zzj;
    private final zzdxn zzk;
    private final zzeck zzl;

    public zzcrk(zzdwu zzdwuVar, zzfbp zzfbpVar, zzfft zzfftVar, zzckl zzcklVar, zzegb zzegbVar, zzdak zzdakVar, zzfbg zzfbgVar, zzdyc zzdycVar, zzcuf zzcufVar, Executor executor, zzdxn zzdxnVar, zzeck zzeckVar) {
        this.zza = zzdwuVar;
        this.zzb = zzfbpVar;
        this.zzc = zzfftVar;
        this.zzd = zzcklVar;
        this.zze = zzegbVar;
        this.zzf = zzdakVar;
        this.zzg = zzfbgVar;
        this.zzh = zzdycVar;
        this.zzi = zzcufVar;
        this.zzj = executor;
        this.zzk = zzdxnVar;
        this.zzl = zzeckVar;
    }

    public static /* synthetic */ zzfbg zzd(zzcrk zzcrkVar, zzfbg zzfbgVar) {
        zzcrkVar.zzd.zza(zzfbgVar);
        return zzfbgVar;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zze(zzcrk zzcrkVar, zzfdj zzfdjVar, zzbuy zzbuyVar) {
        zzbuyVar.zzi = zzfdjVar;
        return zzcrkVar.zzh.zze(zzbuyVar);
    }

    public final com.google.android.gms.ads.internal.client.zze zza(Throwable th2) {
        return zzfcq.zzb(th2, this.zzl);
    }

    public final zzdak zzc() {
        return this.zzf;
    }

    public final com.google.common.util.concurrent.f zzf(zzfdj zzfdjVar) {
        zzfez zza = this.zzc.zzb(zzffn.GET_CACHE_KEY, this.zzi.zzc()).zzf(new zzcrg(this, zzfdjVar)).zza();
        zzgbs.zzr(zza, new zzcri(this), this.zzj);
        return zza;
    }

    public final com.google.common.util.concurrent.f zzg(zzbuy zzbuyVar) {
        zzfez zza = this.zzc.zzb(zzffn.NOTIFY_CACHE_HIT, this.zzh.zzf(zzbuyVar)).zza();
        zzgbs.zzr(zza, new zzcrj(this), this.zzj);
        return zza;
    }

    public final com.google.common.util.concurrent.f zzh(com.google.common.util.concurrent.f fVar) {
        zzffj zzf = this.zzc.zzb(zzffn.RENDERER, fVar).zze(new zzcrf(this)).zzf(this.zze);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfE)).booleanValue()) {
            zzf = zzf.zzi(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfF)).intValue(), TimeUnit.SECONDS);
        }
        return zzf.zza();
    }

    public final com.google.common.util.concurrent.f zzi() {
        com.google.android.gms.ads.internal.client.zzm zzmVar = this.zzb.zzd;
        if (zzmVar.zzx == null && zzmVar.zzs == null) {
            return zzj(this.zzi.zzc());
        }
        zzfft zzfftVar = this.zzc;
        zzdwu zzdwuVar = this.zza;
        return zzffd.zzc(zzdwuVar.zzc(), zzffn.PRELOADED_LOADER, zzfftVar).zza();
    }

    public final com.google.common.util.concurrent.f zzj(com.google.common.util.concurrent.f fVar) {
        zzfbg zzfbgVar = this.zzg;
        if (zzfbgVar != null) {
            zzfft zzfftVar = this.zzc;
            return zzffd.zzc(zzgbs.zzh(zzfbgVar), zzffn.SERVER_TRANSACTION, zzfftVar).zza();
        }
        com.google.android.gms.ads.internal.zzv.zzc().zzj();
        zzffj zzb = this.zzc.zzb(zzffn.SERVER_TRANSACTION, fVar);
        zzdxn zzdxnVar = this.zzk;
        Objects.requireNonNull(zzdxnVar);
        return zzb.zzf(new zzcrh(zzdxnVar)).zza();
    }

    public final void zzk(zzfbg zzfbgVar) {
        this.zzg = zzfbgVar;
    }
}
