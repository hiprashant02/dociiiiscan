package com.ironsource;

import com.ironsource.gf;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class pa implements gf, gf.a {

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap<String, ma> f26622a = new ConcurrentHashMap<>();

    @Override // com.ironsource.gf
    public l8 a(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        ma maVar = this.f26622a.get(identifier);
        return (maVar == null || maVar.a()) ? new l8(false, null, 2, null) : new l8(true, n8.Delivery);
    }

    @Override // com.ironsource.gf.a
    public void b(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
    }

    @Override // com.ironsource.gf.a
    public Object a(String identifier, n8 cappingType, ef cappingConfig) {
        Object a10;
        kotlin.jvm.internal.r.g(identifier, "identifier");
        kotlin.jvm.internal.r.g(cappingType, "cappingType");
        kotlin.jvm.internal.r.g(cappingConfig, "cappingConfig");
        Object a11 = cappingConfig.a();
        if (xj.p.h(a11)) {
            ma maVar = (ma) a11;
            if (maVar != null) {
                this.f26622a.put(identifier, maVar);
            }
        } else {
            Throwable e10 = xj.p.e(a11);
            if (e10 != null) {
                a10 = xj.q.a(e10);
                return xj.p.b(a10);
            }
        }
        a10 = xj.e0.f54843a;
        return xj.p.b(a10);
    }
}
