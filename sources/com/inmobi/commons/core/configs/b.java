package com.inmobi.commons.core.configs;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.AbstractC1091tb;
import com.inmobi.media.C1079t;
import com.inmobi.media.C1093u;
import com.inmobi.media.C1105ub;
import com.inmobi.media.C1107v;
import com.inmobi.media.C1114v6;
import com.inmobi.media.Q6;
import com.inmobi.media.U5;
/* loaded from: classes2.dex */
public final class b {
    public static U5 a() {
        return new U5().a(new C1105ub("cache", AdConfig.class), (AbstractC1091tb) new Q6(new a(), AdConfig.CacheConfig.class)).a(new C1105ub("allowedContentType", AdConfig.VastVideoConfig.class), (AbstractC1091tb) new C1114v6(new C1079t(), String.class)).a(new C1105ub("gestures", AdConfig.RenderingConfig.class), (AbstractC1091tb) new C1114v6(new C1093u(), Integer.TYPE)).a(new C1105ub("skipFields", AdConfig.ContextualDataConfig.class), (AbstractC1091tb) new C1114v6(new C1107v(), String.class));
    }
}
