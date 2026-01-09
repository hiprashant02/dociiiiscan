package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfgl implements zzgbo {
    final /* synthetic */ zzfgn zza;
    final /* synthetic */ zzfgc zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfgl(zzfgn zzfgnVar, zzfgc zzfgcVar) {
        this.zza = zzfgnVar;
        this.zzb = zzfgcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final void zza(Throwable th2) {
        zzfgc zzfgcVar = this.zzb;
        zzfgcVar.zzh(th2);
        zzfgcVar.zzg(false);
        this.zza.zza(zzfgcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final void zzb(Object obj) {
    }
}
