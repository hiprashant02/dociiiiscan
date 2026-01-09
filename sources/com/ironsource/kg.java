package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
/* loaded from: classes4.dex */
public final class kg implements n4 {
    @Override // com.ironsource.n4
    public void a(ok observer) {
        kotlin.jvm.internal.r.g(observer, "observer");
        IronLog.INTERNAL.verbose("Adding lifecycle event observer");
        com.ironsource.lifecycle.b.d().a(observer);
    }

    @Override // com.ironsource.n4
    public void b(ok observer) {
        kotlin.jvm.internal.r.g(observer, "observer");
        IronLog.INTERNAL.verbose("Removing lifecycle event observer");
        com.ironsource.lifecycle.b.d().b(observer);
    }
}
