package com.unity3d.mediation.adapters.levelplay;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdInteractionAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.y7;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public abstract class LevelPlayBaseAdInteractionAdapter<NetworkAdapter extends AdapterBaseInterface, Listener extends AdapterAdInteractionListener> extends BaseAdInteractionAdapter<NetworkAdapter, Listener> implements y7 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LevelPlayBaseAdInteractionAdapter(IronSource.AD_UNIT adUnit, NetworkSettings networkSettings) {
        super(adUnit, networkSettings);
        r.g(adUnit, "adUnit");
        r.g(networkSettings, "networkSettings");
    }

    @Override // com.ironsource.y7
    public void collectBiddingData(AdData adData, BiddingDataCallback biddingDataCallback) {
        r.g(biddingDataCallback, "biddingDataCallback");
    }
}
