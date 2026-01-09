package com.unity3d.mediation;

import android.content.Context;
import com.ironsource.vl;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class LevelPlay {
    public static final LevelPlay INSTANCE = new LevelPlay();

    /* loaded from: classes4.dex */
    public enum AdFormat {
        BANNER("banner"),
        INTERSTITIAL("interstitial"),
        REWARDED("rewarded"),
        NATIVE_AD("nativeAd");
        

        /* renamed from: a  reason: collision with root package name */
        private final String f40935a;

        AdFormat(String str) {
            this.f40935a = str;
        }

        public final String getValue() {
            return this.f40935a;
        }
    }

    private LevelPlay() {
    }

    public static final void init(Context context, LevelPlayInitRequest initRequest, LevelPlayInitListener listener) {
        r.g(context, "context");
        r.g(initRequest, "initRequest");
        r.g(listener, "listener");
        vl.f28126a.a(context, initRequest, listener);
    }
}
