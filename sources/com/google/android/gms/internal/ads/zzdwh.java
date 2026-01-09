package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdwh implements zzgaz {
    public final /* synthetic */ zzdwi zza;
    public final /* synthetic */ zzbuy zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzdwh(zzdwi zzdwiVar, zzbuy zzbuyVar, int i10) {
        this.zza = zzdwiVar;
        this.zzb = zzbuyVar;
        this.zzc = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzdwi.zzb(this.zza, this.zzb, this.zzc, (Throwable) obj);
    }
}
