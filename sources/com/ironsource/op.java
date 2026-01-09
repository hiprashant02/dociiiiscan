package com.ironsource;

import com.ironsource.ag;
import com.ironsource.t;
import com.unity3d.mediation.LevelPlay;
import java.util.Map;
/* loaded from: classes4.dex */
public final class op {

    /* renamed from: a  reason: collision with root package name */
    private final wl f26545a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<LevelPlay.AdFormat, t> f26546b;

    public op(wl tools, Map<LevelPlay.AdFormat, t> adFormatsConfigurations) {
        kotlin.jvm.internal.r.g(tools, "tools");
        kotlin.jvm.internal.r.g(adFormatsConfigurations, "adFormatsConfigurations");
        this.f26545a = tools;
        this.f26546b = adFormatsConfigurations;
    }

    private final void b(ag.a aVar, String str, LevelPlay.AdFormat adFormat, t.d dVar) {
        Boolean bool;
        n8 n8Var = n8.Delivery;
        oa c10 = dVar.c();
        if (c10 != null) {
            bool = Boolean.valueOf(c10.a());
        } else {
            bool = null;
        }
        a(aVar.a(str, adFormat, n8Var, new e8(bool, null, null, 6, null)), str, adFormat, n8Var);
    }

    private final void c(ag.a aVar, String str, LevelPlay.AdFormat adFormat, t.d dVar) {
        dp e10 = dVar.e();
        if (e10 != null) {
            n8 n8Var = n8.Pacing;
            a(aVar.a(str, adFormat, n8Var, new e8(e10.a(), e10.b(), m8.Second)), str, adFormat, n8Var);
        }
    }

    public final void a(ag.a cappingService) {
        kotlin.jvm.internal.r.g(cappingService, "cappingService");
        for (Map.Entry<LevelPlay.AdFormat, t> entry : this.f26546b.entrySet()) {
            LevelPlay.AdFormat key = entry.getKey();
            for (Map.Entry<String, t.d> entry2 : entry.getValue().c().entrySet()) {
                String key2 = entry2.getKey();
                t.d value = entry2.getValue();
                b(cappingService, key2, key, value);
                a(cappingService, key2, key, value);
                c(cappingService, key2, key, value);
            }
        }
    }

    private final void a(ag.a aVar, String str, LevelPlay.AdFormat adFormat, t.d dVar) {
        h8 b10 = dVar.b();
        if (b10 != null) {
            n8 n8Var = n8.ShowCount;
            a(aVar.a(str, adFormat, n8Var, new e8(b10.a(), b10.b(), b10.c())), str, adFormat, n8Var);
        }
    }

    private final void a(Object obj, String str, LevelPlay.AdFormat adFormat, n8 n8Var) {
        Throwable e10 = xj.p.e(obj);
        if (e10 != null) {
            this.f26545a.a(str, adFormat, new i8().a(n8Var), e10.getMessage());
        }
    }
}
