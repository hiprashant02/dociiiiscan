package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.List;
/* renamed from: com.inmobi.media.a3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0802a3 implements J2 {
    @Override // com.inmobi.media.J2
    public final void a(Config config) {
        List<String> j10;
        String S;
        AdConfig.ContextualDataConfig contextualData;
        kotlin.jvm.internal.r.g(config, "config");
        synchronized (this) {
            C0832c3 c0832c3 = C0832c3.f22299a;
            kotlin.jvm.internal.r.f("c3", "<get-TAG>(...)");
            C0832c3.f22303e = (AdConfig) config;
            String str = C0832c3.f22305g;
            AdConfig adConfig = C0832c3.f22303e;
            if (adConfig == null || (contextualData = adConfig.getContextualData()) == null || (j10 = contextualData.getSkipFields()) == null) {
                j10 = yj.r.j();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(C0847d3.f22362j);
            arrayList.removeAll(j10);
            S = yj.z.S(arrayList, SchemaConstants.SEPARATOR_COMMA, null, null, 0, null, null, 62, null);
            C0832c3.f22305g = S;
            if (!kotlin.jvm.internal.r.b(S, str)) {
                c0832c3.e();
            }
            C0832c3.a();
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }
}
