package com.google.android.gms.ads;

import com.google.android.gms.internal.ads.zzbtv;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzg implements Runnable {
    public final /* synthetic */ BaseAdView zza;
    public final /* synthetic */ AdRequest zzb;

    public /* synthetic */ zzg(BaseAdView baseAdView, AdRequest adRequest) {
        this.zza = baseAdView;
        this.zzb = adRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseAdView baseAdView = this.zza;
        try {
            baseAdView.zza.zzm(this.zzb.zza);
        } catch (IllegalStateException e10) {
            zzbtv.zza(baseAdView.getContext()).zzh(e10, "BaseAdView.loadAd");
        }
    }
}
