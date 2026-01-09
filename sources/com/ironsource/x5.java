package com.ironsource;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import java.util.Map;
/* loaded from: classes4.dex */
public final class x5 extends a0 implements BannerAdListener {

    /* renamed from: w */
    private WeakReference<z5> f28334w;

    /* renamed from: x */
    private View f28335x;

    /* renamed from: y */
    private FrameLayout.LayoutParams f28336y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(w2 adTools, b0 instanceData, h0 adInstancePayload, z5 listener) {
        super(adTools, instanceData, adInstancePayload, listener);
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(instanceData, "instanceData");
        kotlin.jvm.internal.r.g(adInstancePayload, "adInstancePayload");
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f28334w = new WeakReference<>(listener);
    }

    public static final void c(x5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.J();
    }

    public static final void d(x5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.K();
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
        wl.a(f(), new h20(this), 0L, 2, (Object) null);
        if (g() == null) {
            ironLog.warning("adapter == null");
            return;
        }
        try {
            if (g() instanceof AdapterBannerInterface) {
                BaseAdAdapter<?, ?> g10 = g();
                kotlin.jvm.internal.r.e(g10, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<*>");
                ((AdapterBannerInterface) g10).destroyAd(i());
            } else {
                ironLog.error(a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = "destroyBanner - exception = " + th2.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str));
            f().e().h().g(str);
        }
        super.b();
    }

    @Override // com.ironsource.a0
    public LevelPlayAdInfo e() {
        String uuid = m().i().b().b().toString();
        kotlin.jvm.internal.r.f(uuid, "instanceData.adUnitData.…roperties.adId.toString()");
        String c10 = m().i().b().c();
        String ad_unit = m().h().toString();
        kotlin.jvm.internal.r.f(ad_unit, "instanceData.adFormat.toString()");
        ImpressionData a10 = m().n().a(k());
        bm d10 = m().n().d();
        w1 i10 = m().i();
        kotlin.jvm.internal.r.e(i10, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return new LevelPlayAdInfo(uuid, c10, ad_unit, a10, d10, ((m6) i10).b().g(), null, 64, null);
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLeftApplication() {
        a(new f20(this));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(View adView, FrameLayout.LayoutParams frameLayoutParams) {
        kotlin.jvm.internal.r.g(adView, "adView");
        kotlin.jvm.internal.r.g(frameLayoutParams, "frameLayoutParams");
        wl.a(f(), new g20(this, adView, frameLayoutParams), 0L, 2, (Object) null);
        super.onAdLoadSuccess();
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenDismissed() {
        a(new j20(this));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenPresented() {
        a(new e20(this));
    }

    @Override // com.ironsource.a0
    protected void z() {
        if (g() instanceof AdapterBannerInterface) {
            AdData i10 = i();
            ISBannerSize H = H();
            Map<String, Object> adUnitData = i10.getAdUnitData();
            kotlin.jvm.internal.r.f(adUnitData, "adData.adUnitData");
            adUnitData.put("bannerLayout", new IronSourceBannerLayout(ContextProvider.getInstance().getApplicationContext(), H));
            BaseAdAdapter<?, ?> g10 = g();
            kotlin.jvm.internal.r.e(g10, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
            ((AdapterBannerInterface) g10).loadAd(i10, ContextProvider.getInstance().getCurrentActiveActivity(), H, this);
            return;
        }
        IronLog.INTERNAL.error(a("adapter not instance of AdapterBannerInterface"));
    }

    private final ISBannerSize H() {
        w2 f10 = f();
        w1 i10 = m().i();
        kotlin.jvm.internal.r.e(i10, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return f10.a(((m6) i10).b().g());
    }

    private final void I() {
        Placement j10 = j();
        if (j10 != null) {
            f().e().a().f(j10.getPlacementName());
        }
        z5 z5Var = this.f28334w.get();
        if (z5Var != null) {
            z5Var.a(this);
        }
    }

    private final void J() {
        Placement j10 = j();
        if (j10 != null) {
            f().e().a().c(j10.getPlacementName());
        }
        z5 z5Var = this.f28334w.get();
        if (z5Var != null) {
            z5Var.b(this);
        }
    }

    private final void K() {
        Placement j10 = j();
        if (j10 != null) {
            f().e().a().h(j10.getPlacementName());
        }
        z5 z5Var = this.f28334w.get();
        if (z5Var != null) {
            z5Var.c(this);
        }
    }

    public static final void b(x5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.I();
    }

    public static final void e(x5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        n0 a10 = this$0.f().e().a();
        Placement j10 = this$0.j();
        a10.j((j10 == null || (r1 = j10.getPlacementName()) == null) ? "" : "");
    }

    public final void a(sv viewBinder) {
        kotlin.jvm.internal.r.g(viewBinder, "viewBinder");
        wl.a(f(), new k20(this, viewBinder), 0L, 2, (Object) null);
    }

    public static final void a(x5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f28335x = null;
        this$0.f28336y = null;
    }

    public static final void a(x5 this$0, View adView, FrameLayout.LayoutParams frameLayoutParams) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adView, "$adView");
        kotlin.jvm.internal.r.g(frameLayoutParams, "$frameLayoutParams");
        this$0.f28335x = adView;
        this$0.f28336y = frameLayoutParams;
    }

    public static final void a(x5 this$0, sv viewBinder) {
        FrameLayout.LayoutParams layoutParams;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(viewBinder, "$viewBinder");
        View view = this$0.f28335x;
        if (view == null || (layoutParams = this$0.f28336y) == null) {
            return;
        }
        viewBinder.a(view, layoutParams, this$0.f());
        IronLog.INTERNAL.verbose(o1.a(this$0.f(), "Bind banner view", (String) null, 2, (Object) null));
        this$0.f().d(new i20(this$0));
    }
}
