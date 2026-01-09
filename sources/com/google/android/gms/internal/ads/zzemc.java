package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzemc implements zzesv {
    private final zzgcd zza;
    private final zzfbp zzb;
    private final zzbze zzc;

    public zzemc(zzgcd zzgcdVar, zzfbp zzfbpVar, zzbze zzbzeVar) {
        this.zza = zzgcdVar;
        this.zzb = zzfbpVar;
        this.zzc = zzbzeVar;
    }

    public static /* synthetic */ zzemd zzc(zzemc zzemcVar) {
        return new zzemd(zzemcVar.zzb.zzj, zzemcVar.zzc.zzm());
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 9;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zza.zzb(new zzemb(this));
    }
}
