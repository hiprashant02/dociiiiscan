package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcon implements zzhey {
    private final zzhfh zza;

    public zzcon(zzcog zzcogVar, zzhfh zzhfhVar) {
        this.zza = zzhfhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzn;
        zzcpq zzb = ((zzcpr) this.zza).zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzmG)).booleanValue()) {
            zzn = zzfxb.zzo(new zzdcu(zzb, zzbzk.zza));
        } else {
            zzn = zzfxb.zzn();
        }
        zzhfg.zzb(zzn);
        return zzn;
    }
}
