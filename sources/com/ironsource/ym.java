package com.ironsource;

import android.app.Activity;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
/* loaded from: classes4.dex */
public final class ym extends a0 implements NativeAdListener {

    /* renamed from: w  reason: collision with root package name */
    private AdapterNativeAdData f28533w;

    /* renamed from: x  reason: collision with root package name */
    private AdapterNativeAdViewBinder f28534x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym(w2 adTools, b0 instanceData, h0 adInstancePayload, e0 listener) {
        super(adTools, instanceData, adInstancePayload, listener);
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(instanceData, "instanceData");
        kotlin.jvm.internal.r.g(adInstancePayload, "adInstancePayload");
        kotlin.jvm.internal.r.g(listener, "listener");
    }

    public final AdapterNativeAdData H() {
        return this.f28533w;
    }

    public final AdapterNativeAdViewBinder I() {
        return this.f28534x;
    }

    @Override // com.ironsource.a0
    public void a(j0 adInstancePresenter) {
        kotlin.jvm.internal.r.g(adInstancePresenter, "adInstancePresenter");
        adInstancePresenter.a(this);
    }

    @Override // com.ironsource.a0
    public void b() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(p());
        if (g() == null) {
            ironLog.warning("adapter == null");
            return;
        }
        try {
            if (g() instanceof AdapterNativeAdInterface) {
                BaseAdAdapter<?, ?> g10 = g();
                kotlin.jvm.internal.r.e(g10, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<*>");
                ((AdapterNativeAdInterface) g10).destroyAd(i());
            } else {
                ironLog.error(a("adapter not instance of AdapterNativeAdInterface"));
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = "destroyNativeAd - exception = " + th2.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str));
            f().e().h().g(str);
        }
        super.b();
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener
    public void onAdLoadSuccess(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder nativeAdViewBinder) {
        kotlin.jvm.internal.r.g(adapterNativeAdData, "adapterNativeAdData");
        kotlin.jvm.internal.r.g(nativeAdViewBinder, "nativeAdViewBinder");
        this.f28533w = adapterNativeAdData;
        this.f28534x = nativeAdViewBinder;
        super.onAdLoadSuccess();
    }

    @Override // com.ironsource.a0
    protected void z() {
        if (g() instanceof AdapterNativeAdInterface) {
            AdData i10 = i();
            if (ContextProvider.getInstance().getCurrentActiveActivity() != null) {
                BaseAdAdapter<?, ?> g10 = g();
                kotlin.jvm.internal.r.e(g10, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
                Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
                kotlin.jvm.internal.r.f(currentActiveActivity, "getInstance().currentActiveActivity");
                ((AdapterNativeAdInterface) g10).loadAd(i10, currentActiveActivity, this);
                return;
            }
            IronLog.INTERNAL.error(a("activity must not be null"));
            f().e().h().g("activity must not be null");
            return;
        }
        IronLog.INTERNAL.error(a("adapter not instance of AdapterNativeAdInterface"));
    }

    public final void a(rm nativeAdBinder) {
        kotlin.jvm.internal.r.g(nativeAdBinder, "nativeAdBinder");
        nativeAdBinder.a(this.f28533w);
        nativeAdBinder.a(this.f28534x);
    }
}
