package com.inmobi.media;

import android.os.SystemClock;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* renamed from: com.inmobi.media.fb  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0885fb {

    /* renamed from: a  reason: collision with root package name */
    public final C0825bb f22463a;

    /* renamed from: b  reason: collision with root package name */
    public long f22464b;

    /* renamed from: c  reason: collision with root package name */
    public int f22465c;

    /* renamed from: d  reason: collision with root package name */
    public int f22466d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicInteger f22467e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f22468f;

    public C0885fb(C0825bb renderViewMetaData) {
        kotlin.jvm.internal.r.g(renderViewMetaData, "renderViewMetaData");
        this.f22463a = renderViewMetaData;
        this.f22467e = new AtomicInteger(renderViewMetaData.f22284j.f22436a);
        this.f22468f = new AtomicBoolean(false);
    }

    public final Map a() {
        Map k10;
        k10 = yj.m0.k(xj.u.a("plType", String.valueOf(this.f22463a.f22275a.m())), xj.u.a("plId", String.valueOf(this.f22463a.f22275a.l())), xj.u.a("adType", String.valueOf(this.f22463a.f22275a.b())), xj.u.a("markupType", this.f22463a.f22276b), xj.u.a("networkType", E3.q()), xj.u.a("retryCount", String.valueOf(this.f22463a.f22278d)), xj.u.a("creativeType", this.f22463a.f22279e), xj.u.a("adPosition", String.valueOf(this.f22463a.f22282h)), xj.u.a("isRewarded", String.valueOf(this.f22463a.f22281g)));
        if (this.f22463a.f22277c.length() > 0) {
            k10.put("metadataBlob", this.f22463a.f22277c);
        }
        return k10;
    }

    public final void b() {
        this.f22464b = SystemClock.elapsedRealtime();
        Map a10 = a();
        long j10 = this.f22463a.f22283i.f21920a.f21945c;
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        a10.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
        a10.put(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, this.f22463a.f22280f);
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("WebViewLoadCalled", a10, EnumC0991mc.f22736a);
    }
}
