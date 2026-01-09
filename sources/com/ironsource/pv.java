package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes4.dex */
public interface pv {
    void a();

    default void a(boolean z10, jk.a<? extends IronSourceError> lazyError) {
        kotlin.jvm.internal.r.g(lazyError, "lazyError");
        if (!z10) {
            throw new pr(lazyError.invoke());
        }
    }
}
