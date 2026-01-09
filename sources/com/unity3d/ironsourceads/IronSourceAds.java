package com.unity3d.ironsourceads;

import android.content.Context;
import com.ironsource.vj;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class IronSourceAds {
    public static final IronSourceAds INSTANCE = new IronSourceAds();

    /* loaded from: classes4.dex */
    public enum AdFormat {
        BANNER("Banner"),
        INTERSTITIAL("Interstitial"),
        REWARDED("RewardedVideo");
        

        /* renamed from: a  reason: collision with root package name */
        private final String f40889a;

        AdFormat(String str) {
            this.f40889a = str;
        }

        public final String getValue() {
            return this.f40889a;
        }
    }

    private IronSourceAds() {
    }

    public static final void init(Context context, InitRequest initRequest, InitListener initializationListener) {
        r.g(context, "context");
        r.g(initRequest, "initRequest");
        r.g(initializationListener, "initializationListener");
        vj.f28120a.a(context, initRequest, initializationListener);
    }
}
