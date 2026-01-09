package com.inmobi.media;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.HashMap;
/* renamed from: com.inmobi.media.r7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1059r7 implements Aa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1087t7 f22892a;

    public C1059r7(C1087t7 c1087t7) {
        this.f22892a = c1087t7;
    }

    @Override // com.inmobi.media.Aa
    public final void a(String triggerApi) {
        kotlin.jvm.internal.r.g(triggerApi, "triggerApi");
        HashMap hashMap = new HashMap();
        hashMap.put(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, this.f22892a.getCreativeId());
        hashMap.put("trigger", triggerApi);
        hashMap.put("impressionId", this.f22892a.getImpressionId());
        hashMap.put("adType", "native");
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("BlockAutoRedirection", hashMap, EnumC0991mc.f22736a);
    }

    @Override // com.inmobi.media.Aa
    public final boolean d() {
        return true;
    }

    @Override // com.inmobi.media.Aa
    public final long getViewTouchTimestamp() {
        return -1L;
    }
}
