package com.unity3d.mediation.adapters.levelplay;

import com.ironsource.mediationsdk.adunit.adapter.BaseAdapter;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.y7;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public abstract class LevelPlayBaseAdapter extends BaseAdapter implements y7 {
    @Override // com.ironsource.y7
    public void collectBiddingData(AdData adData, BiddingDataCallback biddingDataCallback) {
        r.g(adData, "adData");
        r.g(biddingDataCallback, "biddingDataCallback");
    }
}
