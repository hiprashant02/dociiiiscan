package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdnr implements zzhey {
    private final zzhfh zza;

    public zzdnr(zzhfh zzhfhVar) {
        this.zza = zzhfhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* bridge */ /* synthetic */ Object zzb() {
        if (((zzcut) this.zza).zza().zzo.zza == 3) {
            return "rewarded_interstitial";
        }
        return "rewarded";
    }
}
