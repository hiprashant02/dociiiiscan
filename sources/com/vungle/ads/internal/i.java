package com.vungle.ads.internal;

import android.content.Context;
import kotlin.jvm.internal.r;
/* compiled from: InterstitialAdInternal.kt */
/* loaded from: classes5.dex */
public final class i extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context);
        r.g(context, "context");
    }

    @Override // com.vungle.ads.internal.AdInternal
    public boolean isValidAdTypeForPlacement(com.vungle.ads.internal.model.i placement) {
        r.g(placement, "placement");
        if (!placement.isInterstitial() && !placement.isAppOpen()) {
            return false;
        }
        return true;
    }
}
