package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.rewarded.RewardItem;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbwu extends zzbvz {
    private final String zza;
    private final int zzb;

    public zzbwu(RewardItem rewardItem) {
        this(rewardItem != null ? rewardItem.getType() : "", rewardItem != null ? rewardItem.getAmount() : 1);
    }

    @Override // com.google.android.gms.internal.ads.zzbwa
    public final int zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbwa
    public final String zzf() {
        return this.zza;
    }

    public zzbwu(String str, int i10) {
        this.zza = str;
        this.zzb = i10;
    }
}
