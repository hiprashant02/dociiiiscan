package com.inmobi.media;

import android.util.Base64;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.RootConfig;
import com.inmobi.media.Fc;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public abstract class Fc {
    public static String a(Map map, String str) {
        HashMap i10;
        HashMap hashMap;
        C0894g5 a10 = Ea.a("getToken", "AB", false);
        long currentTimeMillis = System.currentTimeMillis();
        if (map != null) {
            Lb.a((String) map.get("tp"));
            Lb.b((String) map.get("tp-v"));
        }
        a();
        if (!Kb.q()) {
            if (a10 != null) {
                kotlin.jvm.internal.r.f("com.inmobi.media.Fc", "LOG_TAG");
                a10.b("com.inmobi.media.Fc", "InMobi SDK is not initialised. Cannot fetch a token.");
            }
            a(90, currentTimeMillis, a10);
            return null;
        }
        LinkedHashMap linkedHashMap = K2.f21604a;
        RootConfig rootConfig = (RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", null);
        if (rootConfig.isMonetizationDisabled()) {
            a(2012, currentTimeMillis, a10);
            if (a10 != null) {
                kotlin.jvm.internal.r.f("com.inmobi.media.Fc", "LOG_TAG");
                a10.b("com.inmobi.media.Fc", "Monetization disabled. cannot provide token");
            }
            return null;
        }
        AdConfig adConfig = (AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null);
        Gc gc2 = new Gc(new Kc(adConfig.getIncludeIdParams()), a10, rootConfig, adConfig);
        gc2.C = map;
        gc2.B = str;
        i10 = yj.m0.i(xj.u.a("h-user-agent", Kb.k()));
        if (i10 != null && (hashMap = gc2.f22671k) != null) {
            hashMap.putAll(i10);
        }
        gc2.f();
        if (gc2.f22664d) {
            a(currentTimeMillis, a10);
            if (a10 != null) {
                kotlin.jvm.internal.r.f("com.inmobi.media.Fc", "LOG_TAG");
                a10.a("com.inmobi.media.Fc", "get signals success");
            }
            String c10 = gc2.c();
            Charset charset = kotlin.text.e.f48076b;
            byte[] bytes = c10.getBytes(charset);
            kotlin.jvm.internal.r.f(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] encode = Base64.encode(bytes, 8);
            kotlin.jvm.internal.r.f(encode, "encode(...)");
            return new String(encode, charset);
        }
        if (a10 != null) {
            kotlin.jvm.internal.r.f("com.inmobi.media.Fc", "LOG_TAG");
            a10.b("com.inmobi.media.Fc", "get Signals failed - GDPR Compliance");
        }
        a(2141, currentTimeMillis, a10);
        return null;
    }

    public static final void b() {
        HashMap i10;
        i10 = yj.m0.i(xj.u.a("networkType", E3.q()), xj.u.a("plType", "AB"));
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("AdGetSignalsCalled", i10, EnumC0991mc.f22736a);
    }

    public static void a(final int i10, final long j10, C0894g5 c0894g5) {
        if (c0894g5 != null) {
            kotlin.jvm.internal.r.f("com.inmobi.media.Fc", "LOG_TAG");
            c0894g5.c("com.inmobi.media.Fc", "submitAdGetSignalsFailed - errorCode - " + i10 + ", startTime - " + j10);
        }
        Kb.a(new Runnable() { // from class: af.c0
            @Override // java.lang.Runnable
            public final void run() {
                Fc.a(j10, i10);
            }
        });
        if (c0894g5 != null) {
            c0894g5.a();
        }
    }

    public static final void a(long j10, int i10) {
        HashMap i11;
        i11 = yj.m0.i(xj.u.a("latency", Long.valueOf(System.currentTimeMillis() - j10)), xj.u.a("networkType", E3.q()), xj.u.a("errorCode", Integer.valueOf(i10)), xj.u.a("plType", "AB"));
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("AdGetSignalsFailed", i11, EnumC0991mc.f22736a);
    }

    public static void a(final long j10, C0894g5 c0894g5) {
        if (c0894g5 != null) {
            kotlin.jvm.internal.r.f("com.inmobi.media.Fc", "LOG_TAG");
            c0894g5.c("com.inmobi.media.Fc", "submitAdGetSignalsSucceeded - startTime - " + j10);
        }
        Kb.a(new Runnable() { // from class: af.b0
            @Override // java.lang.Runnable
            public final void run() {
                Fc.a(j10);
            }
        });
        if (c0894g5 != null) {
            c0894g5.a();
        }
    }

    public static final void a(long j10) {
        HashMap i10;
        i10 = yj.m0.i(xj.u.a("latency", Long.valueOf(System.currentTimeMillis() - j10)), xj.u.a("networkType", E3.q()), xj.u.a("plType", "AB"));
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("AdGetSignalsSucceeded", i10, EnumC0991mc.f22736a);
    }

    public static void a() {
        Kb.a(new Runnable() { // from class: af.d0
            @Override // java.lang.Runnable
            public final void run() {
                Fc.b();
            }
        });
    }
}
