package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public final class A3 {

    /* renamed from: a  reason: collision with root package name */
    public volatile CrashConfig f21300a;

    /* renamed from: b  reason: collision with root package name */
    public final C0911h7 f21301b;

    /* renamed from: c  reason: collision with root package name */
    public final List f21302c;

    public A3(Context context, CrashConfig crashConfig, C0911h7 eventBus) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(crashConfig, "crashConfig");
        kotlin.jvm.internal.r.g(eventBus, "eventBus");
        this.f21300a = crashConfig;
        this.f21301b = eventBus;
        List synchronizedList = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.r.f(synchronizedList, "synchronizedList(...)");
        this.f21302c = synchronizedList;
        if (this.f21300a.getCrashConfig().getEnabled()) {
            synchronizedList.add(new C0892g3(Thread.getDefaultUncaughtExceptionHandler(), this));
        }
        if (this.f21300a.getANRConfig().getAppExitReason().getEnabled() && E3.f21428a.z()) {
            synchronizedList.add(new C0800a1(context, this, this.f21300a.getANRConfig().getAppExitReason().getIncidentWaitInterval(), this.f21300a.getANRConfig().getAppExitReason().getMaxNumberOfLines()));
        }
        if (this.f21300a.getANRConfig().getWatchdog().getEnabled()) {
            synchronizedList.add(new C0813b(this.f21300a.getANRConfig().getWatchdog().getInterval(), this));
        }
    }

    public final void a(C1141x5 incidentEvent) {
        int i10;
        Map e10;
        kotlin.jvm.internal.r.g(incidentEvent, "incidentEvent");
        if ((incidentEvent instanceof C0815b1) && this.f21300a.getANRConfig().getAppExitReason().getEnabled()) {
            i10 = 152;
        } else if ((incidentEvent instanceof C0907h3) && this.f21300a.getCrashConfig().getEnabled()) {
            i10 = IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED;
        } else if ((incidentEvent instanceof zd) && this.f21300a.getANRConfig().getWatchdog().getEnabled()) {
            i10 = 151;
        } else {
            return;
        }
        C0911h7 c0911h7 = this.f21301b;
        String str = incidentEvent.f21953a;
        e10 = yj.l0.e(xj.u.a("data", incidentEvent));
        c0911h7.b(new C0816b2(i10, str, e10));
    }
}
