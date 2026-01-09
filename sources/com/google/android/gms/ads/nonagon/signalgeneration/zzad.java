package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.internal.ads.zzgay;
import com.google.common.util.concurrent.f;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzad implements zzgay {
    public final /* synthetic */ zzau zza;

    public /* synthetic */ zzad(zzau zzauVar) {
        this.zza = zzauVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgay
    public final f zza() {
        f zzb;
        zzb = r0.zzR(this.zza.zzg, null, AdFormat.BANNER.name(), null, null, 0, null, new Bundle(), null).zzb();
        return zzb;
    }
}
