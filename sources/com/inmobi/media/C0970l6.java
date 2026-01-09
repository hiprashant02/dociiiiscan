package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.C0970l6;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
/* renamed from: com.inmobi.media.l6 */
/* loaded from: classes4.dex */
public final class C0970l6 {
    public static void a(final EnumC0910h6 funnelState, C1086t6 c1086t6, Integer num, jk.p pVar) {
        Map j10;
        kotlin.jvm.internal.r.g(funnelState, "funnelState");
        if (c1086t6 == null || funnelState.f22532c <= c1086t6.f22939f) {
            return;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("plType", c1086t6.f22934a.f23019c);
        linkedHashMap.put("impressionId", c1086t6.f22934a.f23018b);
        linkedHashMap.put("plId", Long.valueOf(c1086t6.f22934a.f23017a));
        linkedHashMap.put("adType", c1086t6.f22934a.f23020d);
        linkedHashMap.put("markupType", c1086t6.f22934a.f23021e);
        linkedHashMap.put("creativeType", c1086t6.f22934a.f23022f);
        linkedHashMap.put("metadataBlob", c1086t6.f22934a.f23023g);
        linkedHashMap.put("isRewarded", Boolean.valueOf(c1086t6.f22934a.f23024h));
        String str = c1086t6.f22940g;
        if (str == null) {
            str = c1086t6.f22934a.f23025i;
        }
        linkedHashMap.put("trigger", str);
        linkedHashMap.put("urlType", c1086t6.f22935b);
        if (num != null) {
            linkedHashMap.put("errorCode", num);
        }
        long j11 = c1086t6.f22937d;
        if (j11 != 0) {
            ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
            linkedHashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j11));
        }
        c1086t6.f22939f = funnelState.f22532c;
        ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22706b.getValue()).submit(new Runnable() { // from class: af.b6
            @Override // java.lang.Runnable
            public final void run() {
                C0970l6.a(linkedHashMap, funnelState);
            }
        });
        if (c1086t6.f22936c > ((TelemetryConfig.LandingPageConfig) c1086t6.f22938e.getValue()).getMaxFunnelsToTrackPerAd() || pVar == null) {
            return;
        }
        String str2 = funnelState.f22531b;
        String str3 = c1086t6.f22940g;
        if (str3 == null) {
            str3 = c1086t6.f22934a.f23025i;
        }
        j10 = yj.m0.j(xj.u.a("$OPENMODE", str3), xj.u.a("$URLTYPE", c1086t6.f22935b));
        pVar.invoke(str2, j10);
    }

    public static String a(String str) {
        boolean Q;
        boolean I;
        boolean I2;
        boolean I3;
        boolean I4;
        boolean I5;
        if (str == null || str.length() == 0) {
            return "invalid";
        }
        Q = kotlin.text.x.Q(str, "://", false, 2, null);
        if (Q) {
            I = kotlin.text.u.I(str, "inmobideeplink://", true);
            if (I) {
                return "inmobideeplink";
            }
            I2 = kotlin.text.u.I(str, "inmobinativebrowser://", true);
            if (I2) {
                return "inmobinativebrowser";
            }
            I3 = kotlin.text.u.I(str, AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX, true);
            if (I3) {
                return com.microsoft.identity.common.java.AuthenticationConstants.HTTPS_PROTOCOL_STRING;
            }
            I4 = kotlin.text.u.I(str, "http://", true);
            if (I4) {
                return "http";
            }
            I5 = kotlin.text.u.I(str, "market://", true);
            return I5 ? "market" : "deeplink";
        }
        return "invalid";
    }

    public static /* synthetic */ void a(EnumC0910h6 enumC0910h6, C1086t6 c1086t6, Integer num, int i10) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        a(enumC0910h6, c1086t6, num, (jk.p) null);
    }

    public static final void a(Map keyValueMap, EnumC0910h6 funnelState) {
        kotlin.jvm.internal.r.g(keyValueMap, "$keyValueMap");
        kotlin.jvm.internal.r.g(funnelState, "$funnelState");
        keyValueMap.put("networkType", E3.q());
        String str = funnelState.f22530a;
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b(str, keyValueMap, EnumC0991mc.f22736a);
    }
}
