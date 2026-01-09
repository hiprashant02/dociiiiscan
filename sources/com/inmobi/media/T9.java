package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
/* loaded from: classes4.dex */
public class T9 extends yd {

    /* renamed from: n  reason: collision with root package name */
    public final AdConfig.ViewabilityConfig f21978n;

    /* renamed from: o  reason: collision with root package name */
    public final int f21979o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T9(sd visibilityChecker, AdConfig.ViewabilityConfig viewabilityConfig, byte b10, InterfaceC0879f5 interfaceC0879f5) {
        super(visibilityChecker, b10, interfaceC0879f5);
        kotlin.jvm.internal.r.g(visibilityChecker, "visibilityChecker");
        this.f21978n = viewabilityConfig;
        this.f21979o = 100;
    }

    @Override // com.inmobi.media.yd
    public int c() {
        AdConfig.ViewabilityConfig viewabilityConfig = this.f21978n;
        if (viewabilityConfig != null) {
            return viewabilityConfig.getVisibilityThrottleMillis();
        }
        return this.f21979o;
    }

    @Override // com.inmobi.media.yd
    public final void d() {
        g();
    }
}
