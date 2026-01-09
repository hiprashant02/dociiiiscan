package com.ironsource;

import com.ironsource.gf;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class ap implements gf, gf.a {

    /* renamed from: a  reason: collision with root package name */
    private final q9 f23339a;

    /* renamed from: b  reason: collision with root package name */
    private final zf f23340b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, zo> f23341c;

    public ap(q9 currentTimeProvider, zf repository) {
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        kotlin.jvm.internal.r.g(repository, "repository");
        this.f23339a = currentTimeProvider;
        this.f23340b = repository;
        this.f23341c = new LinkedHashMap();
    }

    @Override // com.ironsource.gf
    public l8 a(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        zo zoVar = this.f23341c.get(identifier);
        if (zoVar != null && a(zoVar, identifier)) {
            return new l8(true, n8.Pacing);
        }
        return new l8(false, null, 2, null);
    }

    @Override // com.ironsource.gf.a
    public void b(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        if (this.f23341c.get(identifier) == null) {
            return;
        }
        this.f23340b.a(this.f23339a.a(), identifier);
    }

    @Override // com.ironsource.gf.a
    public Object a(String identifier, n8 cappingType, ef cappingConfig) {
        Object a10;
        kotlin.jvm.internal.r.g(identifier, "identifier");
        kotlin.jvm.internal.r.g(cappingType, "cappingType");
        kotlin.jvm.internal.r.g(cappingConfig, "cappingConfig");
        Object b10 = cappingConfig.b();
        if (xj.p.h(b10)) {
            zo zoVar = (zo) b10;
            if (zoVar != null) {
                this.f23341c.put(identifier, zoVar);
            }
        } else {
            Throwable e10 = xj.p.e(b10);
            if (e10 != null) {
                a10 = xj.q.a(e10);
                return xj.p.b(a10);
            }
        }
        a10 = xj.e0.f54843a;
        return xj.p.b(a10);
    }

    public final Map<String, zo> a() {
        return this.f23341c;
    }

    private final boolean a(zo zoVar, String str) {
        Long a10 = this.f23340b.a(str);
        if (a10 != null) {
            a10.longValue();
            return this.f23339a.a() - a10.longValue() < zoVar.a();
        }
        return false;
    }
}
