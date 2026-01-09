package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeke {
    private final zzdib zza;
    private final zzejr zzb;
    private final zzcvf zzc;

    public zzeke(zzdib zzdibVar, zzdre zzdreVar) {
        this.zza = zzdibVar;
        zzejr zzejrVar = new zzejr(zzdreVar);
        this.zzb = zzejrVar;
        this.zzc = new zzekd(zzejrVar, zzdibVar.zzg());
    }

    public final zzcvf zza() {
        return this.zzc;
    }

    public final zzcwq zzb() {
        return this.zzb;
    }

    public final zzdfv zzc() {
        return new zzdfv(this.zza, this.zzb.zzg());
    }

    public final zzejr zzd() {
        return this.zzb;
    }

    public final void zze(com.google.android.gms.ads.internal.client.zzbk zzbkVar) {
        this.zzb.zzj(zzbkVar);
    }
}
