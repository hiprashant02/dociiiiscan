package com.ironsource;

import android.app.Activity;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.q7;
import java.util.Arrays;
import java.util.Map;
/* loaded from: classes4.dex */
public final class fn extends q7<r2> implements NativeAdListener {

    /* renamed from: r */
    private AdapterNativeAdData f24372r;

    /* renamed from: s */
    private AdapterNativeAdViewBinder f24373s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn(up threadInterface, m1 adSmashData, BaseAdAdapter<?, AdapterAdListener> baseAdAdapter, Placement placement, m5 item, r2 r2Var) {
        super(threadInterface, adSmashData, baseAdAdapter, new c3(adSmashData.g(), adSmashData.g().getNativeAdSettings(), IronSource.AD_UNIT.NATIVE_AD), item, r2Var);
        kotlin.jvm.internal.r.g(threadInterface, "threadInterface");
        kotlin.jvm.internal.r.g(adSmashData, "adSmashData");
        kotlin.jvm.internal.r.g(item, "item");
        this.f26793g = placement;
    }

    private final void J() {
        gv gvVar;
        IronLog.INTERNAL.verbose(d());
        if (y()) {
            super.onAdOpened();
        } else if (this.f26791e != q7.h.FAILED) {
            kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.j0.f48060a;
            String format = String.format("unexpected onAdOpened for %s, state - %s", Arrays.copyOf(new Object[]{k(), this.f26791e}, 2));
            kotlin.jvm.internal.r.f(format, "format(format, *args)");
            e2 e2Var = this.f26790d;
            if (e2Var != null && (gvVar = e2Var.f24067k) != null) {
                gvVar.p(format);
            }
        }
    }

    @Override // com.ironsource.q7
    protected void G() {
        gv gvVar;
        if (this.f26789c instanceof AdapterNativeAdInterface) {
            if (ContextProvider.getInstance().getCurrentActiveActivity() != null) {
                BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f26789c;
                kotlin.jvm.internal.r.e(baseAdAdapter, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
                AdData mCurrentAdData = this.f26797k;
                kotlin.jvm.internal.r.f(mCurrentAdData, "mCurrentAdData");
                Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
                kotlin.jvm.internal.r.f(currentActiveActivity, "getInstance().currentActiveActivity");
                ((AdapterNativeAdInterface) baseAdAdapter).loadAd(mCurrentAdData, currentActiveActivity, this);
                return;
            }
            IronLog.INTERNAL.error(a("activity must not be null"));
            e2 e2Var = this.f26790d;
            if (e2Var != null && (gvVar = e2Var.f24067k) != null) {
                gvVar.g("activity must not be null");
                return;
            }
            return;
        }
        IronLog.INTERNAL.error(a("adapter not instance of AdapterNativeAdInterface"));
    }

    public final AdapterNativeAdViewBinder R() {
        return this.f24373s;
    }

    @Override // com.ironsource.q7, com.ironsource.d2
    public Map<String, Object> a(b2 event) {
        kotlin.jvm.internal.r.g(event, "event");
        Map<String, Object> data = super.a(event);
        if (this.f26793g != null) {
            kotlin.jvm.internal.r.f(data, "data");
            data.put("placement", j());
        }
        kotlin.jvm.internal.r.f(data, "data");
        return data;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener
    public void onAdLoadSuccess(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder nativeAdViewBinder) {
        kotlin.jvm.internal.r.g(adapterNativeAdData, "adapterNativeAdData");
        kotlin.jvm.internal.r.g(nativeAdViewBinder, "nativeAdViewBinder");
        if (!u().c()) {
            a(adapterNativeAdData, nativeAdViewBinder);
        } else {
            u().a(new ay(this, adapterNativeAdData, nativeAdViewBinder));
        }
    }

    @Override // com.ironsource.q7, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        if (!u().c()) {
            J();
        } else {
            u().a(new zx(this));
        }
    }

    public static final void a(fn this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.J();
    }

    public final void P() {
        gv gvVar;
        am amVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(k());
        a(q7.h.NONE);
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f26789c;
        if (baseAdAdapter == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (baseAdAdapter instanceof AdapterNativeAdInterface) {
                kotlin.jvm.internal.r.e(baseAdAdapter, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<*>");
                AdData mCurrentAdData = this.f26797k;
                kotlin.jvm.internal.r.f(mCurrentAdData, "mCurrentAdData");
                ((AdapterNativeAdInterface) baseAdAdapter).destroyAd(mCurrentAdData);
            } else {
                ironLog.error(a("adapter not instance of AdapterNativeAdInterface"));
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = "destroyNativeAd - exception = " + th2.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str));
            e2 e2Var = this.f26790d;
            if (e2Var != null && (gvVar = e2Var.f24067k) != null) {
                gvVar.g(str);
            }
        }
        e2 e2Var2 = this.f26790d;
        if (e2Var2 == null || (amVar = e2Var2.f24063g) == null) {
            return;
        }
        Integer sessionDepth = r();
        kotlin.jvm.internal.r.f(sessionDepth, "sessionDepth");
        amVar.a(sessionDepth.intValue());
    }

    public final AdapterNativeAdData Q() {
        return this.f24372r;
    }

    public static final void a(fn this$0, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder nativeAdViewBinder) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adapterNativeAdData, "$adapterNativeAdData");
        kotlin.jvm.internal.r.g(nativeAdViewBinder, "$nativeAdViewBinder");
        this$0.a(adapterNativeAdData, nativeAdViewBinder);
    }

    private final void a(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        this.f24372r = adapterNativeAdData;
        this.f24373s = adapterNativeAdViewBinder;
        super.onAdLoadSuccess();
    }
}
