package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdxz implements zzgaz {
    public final /* synthetic */ zzdyc zza;
    public final /* synthetic */ zzdyb zzb;
    public final /* synthetic */ zzbuy zzc;
    public final /* synthetic */ zzgaz zzd;

    public /* synthetic */ zzdxz(zzdyc zzdycVar, zzdyb zzdybVar, zzbuy zzbuyVar, zzgaz zzgazVar) {
        this.zza = zzdycVar;
        this.zzb = zzdybVar;
        this.zzc = zzbuyVar;
        this.zzd = zzgazVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        com.google.common.util.concurrent.f zzn;
        zzdyc zzdycVar = this.zza;
        zzdxq zzdxqVar = (zzdxq) obj;
        zzn = zzgbs.zzn(this.zzb.zza(this.zzc), this.zzd, zzdycVar.zza);
        return zzn;
    }
}
