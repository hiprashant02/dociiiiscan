package com.vungle.ads;

import android.content.Context;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: AdSize.kt */
/* loaded from: classes2.dex */
public final class c0 {
    private final int height;
    private boolean isAdaptiveHeight;
    private boolean isAdaptiveWidth;
    private final int width;
    public static final a Companion = new a(null);
    public static final c0 BANNER = new c0(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
    public static final c0 BANNER_SHORT = new c0(300, 50);
    public static final c0 BANNER_LEADERBOARD = new c0(728, 90);
    public static final c0 MREC = new c0(300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);

    /* compiled from: AdSize.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final c0 getAdSizeWithWidth(Context context, int i10) {
            kotlin.jvm.internal.r.g(context, "context");
            int intValue = com.vungle.ads.internal.util.y.INSTANCE.getDeviceWidthAndHeightWithOrientation(context, 0).b().intValue();
            if (i10 < 0) {
                i10 = 0;
            }
            c0 c0Var = new c0(i10, intValue);
            if (c0Var.getWidth() == 0) {
                c0Var.setAdaptiveWidth$vungle_ads_release(true);
            }
            c0Var.setAdaptiveHeight$vungle_ads_release(true);
            return c0Var;
        }

        public final c0 getAdSizeWithWidthAndHeight(int i10, int i11) {
            if (i10 < 0) {
                i10 = 0;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            c0 c0Var = new c0(i10, i11);
            if (c0Var.getWidth() == 0) {
                c0Var.setAdaptiveWidth$vungle_ads_release(true);
            }
            if (c0Var.getHeight() == 0) {
                c0Var.setAdaptiveHeight$vungle_ads_release(true);
            }
            return c0Var;
        }

        public final c0 getValidAdSizeFromSize(int i10, int i11, String placementId) {
            kotlin.jvm.internal.r.g(placementId, "placementId");
            com.vungle.ads.internal.model.i placement = com.vungle.ads.internal.d.INSTANCE.getPlacement(placementId);
            if (placement != null) {
                if (!placement.isInline()) {
                    placement = null;
                }
                if (placement != null) {
                    return c0.Companion.getAdSizeWithWidthAndHeight(i10, i11);
                }
            }
            c0 c0Var = c0.MREC;
            if (i10 >= c0Var.getWidth() && i11 >= c0Var.getHeight()) {
                return c0Var;
            }
            c0 c0Var2 = c0.BANNER_LEADERBOARD;
            if (i10 >= c0Var2.getWidth() && i11 >= c0Var2.getHeight()) {
                return c0Var2;
            }
            c0 c0Var3 = c0.BANNER;
            if (i10 >= c0Var3.getWidth() && i11 >= c0Var3.getHeight()) {
                return c0Var3;
            }
            c0 c0Var4 = c0.BANNER_SHORT;
            if (i10 >= c0Var4.getWidth() && i11 >= c0Var4.getHeight()) {
                return c0Var4;
            }
            return getAdSizeWithWidthAndHeight(i10, i11);
        }
    }

    public c0(int i10, int i11) {
        this.width = i10;
        this.height = i11;
    }

    public static final c0 getAdSizeWithWidth(Context context, int i10) {
        return Companion.getAdSizeWithWidth(context, i10);
    }

    public static final c0 getAdSizeWithWidthAndHeight(int i10, int i11) {
        return Companion.getAdSizeWithWidthAndHeight(i10, i11);
    }

    public static final c0 getValidAdSizeFromSize(int i10, int i11, String str) {
        return Companion.getValidAdSizeFromSize(i10, i11, str);
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isAdaptiveHeight$vungle_ads_release() {
        return this.isAdaptiveHeight;
    }

    public final boolean isAdaptiveWidth$vungle_ads_release() {
        return this.isAdaptiveWidth;
    }

    public final boolean isValidSize$vungle_ads_release() {
        if (this.width >= 0 && this.height >= 0) {
            return true;
        }
        return false;
    }

    public final void setAdaptiveHeight$vungle_ads_release(boolean z10) {
        this.isAdaptiveHeight = z10;
    }

    public final void setAdaptiveWidth$vungle_ads_release(boolean z10) {
        this.isAdaptiveWidth = z10;
    }

    public String toString() {
        return "VungleAdSize(width=" + this.width + ", height=" + this.height + ')';
    }
}
