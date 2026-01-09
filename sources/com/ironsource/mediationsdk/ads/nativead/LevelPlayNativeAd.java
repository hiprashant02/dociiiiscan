package com.ironsource.mediationsdk.ads.nativead;

import android.app.Activity;
import com.ironsource.bn;
import com.ironsource.dn;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInterface;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.o9;
import ef.a;
import ef.b;
import ef.c;
import ef.d;
import ef.e;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import xj.e0;
/* loaded from: classes4.dex */
public final class LevelPlayNativeAd implements NativeAdInterface, NativeAdDataInterface, InternalNativeAdListener {

    /* renamed from: a */
    private String f25387a;

    /* renamed from: b */
    private Placement f25388b;

    /* renamed from: c */
    private LevelPlayNativeAdListener f25389c;

    /* renamed from: d */
    private bn f25390d;

    /* renamed from: e */
    private AdapterNativeAdData f25391e;

    /* renamed from: f */
    private AdapterNativeAdViewBinder f25392f;

    /* renamed from: g */
    private final AtomicBoolean f25393g;

    /* loaded from: classes4.dex */
    public static final class Builder {

        /* renamed from: a */
        private String f25394a;

        /* renamed from: b */
        private LevelPlayNativeAdListener f25395b;

        public final LevelPlayNativeAd build() {
            return new LevelPlayNativeAd(this, null);
        }

        public final LevelPlayNativeAdListener getMListener$mediationsdk_release() {
            return this.f25395b;
        }

        public final String getMPlacementName$mediationsdk_release() {
            return this.f25394a;
        }

        public final void setMListener$mediationsdk_release(LevelPlayNativeAdListener levelPlayNativeAdListener) {
            this.f25395b = levelPlayNativeAdListener;
        }

        public final void setMPlacementName$mediationsdk_release(String str) {
            this.f25394a = str;
        }

        public final Builder withActivity(Activity activity) {
            int i10;
            ContextProvider.getInstance().updateActivity(activity);
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("activity is updated to: ");
            if (activity != null) {
                i10 = activity.hashCode();
            } else {
                i10 = 0;
            }
            sb2.append(i10);
            ironLog.verbose(sb2.toString());
            return this;
        }

        public final Builder withListener(LevelPlayNativeAdListener listener) {
            r.g(listener, "listener");
            this.f25395b = listener;
            return this;
        }

        public final Builder withPlacementName(String str) {
            this.f25394a = str;
            return this;
        }
    }

    private LevelPlayNativeAd(Builder builder) {
        this.f25393g = new AtomicBoolean(false);
        this.f25387a = builder.getMPlacementName$mediationsdk_release();
        this.f25389c = builder.getMListener$mediationsdk_release();
    }

    private final void a() {
        LevelPlayNativeAdListener levelPlayNativeAdListener = this.f25389c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoadFailed(this, ErrorBuilder.buildInitFailedError("init() has failed", IronSourceConstants.NATIVE_AD_UNIT));
        }
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInterface
    public void destroyAd() {
        IronLog.API.info(String.valueOf(this));
        try {
            bn bnVar = this.f25390d;
            if (bnVar != null) {
                bnVar.M();
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog.API.error("destroyNativeAd()");
        }
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface
    public String getAdvertiser() {
        AdapterNativeAdData adapterNativeAdData = this.f25391e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getAdvertiser();
        }
        return null;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface
    public String getBody() {
        AdapterNativeAdData adapterNativeAdData = this.f25391e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getBody();
        }
        return null;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface
    public String getCallToAction() {
        AdapterNativeAdData adapterNativeAdData = this.f25391e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getCallToAction();
        }
        return null;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface
    public NativeAdDataInterface.Image getIcon() {
        AdapterNativeAdData adapterNativeAdData = this.f25391e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getIcon();
        }
        return null;
    }

    public final AdapterNativeAdViewBinder getNativeAdViewBinder() {
        return this.f25392f;
    }

    public final UUID getObjectId() {
        bn bnVar = this.f25390d;
        if (bnVar != null) {
            return bnVar.k();
        }
        return null;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface
    public String getTitle() {
        AdapterNativeAdData adapterNativeAdData = this.f25391e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getTitle();
        }
        return null;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInterface
    public void loadAd() {
        boolean z10;
        IronLog.API.info(String.valueOf(this));
        String initError = p.m().e();
        r.f(initError, "initError");
        if (initError.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            LevelPlayNativeAdListener levelPlayNativeAdListener = this.f25389c;
            if (levelPlayNativeAdListener != null) {
                levelPlayNativeAdListener.onAdLoadFailed(this, ErrorBuilder.buildInitFailedError("loadAd(): " + initError, IronSourceConstants.NATIVE_AD_UNIT));
                return;
            }
            return;
        }
        IronSourceThreadManager.INSTANCE.getInitHandler().post(new a(this));
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener
    public void onNativeAdClicked(AdInfo adInfo) {
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new e(this, adInfo), 0L, 2, null);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener
    public void onNativeAdImpression(AdInfo adInfo) {
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new b(this, adInfo), 0L, 2, null);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener
    public void onNativeAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new d(this, ironSourceError), 0L, 2, null);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener
    public void onNativeAdLoaded(AdInfo adInfo, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder nativeAdViewBinder) {
        r.g(adapterNativeAdData, "adapterNativeAdData");
        r.g(nativeAdViewBinder, "nativeAdViewBinder");
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new c(this, adapterNativeAdData, nativeAdViewBinder, adInfo), 0L, 2, null);
    }

    public final void setListener(LevelPlayNativeAdListener levelPlayNativeAdListener) {
        this.f25389c = levelPlayNativeAdListener;
    }

    public /* synthetic */ LevelPlayNativeAd(Builder builder, j jVar) {
        this(builder);
    }

    public static final void a(LevelPlayNativeAd this$0) {
        e0 e0Var;
        r.g(this$0, "this$0");
        this$0.b();
        bn bnVar = this$0.f25390d;
        if (bnVar != null) {
            bnVar.a(this$0.f25388b);
            e0Var = e0.f54843a;
        } else {
            e0Var = null;
        }
        if (e0Var == null) {
            this$0.a();
        }
    }

    private final void b() {
        if (this.f25393g.compareAndSet(false, true)) {
            bn f10 = p.m().f();
            this.f25390d = f10;
            if (f10 != null) {
                f10.a(this);
                dn n10 = p.m().n(this.f25387a);
                r.f(n10, "getInstance().getNativeAdPlacement(mPlacementName)");
                this.f25388b = new Placement(n10);
            }
        }
    }

    public static final void a(LevelPlayNativeAd this$0, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder nativeAdViewBinder, AdInfo adInfo) {
        r.g(this$0, "this$0");
        r.g(adapterNativeAdData, "$adapterNativeAdData");
        r.g(nativeAdViewBinder, "$nativeAdViewBinder");
        this$0.f25391e = adapterNativeAdData;
        this$0.f25392f = nativeAdViewBinder;
        LevelPlayNativeAdListener levelPlayNativeAdListener = this$0.f25389c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoaded(this$0, adInfo);
        }
    }

    public static final void b(LevelPlayNativeAd this$0, AdInfo adInfo) {
        r.g(this$0, "this$0");
        LevelPlayNativeAdListener levelPlayNativeAdListener = this$0.f25389c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdImpression(this$0, adInfo);
        }
    }

    public static final void a(LevelPlayNativeAd this$0, AdInfo adInfo) {
        r.g(this$0, "this$0");
        LevelPlayNativeAdListener levelPlayNativeAdListener = this$0.f25389c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdClicked(this$0, adInfo);
        }
    }

    public static final void a(LevelPlayNativeAd this$0, IronSourceError ironSourceError) {
        r.g(this$0, "this$0");
        LevelPlayNativeAdListener levelPlayNativeAdListener = this$0.f25389c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoadFailed(this$0, ironSourceError);
        }
    }
}
