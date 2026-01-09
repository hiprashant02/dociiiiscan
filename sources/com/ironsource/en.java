package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.Placement;
import java.util.UUID;
/* loaded from: classes4.dex */
public final class en extends f1 {
    public en() {
        this(mf.f26096a.a(), "", null, 4, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en(UUID adId, String adUnitId, Placement placement) {
        super(IronSource.AD_UNIT.NATIVE_AD, adId, adUnitId, placement, null, 16, null);
        kotlin.jvm.internal.r.g(adId, "adId");
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
    }

    public /* synthetic */ en(UUID uuid, String str, Placement placement, int i10, kotlin.jvm.internal.j jVar) {
        this(uuid, str, (i10 & 4) != 0 ? null : placement);
    }
}
