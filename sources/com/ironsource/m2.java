package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes4.dex */
public interface m2 {
    default void a() {
    }

    void a(IronSourceError ironSourceError);

    default void b(t1 adUnitCallback) {
        kotlin.jvm.internal.r.g(adUnitCallback, "adUnitCallback");
    }

    void c(t1 t1Var);
}
