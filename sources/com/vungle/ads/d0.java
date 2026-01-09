package com.vungle.ads;

import android.app.Application;
import android.content.Context;
/* compiled from: VungleAds.kt */
/* loaded from: classes2.dex */
public final class d0 {
    public static final String TAG = "VungleAds";
    public static final a Companion = new a(null);
    private static com.vungle.ads.internal.q vungleInternal = new com.vungle.ads.internal.q();
    private static com.vungle.ads.internal.n initializer = new com.vungle.ads.internal.n();
    public static final ki.b firstPartyData = new ki.b();

    /* compiled from: VungleAds.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final void deInit(Context context) {
            kotlin.jvm.internal.r.g(context, "context");
            d0.initializer.deInit$vungle_ads_release();
        }

        public final String getBiddingToken(Context context) {
            kotlin.jvm.internal.r.g(context, "context");
            return d0.vungleInternal.getAvailableBidTokens(context);
        }

        public final String getSdkVersion() {
            return d0.vungleInternal.getSdkVersion();
        }

        public final void init(Context appContext, String appId, o callback) {
            kotlin.jvm.internal.r.g(appContext, "context");
            kotlin.jvm.internal.r.g(appId, "appId");
            kotlin.jvm.internal.r.g(callback, "callback");
            if (!(appContext instanceof Application)) {
                appContext = appContext.getApplicationContext();
            }
            com.vungle.ads.internal.n nVar = d0.initializer;
            kotlin.jvm.internal.r.f(appContext, "appContext");
            nVar.init(appId, appContext, callback);
        }

        public final boolean isInitialized() {
            return d0.initializer.isInitialized();
        }

        public final boolean isInline(String placementId) {
            kotlin.jvm.internal.r.g(placementId, "placementId");
            com.vungle.ads.internal.model.i placement = com.vungle.ads.internal.d.INSTANCE.getPlacement(placementId);
            if (placement != null) {
                return placement.isInline();
            }
            return false;
        }

        public final void setIntegrationName(VungleWrapperFramework wrapperFramework, String wrapperFrameworkVersion) {
            kotlin.jvm.internal.r.g(wrapperFramework, "wrapperFramework");
            kotlin.jvm.internal.r.g(wrapperFrameworkVersion, "wrapperFrameworkVersion");
            d0.initializer.setIntegrationName(wrapperFramework, wrapperFrameworkVersion);
        }

        public final void getBiddingToken(Context context, k callback) {
            kotlin.jvm.internal.r.g(context, "context");
            kotlin.jvm.internal.r.g(callback, "callback");
            d0.vungleInternal.getAvailableBidTokensAsync(context, callback);
        }
    }

    public static final void deInit(Context context) {
        Companion.deInit(context);
    }

    public static final String getBiddingToken(Context context) {
        return Companion.getBiddingToken(context);
    }

    public static final String getSdkVersion() {
        return Companion.getSdkVersion();
    }

    public static final void init(Context context, String str, o oVar) {
        Companion.init(context, str, oVar);
    }

    public static final boolean isInitialized() {
        return Companion.isInitialized();
    }

    public static final boolean isInline(String str) {
        return Companion.isInline(str);
    }

    public static final void setIntegrationName(VungleWrapperFramework vungleWrapperFramework, String str) {
        Companion.setIntegrationName(vungleWrapperFramework, str);
    }

    public static final void getBiddingToken(Context context, k kVar) {
        Companion.getBiddingToken(context, kVar);
    }
}
