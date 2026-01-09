package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbn;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdnq implements zzhey {
    private final zzhfh zza;

    public zzdnq(zzhfh zzhfhVar) {
        this.zza = zzhfhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbbn.zza.EnumC0321zza enumC0321zza;
        if (((zzcut) this.zza).zza().zzo.zza == 3) {
            enumC0321zza = zzbbn.zza.EnumC0321zza.REWARDED_INTERSTITIAL;
        } else {
            enumC0321zza = zzbbn.zza.EnumC0321zza.REWARD_BASED_VIDEO_AD;
        }
        zzhfg.zzb(enumC0321zza);
        return enumC0321zza;
    }
}
