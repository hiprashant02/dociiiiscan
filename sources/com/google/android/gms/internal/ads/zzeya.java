package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeya implements zzeyl {
    private zzcui zza;

    @Override // com.google.android.gms.internal.ads.zzeyl
    /* renamed from: zza */
    public final synchronized zzcui zzd() {
        return this.zza;
    }

    public final synchronized com.google.common.util.concurrent.f zzb(zzeym zzeymVar, zzeyk zzeykVar, zzcui zzcuiVar) {
        zzcrk zzb;
        if (zzcuiVar != null) {
            this.zza = zzcuiVar;
        } else {
            this.zza = (zzcui) zzeykVar.zza(zzeymVar.zzb).zzh();
        }
        zzb = this.zza.zzb();
        return zzb.zzh(zzb.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzeyl
    public final /* bridge */ /* synthetic */ com.google.common.util.concurrent.f zzc(zzeym zzeymVar, zzeyk zzeykVar, Object obj) {
        return zzb(zzeymVar, zzeykVar, null);
    }
}
