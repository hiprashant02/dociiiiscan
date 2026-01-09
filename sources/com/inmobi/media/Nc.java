package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class Nc {

    /* renamed from: a  reason: collision with root package name */
    public static final JSONObject f21770a = new JSONObject();

    /* renamed from: b  reason: collision with root package name */
    public static final LinkedHashSet f21771b = new LinkedHashSet();

    /* renamed from: c  reason: collision with root package name */
    public static Rc f21772c;

    public static void a() {
        synchronized (f21770a) {
            f21772c = null;
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    public static boolean b() {
        boolean z10;
        synchronized (f21770a) {
            Rc rc2 = f21772c;
            if (rc2 != null) {
                if (!rc2.A.get()) {
                    z10 = true;
                }
            }
            z10 = false;
        }
        return z10;
    }

    public static void c() {
        Rc rc2;
        synchronized (f21770a) {
            if (b() && (rc2 = f21772c) != null) {
                rc2.A.compareAndSet(false, true);
            }
            xj.e0 e0Var = xj.e0.f54843a;
        }
        d();
    }

    public static void d() {
        LinkedHashMap linkedHashMap = K2.f21604a;
        SignalsConfig.UnifiedIdServiceConfig unifiedIdServiceConfig = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getUnifiedIdServiceConfig();
        synchronized (f21770a) {
            String url = unifiedIdServiceConfig.getUrl();
            Config a10 = I2.a("signals", Kb.b(), null);
            kotlin.jvm.internal.r.e(a10, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
            Rc rc2 = new Rc(url, new Kc(((SignalsConfig) a10).getIncludeIdParams()), Kb.b(), unifiedIdServiceConfig.getMaxRetries(), unifiedIdServiceConfig.getRetryInterval(), unifiedIdServiceConfig.getTimeout());
            f21772c = rc2;
            RunnableC0969l5 runnableC0969l5 = new RunnableC0969l5(new Oc(rc2, f21771b), rc2);
            HashMap hashMap = new HashMap();
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("UnifiedIdNetworkCallRequested", hashMap, EnumC0991mc.f22736a);
            ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22706b.getValue()).submit(runnableC0969l5);
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    public static void e() {
        synchronized (f21770a) {
            Rc rc2 = f21772c;
            if (rc2 != null) {
                rc2.A.compareAndSet(false, true);
            }
            f21772c = null;
            f21771b.clear();
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }
}
