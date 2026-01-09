package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzfjq extends zzbwj {
    final /* synthetic */ zzgcm zza;
    final /* synthetic */ zzbwd zzb;
    final /* synthetic */ zzfjr zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfjq(zzfjr zzfjrVar, zzgcm zzgcmVar, zzbwd zzbwdVar) {
        this.zza = zzgcmVar;
        this.zzb = zzbwdVar;
        this.zzc = zzfjrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwk
    public final void zzf(com.google.android.gms.ads.internal.client.zze zzeVar) {
        String adError = zzeVar.zzb().toString();
        zzfjr zzfjrVar = this.zzc;
        String str = zzfjrVar.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to load rewarded ad with error: " + adError + ", adUnitId: " + str);
        zzfjrVar.zzE(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbwk
    public final void zzg() {
        zzfir.zza(this.zzb, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwk
    public final void zze(int i10) {
    }
}
