package com.inmobi.media;

import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
/* renamed from: com.inmobi.media.a0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0799a0 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0829c0 f22218a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0799a0(C0829c0 c0829c0) {
        super(0);
        this.f22218a = c0829c0;
    }

    @Override // jk.a
    public final Object invoke() {
        C0829c0 c0829c0 = this.f22218a;
        c0829c0.getClass();
        kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
        kotlin.jvm.internal.r.g("beacon handler execute", "message");
        Log.i("AdQualityBeaconExecutor", "beacon handler execute");
        c0829c0.f22290b.set(true);
        ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
        xj.j jVar = Db.f21414a;
        int a10 = R1.a((R1) ((C0874f0) jVar.getValue()));
        C0874f0 c0874f0 = (C0874f0) jVar.getValue();
        c0874f0.getClass();
        Log.i("AdQualityDao", "peek");
        List<AdQualityResult> a11 = R1.a(c0874f0, null, null, null, null, null, Integer.valueOf(a10), 31);
        if (a11.isEmpty()) {
            a11 = yj.r.j();
        }
        for (AdQualityResult adQualityResult : a11) {
            if (adQualityResult != null) {
                AdConfig adConfig = c0829c0.f22289a;
                C0805a6 c0805a6 = new C0805a6(adQualityResult, new Kc(adConfig.getIncludeIdParams()), adConfig.getAdQuality());
                C0814b0 onBeaconHit = new C0814b0(c0829c0, adQualityResult);
                kotlin.jvm.internal.r.g(onBeaconHit, "onBeaconHit");
                kotlin.jvm.internal.r.g("JsonBeaconRequest", "tag");
                kotlin.jvm.internal.r.g("hitBeacon", "message");
                Log.i("JsonBeaconRequest", "hitBeacon");
                c0805a6.f();
                C0975lb retryPolicy = new C0975lb(c0805a6.f22227z.getMaxRetries(), c0805a6.f22227z.getRetryInterval());
                kotlin.jvm.internal.r.g(retryPolicy, "retryPolicy");
                c0805a6.f22683w = retryPolicy;
                c0805a6.a(new Z5(onBeaconHit));
            }
        }
        c0829c0.f22291c.set(true);
        return xj.e0.f54843a;
    }
}
