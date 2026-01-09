package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
/* renamed from: com.inmobi.media.x9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1145x9 {

    /* renamed from: a  reason: collision with root package name */
    public final Q0 f23109a;

    public C1145x9(Q0 adUnit) {
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        this.f23109a = adUnit;
    }

    public final byte[] a() {
        HashMap i10;
        S h02 = this.f23109a.h0();
        i10 = yj.m0.i(xj.u.a("h-user-agent", Kb.k()));
        if (i10 != null) {
            HashMap hashMap = h02.f22671k;
            if (hashMap != null) {
                hashMap.putAll(i10);
            }
        } else {
            h02.getClass();
        }
        h02.f();
        LinkedHashMap linkedHashMap = K2.f21604a;
        RootConfig rootConfig = null;
        Config a10 = I2.a("root", Kb.b(), null);
        if (a10 instanceof RootConfig) {
            rootConfig = (RootConfig) a10;
        }
        if (rootConfig != null && rootConfig.isMonetizationDisabled()) {
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED), (short) 2012);
        }
        if (h02.f22664d) {
            byte[] bytes = h02.c().getBytes(kotlin.text.e.f48076b);
            kotlin.jvm.internal.r.f(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        }
        throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), (short) 2141);
    }
}
