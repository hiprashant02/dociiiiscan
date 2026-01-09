package com.inmobi.commons.core.configs;

import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.media.AbstractC1091tb;
import com.inmobi.media.C1105ub;
import com.inmobi.media.C1114v6;
import com.inmobi.media.Q6;
import com.inmobi.media.Rb;
import com.inmobi.media.Sb;
import com.inmobi.media.Tb;
import com.inmobi.media.U5;
import com.inmobi.media.Ub;
import com.inmobi.media.Vb;
/* loaded from: classes2.dex */
public final class f {
    public static U5 a() {
        return new U5().a(new C1105ub("carrierNames", SignalsConfig.NovatiqConfig.class), (AbstractC1091tb) new C1114v6(new Rb(), String.class)).a(new C1105ub("control", SignalsConfig.SessionConfig.class), (AbstractC1091tb) new C1114v6(new Sb(), Integer.TYPE)).a(new C1105ub("generalKeys", SignalsConfig.PublisherConfig.class), (AbstractC1091tb) new Q6(new Tb(), String.class)).a(new C1105ub("adSpecificKeys", SignalsConfig.PublisherConfig.class), (AbstractC1091tb) new Q6(new Ub(), String.class)).a(new C1105ub("versionList", SignalsConfig.Purchases.class), (AbstractC1091tb) new C1114v6(new Vb(), String.class));
    }
}
