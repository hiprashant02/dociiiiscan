package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcqu implements zzgbo {
    final /* synthetic */ zzgbo zza;
    final /* synthetic */ zzcqv zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcqu(zzcqv zzcqvVar, zzgbo zzgboVar) {
        this.zza = zzgboVar;
        this.zzb = zzcqvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final void zza(Throwable th2) {
        zzbzk.zzf.execute(new zzcqp(this.zzb));
        this.zza.zza(th2);
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzbzk.zzf.execute(new zzcqp(this.zzb));
        this.zza.zzb((zzcqg) obj);
    }
}
