package com.ironsource;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.q7;
import java.util.Map;
/* loaded from: classes4.dex */
public class k6 extends q7<s1> implements BannerAdListener {

    /* renamed from: t  reason: collision with root package name */
    public static final String f25019t = "bannerLayout";

    /* renamed from: u  reason: collision with root package name */
    public static final String f25020u = "bannerSize";

    /* renamed from: r  reason: collision with root package name */
    private final IronSourceBannerLayout f25021r;

    /* renamed from: s  reason: collision with root package name */
    private final boolean f25022s;

    /* loaded from: classes4.dex */
    class a extends ir {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f25023a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f25024b;

        a(View view, FrameLayout.LayoutParams layoutParams) {
            this.f25023a = view;
            this.f25024b = layoutParams;
        }

        @Override // com.ironsource.ir
        public void a() {
            k6.this.a(this.f25023a, this.f25024b);
        }
    }

    /* loaded from: classes4.dex */
    class b extends ir {
        b() {
        }

        @Override // com.ironsource.ir
        public void a() {
            k6.this.J();
        }
    }

    public k6(up upVar, m1 m1Var, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, IronSourceBannerLayout ironSourceBannerLayout, Placement placement, boolean z10, m5 m5Var, s1 s1Var) {
        super(upVar, m1Var, baseAdAdapter, new c3(m1Var.g(), m1Var.g().getBannerSettings(), IronSource.AD_UNIT.BANNER), m5Var, s1Var);
        this.f25021r = ironSourceBannerLayout;
        this.f26793g = placement;
        this.f25022s = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        if (y()) {
            super.onAdOpened();
        } else if (this.f26791e != q7.h.FAILED) {
            ironLog.error(String.format("unexpected onAdOpened for %s, state - %s", k(), this.f26791e));
            if (this.f26790d != null) {
                this.f26790d.f24067k.p(String.format("unexpected onAdOpened, state - %s", this.f26791e));
            }
        }
    }

    @Override // com.ironsource.q7
    protected void G() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f26789c;
        if (baseAdAdapter instanceof AdapterBannerInterface) {
            ((AdapterBannerInterface) baseAdAdapter).loadAd(this.f26797k, ContextProvider.getInstance().getCurrentActiveActivity(), this.f25021r.getSize(), this);
        } else {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterBannerInterface"));
        }
    }

    @Override // com.ironsource.q7
    protected boolean O() {
        return false;
    }

    public void P() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(k());
        a(q7.h.NONE);
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f26789c;
        if (baseAdAdapter == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (baseAdAdapter instanceof AdapterBannerInterface) {
                ((AdapterBannerInterface) baseAdAdapter).destroyAd(this.f26797k);
            } else {
                ironLog.error(a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = "destroyBanner - exception = " + th2.getLocalizedMessage() + " state = " + this.f26791e;
            IronLog.INTERNAL.error(a(str));
            e2 e2Var = this.f26790d;
            if (e2Var != null) {
                e2Var.f24067k.g(str);
            }
        }
        e2 e2Var2 = this.f26790d;
        if (e2Var2 != null) {
            e2Var2.f24063g.a(r().intValue());
        }
    }

    public void Q() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f26789c;
        if (baseAdAdapter instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) baseAdAdapter).onAdViewBound(this.f26797k);
        }
    }

    public void R() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f26789c;
        if (baseAdAdapter instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) baseAdAdapter).onAdViewWillBind(this.f26797k);
        }
    }

    @Override // com.ironsource.q7
    protected AdData a(String str, Map<String, Object> map) {
        return new AdData(str, q(), a(map));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLeftApplication() {
        e2 e2Var;
        Placement placement = this.f26793g;
        if (placement != null && (e2Var = this.f26790d) != null) {
            e2Var.f24066j.f(placement.getPlacementName());
        }
        Listener listener = this.f26788b;
        if (listener != 0) {
            ((s1) listener).d(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(View view, FrameLayout.LayoutParams layoutParams) {
        if (!u().c()) {
            a(view, layoutParams);
        } else {
            u().a(new a(view, layoutParams));
        }
    }

    @Override // com.ironsource.q7, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        if (!u().c()) {
            J();
        } else {
            u().a(new b());
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenDismissed() {
        e2 e2Var;
        Placement placement = this.f26793g;
        if (placement != null && (e2Var = this.f26790d) != null) {
            e2Var.f24066j.c(placement.getPlacementName());
        }
        Listener listener = this.f26788b;
        if (listener != 0) {
            ((s1) listener).c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenPresented() {
        e2 e2Var;
        Placement placement = this.f26793g;
        if (placement != null && (e2Var = this.f26790d) != null) {
            e2Var.f24066j.h(placement.getPlacementName());
        }
        Listener listener = this.f26788b;
        if (listener != 0) {
            ((s1) listener).a(this);
        }
    }

    @Override // com.ironsource.q7
    protected boolean v() {
        return this.f25022s;
    }

    @Override // com.ironsource.q7, com.ironsource.d2
    public Map<String, Object> a(b2 b2Var) {
        Map<String, Object> a10 = super.a(b2Var);
        IronSourceBannerLayout ironSourceBannerLayout = this.f25021r;
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            com.ironsource.mediationsdk.l.a(a10, this.f25021r.getSize());
        }
        if (this.f26793g != null) {
            a10.put("placement", j());
        }
        return a10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ironsource.q7
    public Map<String, Object> a(Map<String, Object> map) {
        Map<String, Object> a10 = super.a(map);
        m1 m1Var = this.f26787a;
        if (m1Var != null && this.f25021r != null && TextUtils.isEmpty(m1Var.g().getCustomNetwork())) {
            a10.put("bannerLayout", this.f25021r);
        }
        return a10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, FrameLayout.LayoutParams layoutParams) {
        Listener listener;
        super.onAdLoadSuccess();
        if (!y() || (listener = this.f26788b) == 0) {
            return;
        }
        ((s1) listener).a(this, view, layoutParams);
    }
}
