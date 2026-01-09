package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgcr extends zzgca {
    final /* synthetic */ zzgct zza;
    private final zzgay zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgcr(zzgct zzgctVar, zzgay zzgayVar) {
        this.zza = zzgctVar;
        this.zzb = zzgayVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    final /* bridge */ /* synthetic */ Object zza() {
        zzgay zzgayVar = this.zzb;
        com.google.common.util.concurrent.f zza = zzgayVar.zza();
        zzftw.zzd(zza, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgayVar);
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    final String zzb() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    final void zzd(Throwable th2) {
        this.zza.zzd(th2);
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    final /* synthetic */ void zze(Object obj) {
        this.zza.zzn((com.google.common.util.concurrent.f) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    final boolean zzg() {
        return this.zza.isDone();
    }
}
