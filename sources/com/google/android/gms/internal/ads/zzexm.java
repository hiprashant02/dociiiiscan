package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzexm implements zzeyl {
    private zzcui zza;
    private final Executor zzb = zzgck.zzc();

    public final zzcui zza() {
        return this.zza;
    }

    public final com.google.common.util.concurrent.f zzb(zzeym zzeymVar, zzeyk zzeykVar, zzcui zzcuiVar) {
        zzcuh zza = zzeykVar.zza(zzeymVar.zzb);
        zza.zzb(new zzeyp(true));
        zzcui zzcuiVar2 = (zzcui) zza.zzh();
        this.zza = zzcuiVar2;
        zzcrk zzb = zzcuiVar2.zzb();
        zzfdl zzfdlVar = new zzfdl();
        zzgbj zzE = zzgbj.zzE(zzb.zzi());
        zzexk zzexkVar = new zzexk(this, zzfdlVar, zzb);
        Executor executor = this.zzb;
        return (zzgbj) zzgbs.zzm((zzgbj) zzgbs.zzn(zzE, zzexkVar, executor), new zzexl(zzfdlVar), executor);
    }

    @Override // com.google.android.gms.internal.ads.zzeyl
    public final /* bridge */ /* synthetic */ com.google.common.util.concurrent.f zzc(zzeym zzeymVar, zzeyk zzeykVar, Object obj) {
        return zzb(zzeymVar, zzeykVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzeyl
    public final /* synthetic */ Object zzd() {
        return this.zza;
    }
}
