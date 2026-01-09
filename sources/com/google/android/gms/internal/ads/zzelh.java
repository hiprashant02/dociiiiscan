package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzelh implements zzhey {
    private final zzhfh zza;
    private final zzhfh zzb;

    public zzelh(zzhfh zzhfhVar, zzhfh zzhfhVar2, zzhfh zzhfhVar3) {
        this.zza = zzhfhVar;
        this.zzb = zzhfhVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzelf((com.google.common.util.concurrent.f) this.zza.zzb(), zzfen.zzc(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
