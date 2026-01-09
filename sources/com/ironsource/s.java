package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.ze;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public final class s implements ze, ze.a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<IronSource.AD_UNIT, AtomicBoolean> f26964a;

    public s() {
        Map<IronSource.AD_UNIT, AtomicBoolean> j10;
        j10 = yj.m0.j(xj.u.a(IronSource.AD_UNIT.REWARDED_VIDEO, new AtomicBoolean(false)), xj.u.a(IronSource.AD_UNIT.INTERSTITIAL, new AtomicBoolean(false)), xj.u.a(IronSource.AD_UNIT.BANNER, new AtomicBoolean(false)));
        this.f26964a = j10;
    }

    @Override // com.ironsource.ze.a
    public void a(IronSource.AD_UNIT adFormat, boolean z10) {
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        AtomicBoolean atomicBoolean = this.f26964a.get(adFormat);
        if (atomicBoolean != null) {
            atomicBoolean.set(z10);
        }
    }

    @Override // com.ironsource.ze
    public boolean a(IronSource.AD_UNIT adFormat) {
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        AtomicBoolean atomicBoolean = this.f26964a.get(adFormat);
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        return false;
    }
}
