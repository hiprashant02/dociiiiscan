package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzemt implements zzesv {
    private final zzgcd zza;
    private final VersionInfoParcel zzb;

    public zzemt(VersionInfoParcel versionInfoParcel, zzgcd zzgcdVar) {
        this.zzb = versionInfoParcel;
        this.zza = zzgcdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 54;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return this.zza.zzb(new zzems(this));
    }
}
