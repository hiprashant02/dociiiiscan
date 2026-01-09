package com.google.android.gms.internal.ads;

import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdwt implements zzgaz {
    public final /* synthetic */ zzdwu zza;
    public final /* synthetic */ List zzb;

    public /* synthetic */ zzdwt(zzdwu zzdwuVar, List list) {
        this.zza = zzdwuVar;
        this.zzb = list;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzdwu.zza(this.zza, this.zzb, (Exception) obj);
    }
}
