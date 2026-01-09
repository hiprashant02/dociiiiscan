package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ij extends l7<kj, AdapterAdInteractionListener> {
    ij(yf yfVar, xf xfVar, List<NetworkSettings> list, nj njVar, String str, rk rkVar, IronSourceSegment ironSourceSegment) {
        super(yfVar, xfVar, new jj(str, list, njVar), rkVar, ironSourceSegment);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ironsource.n7
    /* renamed from: b */
    public kj a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, int i10, String str, m5 m5Var) {
        return new kj(this, new m1(IronSource.AD_UNIT.INTERSTITIAL, this.f26286o.o(), i10, this.f26278g, str, this.f26276e, this.f26277f, networkSettings, this.f26286o.n()), baseAdAdapter, m5Var, this);
    }

    @Override // com.ironsource.n7
    protected l2 g() {
        return new rj();
    }

    @Override // com.ironsource.n7
    protected String l() {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
    }

    @Override // com.ironsource.n7
    protected String o() {
        return IronSourceConstants.OPW_IS_MANAGER_NAME;
    }

    public ij(List<NetworkSettings> list, nj njVar, String str, rk rkVar, IronSourceSegment ironSourceSegment) {
        super(new jj(str, list, njVar), rkVar, ironSourceSegment);
    }

    @Override // com.ironsource.n7
    protected JSONObject b(NetworkSettings networkSettings) {
        return networkSettings.getInterstitialSettings();
    }
}
