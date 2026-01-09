package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import com.google.android.gms.ads.h5.OnH5AdsEventListener;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbkq implements OnH5AdsEventListener {
    public final /* synthetic */ WebView zza;

    @Override // com.google.android.gms.ads.h5.OnH5AdsEventListener
    public final void onH5AdsEvent(String str) {
        int i10 = zzbkr.zza;
        this.zza.evaluateJavascript(str, null);
    }
}
