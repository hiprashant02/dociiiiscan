package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.widget.FrameLayout;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.ads.listeners.NativeAdEventListener;
/* compiled from: InMobiAdFactory.java */
/* loaded from: classes2.dex */
public class c {
    public d a(Context context) {
        return new d(new FrameLayout(context));
    }

    public f b(Context context, Long l10) {
        return new f(new InMobiBanner(context, l10.longValue()));
    }

    public l c(Context context, Long l10, InterstitialAdEventListener interstitialAdEventListener) {
        return new l(new InMobiInterstitial(context, l10.longValue(), interstitialAdEventListener));
    }

    public o d(Context context, Long l10, NativeAdEventListener nativeAdEventListener) {
        return new o(new InMobiNative(context, l10.longValue(), nativeAdEventListener));
    }

    public o e(InMobiNative inMobiNative) {
        return new o(inMobiNative);
    }
}
