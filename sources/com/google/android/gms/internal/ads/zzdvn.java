package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdvn implements zzgaz {
    public final /* synthetic */ zzdvo zza;
    public final /* synthetic */ zzbuy zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzdvn(zzdvo zzdvoVar, zzbuy zzbuyVar, int i10) {
        this.zza = zzdvoVar;
        this.zzb = zzbuyVar;
        this.zzc = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzdvo.zzb(this.zza, this.zzb, this.zzc, (zzdxq) obj);
    }
}
