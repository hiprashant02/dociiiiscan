package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzclw implements zzgbo {
    final /* synthetic */ zzfio zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzv zzc;
    final /* synthetic */ zzclx zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzclw(zzclx zzclxVar, zzfio zzfioVar, String str, com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        this.zza = zzfioVar;
        this.zzb = str;
        this.zzc = zzvVar;
        this.zzd = zzclxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final void zza(Throwable th2) {
        zzgcd zzgcdVar;
        zzgcdVar = this.zzd.zzg;
        zzgcdVar.zza(new zzclu(this, th2, this.zza, this.zzb, this.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzgcd zzgcdVar;
        zzgcdVar = this.zzd.zzg;
        zzgcdVar.zza(new zzclv(this.zza, (String) obj, this.zzc));
    }
}
