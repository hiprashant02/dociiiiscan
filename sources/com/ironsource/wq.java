package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.o2;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class wq extends o7<xq> {
    public wq(List<NetworkSettings> list, zq zqVar, String str, boolean z10, rk rkVar, IronSourceSegment ironSourceSegment) {
        super(new uq(str, list, zqVar, z10), rkVar, ironSourceSegment);
    }

    @Override // com.ironsource.n7
    protected LoadWhileShowSupportState a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return ((AdapterSettingsInterface) adapterBaseInterface).getLoadWhileShowSupportedState(networkSettings);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ironsource.n7
    /* renamed from: b */
    public xq a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, int i10, String str, m5 m5Var) {
        return new xq(this, new m1(IronSource.AD_UNIT.REWARDED_VIDEO, this.f26286o.o(), i10, this.f26278g, str, this.f26276e, this.f26277f, networkSettings, this.f26286o.n()), baseAdAdapter, m5Var, this);
    }

    @Override // com.ironsource.n7
    protected l2 g() {
        return new cr();
    }

    @Override // com.ironsource.n7
    protected String l() {
        return IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
    }

    @Override // com.ironsource.n7
    protected String o() {
        return IronSourceConstants.OPW_RV_MANAGER_NAME;
    }

    @Override // com.ironsource.n7
    protected boolean q() {
        if (this.f26286o.h().a() == o2.a.MANUAL) {
            return true;
        }
        return false;
    }

    @Override // com.ironsource.n7
    protected boolean t() {
        if (this.f26286o.h().a() == o2.a.AUTOMATIC_LOAD_WHILE_SHOW) {
            return true;
        }
        return false;
    }

    @Override // com.ironsource.n7
    protected JSONObject b(NetworkSettings networkSettings) {
        return networkSettings.getRewardedVideoSettings();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ironsource.n7
    public void a(IronSourceError ironSourceError) {
        o2.a a10 = this.f26286o.h().a();
        if (a10 == o2.a.AUTOMATIC_LOAD_AFTER_CLOSE || a10 == o2.a.AUTOMATIC_LOAD_WHILE_SHOW) {
            this.f26291t.a(false, (AdInfo) null);
        } else {
            super.a(ironSourceError);
        }
    }
}
