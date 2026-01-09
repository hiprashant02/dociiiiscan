package com.google.android.gms.ads;

import com.google.android.gms.internal.ads.zzbtv;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zze implements Runnable {
    public final /* synthetic */ BaseAdView zza;

    public /* synthetic */ zze(BaseAdView baseAdView) {
        this.zza = baseAdView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseAdView baseAdView = this.zza;
        try {
            baseAdView.zza.zzl();
        } catch (IllegalStateException e10) {
            zzbtv.zza(baseAdView.getContext()).zzh(e10, "BaseAdView.destroy");
        }
    }
}
