package com.ironsource;

import java.util.List;
/* loaded from: classes4.dex */
public interface yo {
    default void a(a0 instance, String str, rk publisherDataHolder) {
        kotlin.jvm.internal.r.g(instance, "instance");
        kotlin.jvm.internal.r.g(publisherDataHolder, "publisherDataHolder");
    }

    default void a(List<? extends a0> waterfallInstances, a0 winnerInstance) {
        kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
        kotlin.jvm.internal.r.g(winnerInstance, "winnerInstance");
    }
}
