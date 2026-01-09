package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class z implements bf {

    /* renamed from: a  reason: collision with root package name */
    private final bi f28587a;

    public z(bi sessionDepthService) {
        kotlin.jvm.internal.r.g(sessionDepthService, "sessionDepthService");
        this.f28587a = sessionDepthService;
    }

    @Override // com.ironsource.bf
    public void a(Map<String, Object> output) {
        kotlin.jvm.internal.r.g(output, "output");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(ge.G0, Integer.valueOf(this.f28587a.a(LevelPlay.AdFormat.INTERSTITIAL)));
        output.put("interstitial", linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(ge.G0, Integer.valueOf(this.f28587a.a(LevelPlay.AdFormat.REWARDED)));
        output.put(ge.D0, linkedHashMap2);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put(ge.G0, Integer.valueOf(this.f28587a.a(LevelPlay.AdFormat.BANNER)));
        output.put("banner", linkedHashMap3);
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put(ge.G0, Integer.valueOf(this.f28587a.a(LevelPlay.AdFormat.NATIVE_AD)));
        output.put("nativeAd", linkedHashMap4);
    }
}
