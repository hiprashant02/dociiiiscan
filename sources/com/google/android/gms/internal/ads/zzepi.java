package com.google.android.gms.internal.ads;

import com.microsoft.identity.common.java.eststelemetry.PublicApiId;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzepi implements zzhey {
    private final zzhfh zza;
    private final zzhfh zzb;
    private final zzhfh zzc;

    public zzepi(zzhfh zzhfhVar, zzhfh zzhfhVar2, zzhfh zzhfhVar3) {
        this.zza = zzhfhVar;
        this.zzb = zzhfhVar2;
        this.zzc = zzhfhVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* bridge */ /* synthetic */ Object zzb() {
        Object zzb = ((zzerk) this.zza).zzb();
        Object obj = (zzenn) this.zzb.zzb();
        if (true == ((List) this.zzc.zzb()).contains(PublicApiId.BROKER_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS_CALLBACK)) {
            zzb = obj;
        }
        zzhfg.zzb(zzb);
        return zzb;
    }
}
