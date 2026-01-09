package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ironsource.b9;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.w5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1127w5 implements J2 {

    /* renamed from: a  reason: collision with root package name */
    public static final C1127w5 f23075a;

    /* renamed from: b  reason: collision with root package name */
    public static final CrashConfig f23076b;

    /* renamed from: c  reason: collision with root package name */
    public static final A3 f23077c;

    /* renamed from: d  reason: collision with root package name */
    public static final C0895g6 f23078d;

    static {
        List<AbstractC0967l3> m10;
        C1127w5 c1127w5 = new C1127w5();
        f23075a = c1127w5;
        LinkedHashMap linkedHashMap = K2.f21604a;
        Config a10 = I2.a("crashReporting", Kb.b(), c1127w5);
        kotlin.jvm.internal.r.e(a10, "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig");
        CrashConfig crashConfig = (CrashConfig) a10;
        f23076b = crashConfig;
        long currentTimeMillis = System.currentTimeMillis();
        f23078d = new C0895g6(crashConfig);
        Context d10 = Kb.d();
        if (d10 != null) {
            f23077c = new A3(d10, crashConfig, Kb.f());
        }
        if (crashConfig.getCrashConfig().getReportSessionInfo()) {
            C0937j3 type = C0937j3.f22606d;
            kotlin.jvm.internal.r.g(type, "type");
            C0865e6 a11 = AbstractC1169z5.a();
            if (a11 != null) {
                a11.a(type.f22654a, currentTimeMillis, true);
            }
            C0865e6 a12 = AbstractC1169z5.a();
            if (a12 != null) {
                C0865e6.a(a12, "s-cnt", 0, false, 4, (Object) null);
            }
        }
        if (AbstractC1159y9.f23133a.getCrashConfig().getReportOOMInfo()) {
            m10 = yj.r.m(C0952k3.f22640d, C0922i3.f22564d);
            for (AbstractC0967l3 type2 : m10) {
                kotlin.jvm.internal.r.g(type2, "type");
                C0865e6 a13 = AbstractC1169z5.a();
                if (a13 != null) {
                    a13.a(type2.f22654a, currentTimeMillis, true);
                }
            }
        }
    }

    public static void a(JSONObject payload, boolean z10, long j10) {
        kotlin.jvm.internal.r.g(payload, "payload");
        if (f23076b.getCrashConfig().getReportSessionInfo() && z10) {
            C0937j3 crashType = C0937j3.f22606d;
            kotlin.jvm.internal.r.g(crashType, "crashType");
            C0865e6 a10 = AbstractC1169z5.a();
            if (a10 != null) {
                String key = crashType.f22654a;
                kotlin.jvm.internal.r.g(key, "key");
                long j11 = a10.f22432a.getLong(key, 0L);
                String str = crashType.f22655b;
                if (j11 == 0) {
                    a10.a(str, j10, true);
                } else {
                    a10.a(str, j10 - j11, true);
                }
            }
            payload.put("crashFreeSessionLength", AbstractC1169z5.a(crashType));
            C0865e6 a11 = AbstractC1169z5.a();
            int i10 = 0;
            if (a11 != null) {
                kotlin.jvm.internal.r.g("s-cnt", b9.h.W);
                i10 = a11.f22432a.getInt("s-cnt", 0);
            }
            payload.put("crashFreeSessionCount", i10);
        }
    }

    public final void a() {
        C0865e6 a10;
        if (f23076b.getCrashConfig().getReportSessionInfo() && (a10 = AbstractC1169z5.a()) != null) {
            kotlin.jvm.internal.r.g("s-cnt", b9.h.W);
            C0865e6.a(a10, "s-cnt", a10.f22432a.getInt("s-cnt", 0) + 1, false, 4, (Object) null);
        }
        A3 a32 = f23077c;
        if (a32 != null) {
            for (AbstractC1167z3 abstractC1167z3 : a32.f21302c) {
                abstractC1167z3.a();
            }
        }
        f23078d.c();
    }

    @Override // com.inmobi.media.J2
    public final void a(Config config) {
        kotlin.jvm.internal.r.g(config, "config");
        if (config instanceof CrashConfig) {
            C0895g6 c0895g6 = f23078d;
            CrashConfig crashConfig = (CrashConfig) config;
            c0895g6.getClass();
            kotlin.jvm.internal.r.g(crashConfig, "crashConfig");
            c0895g6.f22486a = crashConfig;
            C1155y5 c1155y5 = c0895g6.f22488c;
            c1155y5.getClass();
            kotlin.jvm.internal.r.g(crashConfig, "config");
            c1155y5.f23121a.f21503a = crashConfig.getCrashConfig().getSamplingPercent();
            c1155y5.f23122b.f21503a = crashConfig.getCatchConfig().getSamplingPercent();
            c1155y5.f23123c.f21503a = crashConfig.getANRConfig().getWatchdog().getSamplingPercent();
            c1155y5.f23124d.f21503a = crashConfig.getANRConfig().getAppExitReason().getSamplingPercent();
            C0893g4 c0893g4 = c0895g6.f22487b;
            if (c0893g4 != null) {
                C0848d4 eventConfig = crashConfig.getEventConfig();
                kotlin.jvm.internal.r.g(eventConfig, "eventConfig");
                c0893g4.f22483i = eventConfig;
            }
            A3 a32 = f23077c;
            if (a32 != null) {
                kotlin.jvm.internal.r.g(crashConfig, "crashConfig");
                a32.f21300a = crashConfig;
            }
        }
    }
}
