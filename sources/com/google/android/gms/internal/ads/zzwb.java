package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzwb implements zzws {
    final /* synthetic */ zzwe zza;
    private final int zzb;

    public zzwb(zzwe zzweVar, int i10) {
        this.zza = zzweVar;
        this.zzb = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ int zzc(zzwb zzwbVar) {
        return zzwbVar.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzws
    public final int zza(zzkp zzkpVar, zzhn zzhnVar, int i10) {
        return this.zza.zzj(this.zzb, zzkpVar, zzhnVar, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzws
    public final int zzb(long j10) {
        return this.zza.zzl(this.zzb, j10);
    }

    @Override // com.google.android.gms.internal.ads.zzws
    public final void zzd() {
        this.zza.zzI(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzws
    public final boolean zze() {
        return this.zza.zzQ(this.zzb);
    }
}
