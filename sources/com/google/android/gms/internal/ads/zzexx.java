package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzexx implements zzeyl {
    private final zzfdc zza;
    private final Executor zzb;
    private final zzgbo zzc = new zzexv(this);

    public zzexx(zzfdc zzfdcVar, Executor executor) {
        this.zza = zzfdcVar;
        this.zzb = executor;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zza(zzexx zzexxVar, zzcui zzcuiVar, zzeyf zzeyfVar) {
        zzfdc zzfdcVar = zzexxVar.zza;
        zzfdm zzfdmVar = zzeyfVar.zzb;
        zzbuy zzbuyVar = zzeyfVar.zza;
        zzfdl zzb = zzfdcVar.zzb(zzfdmVar);
        if (zzb != null && zzbuyVar != null) {
            zzgbs.zzr(zzcuiVar.zzb().zzg(zzbuyVar), zzexxVar.zzc, zzexxVar.zzb);
        }
        return zzgbs.zzh(new zzexw(zzfdmVar, zzbuyVar, zzb));
    }

    public final com.google.common.util.concurrent.f zzb(zzeym zzeymVar, zzeyk zzeykVar, zzcui zzcuiVar) {
        zzfdc zzfdcVar = this.zza;
        Executor executor = this.zzb;
        return (zzgbj) zzgbs.zze((zzgbj) zzgbs.zzn(zzgbj.zzE(new zzeyh(zzfdcVar, zzcuiVar, executor).zzc()), new zzext(this, zzcuiVar), executor), Exception.class, new zzexu(this), executor);
    }

    @Override // com.google.android.gms.internal.ads.zzeyl
    public final /* bridge */ /* synthetic */ com.google.common.util.concurrent.f zzc(zzeym zzeymVar, zzeyk zzeykVar, Object obj) {
        return zzb(zzeymVar, zzeykVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzeyl
    public final /* bridge */ /* synthetic */ Object zzd() {
        return null;
    }
}
