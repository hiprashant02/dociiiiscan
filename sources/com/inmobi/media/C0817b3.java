package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
/* renamed from: com.inmobi.media.b3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0817b3 implements J2 {
    @Override // com.inmobi.media.J2
    public final void a(Config config) {
        String str;
        kotlin.jvm.internal.r.g(config, "config");
        synchronized (this) {
            C0832c3 c0832c3 = C0832c3.f22299a;
            kotlin.jvm.internal.r.f("c3", "<get-TAG>(...)");
            SignalsConfig signalsConfig = (SignalsConfig) config;
            C0832c3.f22302d = signalsConfig;
            if (signalsConfig != null) {
                str = signalsConfig.getAK();
            } else {
                str = null;
            }
            C0832c3.f22304f = AbstractC0803a4.a(str);
            c0832c3.b();
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }
}
