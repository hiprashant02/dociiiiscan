package com.ironsource;

import com.ironsource.fg;
import com.ironsource.t;
import java.util.Map;
import xj.p;
/* loaded from: classes4.dex */
public final class jq {

    /* renamed from: a  reason: collision with root package name */
    private final wl f24961a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, t.d> f24962b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, t.d> f24963c;

    public jq(wl tools, Map<String, t.d> map, Map<String, t.d> map2) {
        kotlin.jvm.internal.r.g(tools, "tools");
        this.f24961a = tools;
        this.f24962b = map;
        this.f24963c = map2;
    }

    private final Object a(String str, Integer num) {
        Object a10;
        if (str == null || num == null) {
            p.a aVar = xj.p.f54856b;
            a10 = xj.q.a(new Exception("name - " + str + " or amount - " + num + " is not provided or invalid"));
        } else {
            p.a aVar2 = xj.p.f54856b;
            a10 = xj.e0.f54843a;
        }
        return xj.p.b(a10);
    }

    private final void b(fg.a aVar, String str, String str2, Integer num) {
        Object a10 = a(str2, num);
        if (xj.p.h(a10)) {
            xj.e0 e0Var = (xj.e0) a10;
            kotlin.jvm.internal.r.d(str2);
            kotlin.jvm.internal.r.d(num);
            aVar.a(str, str2, num.intValue());
        }
        Throwable e10 = xj.p.e(a10);
        if (e10 != null) {
            this.f24961a.b(str, 3004, e10.getMessage());
        }
    }

    public final void a(fg.a rewardService) {
        kotlin.jvm.internal.r.g(rewardService, "rewardService");
        Map<String, t.d> map = this.f24963c;
        if (map != null && (r0 = map.entrySet().iterator()) != null) {
            for (Map.Entry<String, t.d> entry : map.entrySet()) {
                String key = entry.getKey();
                hq f10 = entry.getValue().f();
                if (f10 != null) {
                    b(rewardService, key, f10.b(), f10.a());
                }
            }
        }
        Map<String, t.d> map2 = this.f24962b;
        if (map2 == null || (r0 = map2.entrySet().iterator()) == null) {
            return;
        }
        for (Map.Entry<String, t.d> entry2 : map2.entrySet()) {
            String key2 = entry2.getKey();
            hq a10 = entry2.getValue().a();
            if (a10 != null) {
                a(rewardService, key2, a10.b(), a10.a());
            }
        }
    }

    private final void a(fg.a aVar, String str, String str2, Integer num) {
        Object a10 = a(str2, num);
        if (xj.p.h(a10)) {
            xj.e0 e0Var = (xj.e0) a10;
            kotlin.jvm.internal.r.d(str2);
            kotlin.jvm.internal.r.d(num);
            aVar.b(str, str2, num.intValue());
        }
        Throwable e10 = xj.p.e(a10);
        if (e10 != null) {
            this.f24961a.b(str, 3004, e10.getMessage());
        }
    }
}
