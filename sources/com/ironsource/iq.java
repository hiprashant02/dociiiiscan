package com.ironsource;

import com.ironsource.fg;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class iq implements fg, fg.a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, LevelPlayReward> f24845a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, LevelPlayReward> f24846b = new LinkedHashMap();

    private final LevelPlayReward a(String str) {
        return this.f24846b.get(str);
    }

    private final LevelPlayReward b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return this.f24845a.get(str);
    }

    @Override // com.ironsource.fg
    public LevelPlayReward a(String str, String adUnitId) {
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        LevelPlayReward b10 = b(str);
        return b10 == null ? a(adUnitId) : b10;
    }

    @Override // com.ironsource.fg.a
    public void b(String adUnitId, String rewardName, int i10) {
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        kotlin.jvm.internal.r.g(rewardName, "rewardName");
        this.f24846b.put(adUnitId, new LevelPlayReward(rewardName, i10));
    }

    @Override // com.ironsource.fg.a
    public void a(String placement, String rewardName, int i10) {
        kotlin.jvm.internal.r.g(placement, "placement");
        kotlin.jvm.internal.r.g(rewardName, "rewardName");
        this.f24845a.put(placement, new LevelPlayReward(rewardName, i10));
    }
}
