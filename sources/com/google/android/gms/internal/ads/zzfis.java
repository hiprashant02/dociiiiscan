package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzfis extends zzbac {
    final /* synthetic */ zzgcm zza;
    final /* synthetic */ com.google.android.gms.ads.internal.client.zzfp zzb;
    final /* synthetic */ zzfit zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfis(zzfit zzfitVar, zzgcm zzgcmVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar) {
        this.zza = zzgcmVar;
        this.zzb = zzfpVar;
        this.zzc = zzfitVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbad
    public final void zzc(com.google.android.gms.ads.internal.client.zze zzeVar) {
        String adError = zzeVar.zzb().toString();
        String str = this.zzb.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to load app open ad with error parcel: " + adError + " for ad unit: " + str);
        this.zzc.zzE(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbad
    public final void zzd(zzbaa zzbaaVar) {
        zzfir.zza(zzbaaVar, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbad
    public final void zzb(int i10) {
    }
}
