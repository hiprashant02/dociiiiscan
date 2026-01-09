package com.ironsource;

import android.app.Activity;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.q1;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class hd extends a0 implements InterstitialAdListener, RewardedVideoAdListener, AdapterAdRewardListener {

    /* renamed from: w */
    private WeakReference<id> f24657w;

    /* renamed from: x */
    private ib f24658x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(w2 adTools, b0 instanceData, h0 adInstancePayload, id listener) {
        super(adTools, instanceData, adInstancePayload, listener);
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(instanceData, "instanceData");
        kotlin.jvm.internal.r.g(adInstancePayload, "adInstancePayload");
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f24657w = new WeakReference<>(listener);
    }

    private final void b(int i10, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i10 + ", " + str));
        f().e().a().a(k(), i10, str, "");
        a(q1.a.FailedToShow);
        IronSourceError ironSourceError = new IronSourceError(i10, str);
        id idVar = this.f24657w.get();
        if (idVar != null) {
            idVar.a(this, ironSourceError);
        }
        c();
    }

    public static final void d(hd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.K();
    }

    public static final void e(hd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.L();
    }

    public static final void f(hd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.M();
    }

    public final void a(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("placementName = " + k()));
        try {
            f().e().a().a(activity, k());
            if (g() instanceof AdapterAdFullScreenInterface) {
                BaseAdAdapter<?, ?> g10 = g();
                kotlin.jvm.internal.r.e(g10, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
                ((AdapterAdFullScreenInterface) g10).showAd(i(), this);
            } else {
                ironLog.error(a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
                f().e().h().g("showAd - adapter not instance of AdapterAdFullScreenInterface");
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = "showAd - exception = " + th2.getMessage();
            IronLog.INTERNAL.error(a(str));
            f().e().h().g(str);
            b(a2.h(m().h()), str);
        }
    }

    @Override // com.ironsource.a0
    public void c() {
        if (nm.f26352r.d().d().d()) {
            if (!(g() instanceof AdapterAdFullScreenInterface)) {
                IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
                return;
            }
            BaseAdAdapter<?, ?> g10 = g();
            kotlin.jvm.internal.r.e(g10, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<*>");
            ((AdapterAdFullScreenInterface) g10).disposeAd(m().g());
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        a(new oy(this));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdEnded() {
        a(new my(this));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener
    public void onAdRewarded() {
        a(new py(this));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowFailed(int i10, String str) {
        a(new jy(this, i10, str));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowSuccess() {
        a(new ky(this));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdStarted() {
        a(new ny(this));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdVisible() {
        a(new ly(this));
    }

    @Override // com.ironsource.a0
    protected void z() {
        if (g() instanceof AdapterAdFullScreenInterface) {
            BaseAdAdapter<?, ?> g10 = g();
            kotlin.jvm.internal.r.e(g10, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
            ((AdapterAdFullScreenInterface) g10).loadAd(m().g(), ContextProvider.getInstance().getCurrentActiveActivity(), this);
            return;
        }
        IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
    }

    private final void H() {
        this.f24658x = new ib();
        IronLog.INTERNAL.verbose(a0.a(this, (String) null, 1, (Object) null));
        f().e().a().a(k(), "");
        id idVar = this.f24657w.get();
        if (idVar != null) {
            idVar.b(this);
        }
        c();
    }

    private final void I() {
        IronLog.INTERNAL.verbose(a0.a(this, (String) null, 1, (Object) null));
        f().e().a().d(k());
    }

    private final void J() {
        HashMap hashMap = new HashMap();
        Map<String, String> k10 = f().k();
        if (k10 != null) {
            for (String str : k10.keySet()) {
                hashMap.put("custom_" + str, k10.get(str));
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        String a10 = f().a(currentTimeMillis, o());
        long a11 = ib.a(this.f24658x);
        LevelPlayReward a12 = nm.f26352r.d().p().a(k(), m().i().b().c());
        if (a12 == null) {
            a12 = ja.f24930a.a();
        }
        LevelPlayReward levelPlayReward = a12;
        f().e().a().a(k(), levelPlayReward.getName(), levelPlayReward.getAmount(), currentTimeMillis, a10, a11, hashMap, f().j());
        id idVar = this.f24657w.get();
        if (idVar != null) {
            idVar.a(this, levelPlayReward);
        }
    }

    private final void K() {
        IronLog.INTERNAL.verbose(a0.a(this, (String) null, 1, (Object) null));
        f().e().a().l(k());
        id idVar = this.f24657w.get();
        if (idVar != null) {
            idVar.a(this);
        }
    }

    private final void L() {
        IronLog.INTERNAL.verbose(a0.a(this, (String) null, 1, (Object) null));
        f().e().a().i(k());
    }

    private final void M() {
        IronLog.INTERNAL.verbose(a0.a(this, (String) null, 1, (Object) null));
        f().e().a().k(k());
    }

    public static final void a(hd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.H();
    }

    public static final void b(hd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.I();
    }

    public static final void c(hd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.J();
    }

    public static final void a(hd this$0, int i10, String str) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.b(i10, str);
    }

    @Override // com.ironsource.a0
    public void a(j0 adInstancePresenter) {
        kotlin.jvm.internal.r.g(adInstancePresenter, "adInstancePresenter");
        adInstancePresenter.a(this);
    }
}
