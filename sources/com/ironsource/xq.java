package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
/* loaded from: classes4.dex */
public class xq extends p7<v2> implements RewardedVideoAdListener {
    public xq(up upVar, m1 m1Var, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, m5 m5Var, v2 v2Var) {
        super(upVar, m1Var, baseAdAdapter, new c3(m1Var.g(), m1Var.g().getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), m5Var, v2Var);
    }
}
