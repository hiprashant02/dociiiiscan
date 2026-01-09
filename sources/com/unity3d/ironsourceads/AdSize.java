package com.unity3d.ironsourceads;

import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.jvm.internal.j;
/* loaded from: classes4.dex */
public final class AdSize {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    private final int f40879a;

    /* renamed from: b  reason: collision with root package name */
    private final int f40880b;

    /* renamed from: c  reason: collision with root package name */
    private final String f40881c;

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }

        public final AdSize banner() {
            return new AdSize(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50, l.f25738a, null);
        }

        public final AdSize large() {
            return new AdSize(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 90, l.f25739b, null);
        }

        public final AdSize leaderboard() {
            return new AdSize(728, 90, l.f25741d, null);
        }

        public final AdSize mediumRectangle() {
            return new AdSize(300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, l.f25744g, null);
        }
    }

    private AdSize(int i10, int i11, String str) {
        this.f40879a = i10;
        this.f40880b = i11;
        this.f40881c = str;
    }

    public static final AdSize banner() {
        return Companion.banner();
    }

    public static final AdSize large() {
        return Companion.large();
    }

    public static final AdSize leaderboard() {
        return Companion.leaderboard();
    }

    public static final AdSize mediumRectangle() {
        return Companion.mediumRectangle();
    }

    public final int getHeight() {
        return this.f40880b;
    }

    public final String getSizeDescription() {
        return this.f40881c;
    }

    public final int getWidth() {
        return this.f40879a;
    }

    public /* synthetic */ AdSize(int i10, int i11, String str, j jVar) {
        this(i10, i11, str);
    }
}
