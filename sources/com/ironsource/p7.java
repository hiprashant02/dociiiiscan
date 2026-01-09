package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.v2;
import java.util.HashMap;
/* loaded from: classes4.dex */
public class p7<Listener extends v2> extends m7<Listener> implements AdapterAdRewardListener {

    /* renamed from: r  reason: collision with root package name */
    private ib f26616r;

    /* loaded from: classes4.dex */
    class a extends ir {
        a() {
        }

        @Override // com.ironsource.ir
        public void a() {
            p7.this.U();
        }
    }

    public p7(up upVar, m1 m1Var, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, c3 c3Var, m5 m5Var, Listener listener) {
        super(upVar, m1Var, baseAdAdapter, c3Var, m5Var, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (this.f26793g != null) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose(a("placement name = " + j()));
            if (this.f26790d != null) {
                HashMap hashMap = new HashMap();
                if (com.ironsource.mediationsdk.p.m().s() != null) {
                    for (String str : com.ironsource.mediationsdk.p.m().s().keySet()) {
                        hashMap.put("custom_" + str, com.ironsource.mediationsdk.p.m().s().get(str));
                    }
                }
                long currentTimeMillis = System.currentTimeMillis();
                this.f26790d.f24066j.a(j(), this.f26793g.getRewardName(), this.f26793g.getRewardAmount(), currentTimeMillis, IronSourceUtils.getTransId(currentTimeMillis, c()), ib.a(this.f26616r), hashMap, com.ironsource.mediationsdk.p.m().l());
            }
            ((v2) this.f26788b).a((p7<?>) this, this.f26793g);
            return;
        }
        IronLog.INTERNAL.verbose(a("placement is null "));
        e2 e2Var = this.f26790d;
        if (e2Var != null) {
            gv gvVar = e2Var.f24067k;
            gvVar.g("mCurrentPlacement is null state = " + this.f26791e);
        }
    }

    @Override // com.ironsource.m7, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        this.f26616r = new ib();
        super.onAdClosed();
    }

    @Override // com.ironsource.q7, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        this.f26616r = null;
        super.onAdOpened();
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener
    public void onAdRewarded() {
        if (!u().c()) {
            U();
        } else {
            u().a(new a());
        }
    }
}
