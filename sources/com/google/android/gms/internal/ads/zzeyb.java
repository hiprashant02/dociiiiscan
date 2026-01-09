package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeyb implements zzeyl {
    private final zzeyl zza;
    private zzcui zzb;

    public zzeyb(zzeyl zzeylVar) {
        this.zza = zzeylVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeyl
    /* renamed from: zza */
    public final synchronized zzcui zzd() {
        return this.zzb;
    }

    public final synchronized com.google.common.util.concurrent.f zzb(zzeym zzeymVar, zzeyk zzeykVar, zzcui zzcuiVar) {
        zzbuy zzbuyVar;
        this.zzb = zzcuiVar;
        if (zzcuiVar != null && (zzbuyVar = zzeymVar.zza) != null) {
            zzcrk zzb = zzcuiVar.zzb();
            return zzb.zzh(zzb.zzj(zzgbs.zzh(zzbuyVar)));
        }
        return ((zzeya) this.zza).zzb(zzeymVar, zzeykVar, zzcuiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzeyl
    public final /* bridge */ /* synthetic */ com.google.common.util.concurrent.f zzc(zzeym zzeymVar, zzeyk zzeykVar, Object obj) {
        return zzb(zzeymVar, zzeykVar, null);
    }
}
