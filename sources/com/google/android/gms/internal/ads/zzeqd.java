package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeqd implements zzesv {
    private final zzgcd zza;
    private final zzfbp zzb;

    public zzeqd(zzgcd zzgcdVar, zzfbp zzfbpVar) {
        this.zza = zzgcdVar;
        this.zzb = zzfbpVar;
    }

    public static /* synthetic */ zzeqe zzc(zzeqd zzeqdVar) {
        return new zzeqe("requester_type_2".equals(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzc(zzeqdVar.zzb.zzd)));
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 21;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zza.zzb(new zzeqc(this));
    }
}
