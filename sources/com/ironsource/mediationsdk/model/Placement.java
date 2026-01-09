package com.ironsource.mediationsdk.model;

import com.ironsource.mp;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class Placement extends BasePlacement {

    /* renamed from: e  reason: collision with root package name */
    private String f25824e;

    /* renamed from: f  reason: collision with root package name */
    private int f25825f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Placement(int i10, String placementName, boolean z10, String rewardName, int i11, mp mpVar) {
        super(i10, placementName, z10, mpVar);
        r.g(placementName, "placementName");
        r.g(rewardName, "rewardName");
        this.f25825f = i11;
        this.f25824e = rewardName;
    }

    public final int getRewardAmount() {
        return this.f25825f;
    }

    public final String getRewardName() {
        return this.f25824e;
    }

    @Override // com.ironsource.mediationsdk.model.BasePlacement
    public String toString() {
        return super.toString() + ", reward name: " + this.f25824e + " , amount: " + this.f25825f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Placement(BasePlacement placement) {
        super(placement.getPlacementId(), placement.getPlacementName(), placement.isDefault(), placement.getPlacementAvailabilitySettings());
        r.g(placement, "placement");
        this.f25824e = "";
    }
}
