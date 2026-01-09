package com.google.android.gms.ads.nonagon.signalgeneration;

import android.net.Uri;
import com.google.android.gms.internal.ads.zzgaz;
import com.google.android.gms.internal.ads.zzgbs;
import com.google.common.util.concurrent.f;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzai implements zzgaz {
    public final /* synthetic */ zzau zza;

    public /* synthetic */ zzai(zzau zzauVar) {
        this.zza = zzauVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final f zza(Object obj) {
        f zzm;
        zzm = zzgbs.zzm(r0.zzS("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new zzaj(r0, (Uri) obj), this.zza.zzk);
        return zzm;
    }
}
