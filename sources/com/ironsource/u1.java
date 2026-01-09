package com.ironsource;

import com.ironsource.gf;
import com.ironsource.t;
import com.unity3d.mediation.LevelPlay;
import java.util.Map;
/* loaded from: classes4.dex */
public final class u1 implements k8 {

    /* renamed from: a  reason: collision with root package name */
    private final wl f27887a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<LevelPlay.AdFormat, t> f27888b;

    public u1(wl tools, Map<LevelPlay.AdFormat, t> adFormatsConfigurations) {
        kotlin.jvm.internal.r.g(tools, "tools");
        kotlin.jvm.internal.r.g(adFormatsConfigurations, "adFormatsConfigurations");
        this.f27887a = tools;
        this.f27888b = adFormatsConfigurations;
    }

    private final void b(gf.a aVar, String str, t.d dVar) {
        dp e10 = dVar.e();
        if (e10 != null) {
            n8 n8Var = n8.Pacing;
            a(aVar.a(str, n8Var, new e8(e10.a(), e10.b(), e10.c())), str, n8Var);
        }
    }

    @Override // com.ironsource.k8
    public void a(gf.a cappingService) {
        kotlin.jvm.internal.r.g(cappingService, "cappingService");
        for (Map.Entry<LevelPlay.AdFormat, t> entry : this.f27888b.entrySet()) {
            for (Map.Entry<String, t.d> entry2 : entry.getValue().a().entrySet()) {
                String key = entry2.getKey();
                t.d value = entry2.getValue();
                a(cappingService, key, value);
                b(cappingService, key, value);
            }
        }
    }

    private final void a(gf.a aVar, String str, t.d dVar) {
        h8 b10 = dVar.b();
        if (b10 != null) {
            n8 n8Var = n8.ShowCount;
            a(aVar.a(str, n8Var, new e8(b10.a(), b10.b(), b10.c())), str, n8Var);
        }
    }

    private final void a(Object obj, String str, n8 n8Var) {
        Throwable e10 = xj.p.e(obj);
        if (e10 != null) {
            this.f27887a.a(str, new i8().a(n8Var), e10.getMessage());
        }
    }
}
