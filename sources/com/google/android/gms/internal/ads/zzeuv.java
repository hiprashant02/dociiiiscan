package com.google.android.gms.internal.ads;

import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeuv implements zzesv {
    final zzgcd zza;
    final List zzb;

    public zzeuv(zzbbr zzbbrVar, zzgcd zzgcdVar, List list) {
        this.zza = zzgcdVar;
        this.zzb = list;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 48;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zza.zzb(new zzeuu(this));
    }
}
