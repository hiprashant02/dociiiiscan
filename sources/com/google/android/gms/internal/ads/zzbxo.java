package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbxo implements zzhey {
    private final zzhfh zza;
    private final zzhfh zzb;

    public zzbxo(zzhfh zzhfhVar, zzhfh zzhfhVar2) {
        this.zza = zzhfhVar;
        this.zzb = zzhfhVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    /* renamed from: zza */
    public final zzbxn zzb() {
        return new zzbxn((Clock) this.zza.zzb(), (zzbxl) this.zzb.zzb());
    }
}
