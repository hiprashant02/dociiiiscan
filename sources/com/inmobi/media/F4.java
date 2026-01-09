package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
/* loaded from: classes4.dex */
public final class F4 extends T9 {

    /* renamed from: p  reason: collision with root package name */
    public final int f21484p;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public F4(com.inmobi.commons.core.configs.AdConfig.ViewabilityConfig r3, byte r4, com.inmobi.media.InterfaceC0879f5 r5) {
        /*
            r2 = this;
            com.inmobi.media.z4 r0 = com.inmobi.media.C4.f21346k
            java.lang.String r1 = "visibilityChecker"
            kotlin.jvm.internal.r.g(r0, r1)
            r2.<init>(r0, r3, r4, r5)
            r3 = 1000(0x3e8, float:1.401E-42)
            r2.f21484p = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.F4.<init>(com.inmobi.commons.core.configs.AdConfig$ViewabilityConfig, byte, com.inmobi.media.f5):void");
    }

    @Override // com.inmobi.media.T9, com.inmobi.media.yd
    public final int c() {
        AdConfig.ViewabilityConfig viewabilityConfig = this.f21978n;
        if (viewabilityConfig != null) {
            return viewabilityConfig.getWebVisibilityThrottleMillis();
        }
        return this.f21484p;
    }
}
