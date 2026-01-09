package com.ironsource.adapters.ironsource.nativeAd;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition;
import com.ironsource.mediationsdk.adunit.adapter.utility.NativeAdProperties;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.rh;
import com.ironsource.sdk.mediation.R;
import com.ironsource.sh;
import com.ironsource.uh;
import com.ironsource.vh;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class IronSourceNativeAdViewBinder extends AdapterNativeAdViewBinder {
    private final uh nativeAd;
    private final NativeAdProperties nativeAdProperties;
    private rh networkNativeAdView;

    /* loaded from: classes4.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdOptionsPosition.values().length];
            try {
                iArr[AdOptionsPosition.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdOptionsPosition.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdOptionsPosition.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdOptionsPosition.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public IronSourceNativeAdViewBinder(uh nativeAd, NativeAdProperties nativeAdProperties) {
        r.g(nativeAd, "nativeAd");
        r.g(nativeAdProperties, "nativeAdProperties");
        this.nativeAd = nativeAd;
        this.nativeAdProperties = nativeAdProperties;
    }

    private final FrameLayout.LayoutParams getPrivacyIconLayoutParams() {
        int i10;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.nativeAdProperties.getAdOptionsPosition().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4) {
                        i10 = 85;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i10 = 83;
                }
            } else {
                i10 = 53;
            }
        } else {
            i10 = 51;
        }
        layoutParams.gravity = i10;
        return layoutParams;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinderInterface
    public void setNativeAdView(View view) {
        if (view == null) {
            IronLog.INTERNAL.error("nativeAdView is null");
        } else if (this.nativeAd.b() == null) {
            IronLog.INTERNAL.error("nativeAd.adData is null");
        } else {
            LevelPlayMediaView mediaView = getNativeAdViewHolder().getMediaView();
            if (mediaView != null) {
                sh b10 = this.nativeAd.b();
                r.d(b10);
                WebView l10 = b10.l();
                if (l10 != null) {
                    mediaView.addView(l10, new ViewGroup.LayoutParams(-1, -1));
                }
            }
            sh b11 = this.nativeAd.b();
            r.d(b11);
            View m10 = b11.m();
            m10.setId(R.id.privacy_icon_button);
            m10.setLayoutParams(getPrivacyIconLayoutParams());
            Context context = view.getContext();
            r.f(context, "context");
            rh rhVar = new rh(context);
            rhVar.addView(view);
            rhVar.addView(m10);
            this.networkNativeAdView = rhVar;
            rh networkNativeAdView = getNetworkNativeAdView();
            r.d(networkNativeAdView);
            this.nativeAd.a(new vh(networkNativeAdView, getNativeAdViewHolder().getTitleView(), getNativeAdViewHolder().getAdvertiserView(), getNativeAdViewHolder().getIconView(), getNativeAdViewHolder().getBodyView(), getNativeAdViewHolder().getMediaView(), getNativeAdViewHolder().getCallToActionView(), m10));
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinderInterface
    public rh getNetworkNativeAdView() {
        return this.networkNativeAdView;
    }
}
