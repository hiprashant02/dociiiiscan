package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzgaz;
import com.google.android.gms.internal.ads.zzgbs;
import com.google.common.util.concurrent.f;
import java.util.ArrayList;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzap implements zzgaz {
    public final /* synthetic */ zzau zza;

    public /* synthetic */ zzap(zzau zzauVar) {
        this.zza = zzauVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final f zza(Object obj) {
        f zzm;
        zzm = zzgbs.zzm(r0.zzS("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new zzae(r0, (ArrayList) obj), this.zza.zzk);
        return zzm;
    }
}
