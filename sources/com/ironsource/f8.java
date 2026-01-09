package com.ironsource;

import xj.p;
/* loaded from: classes4.dex */
public final class f8 implements ff {

    /* renamed from: a  reason: collision with root package name */
    private final Boolean f24335a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f24336b;

    /* renamed from: c  reason: collision with root package name */
    private final m8 f24337c;

    public f8(Boolean bool, Integer num, m8 m8Var) {
        this.f24335a = bool;
        this.f24336b = num;
        this.f24337c = m8Var;
    }

    @Override // com.ironsource.ff
    public Object a() {
        Exception exc;
        Object obj;
        Boolean bool = this.f24335a;
        if (bool == null) {
            p.a aVar = xj.p.f54856b;
            exc = new Exception("enabled flag is not provided or invalid");
        } else {
            if (!bool.booleanValue()) {
                p.a aVar2 = xj.p.f54856b;
                obj = Boolean.FALSE;
            } else {
                Integer num = this.f24336b;
                if (num != null && num.intValue() > 0) {
                    if (this.f24337c == null) {
                        p.a aVar3 = xj.p.f54856b;
                        exc = new Exception("unit flag is not provided or invalid");
                    } else {
                        p.a aVar4 = xj.p.f54856b;
                        obj = Boolean.TRUE;
                    }
                } else {
                    p.a aVar5 = xj.p.f54856b;
                    exc = new Exception("limit flag is not provided or invalid");
                }
            }
            return xj.p.b(obj);
        }
        obj = xj.q.a(exc);
        return xj.p.b(obj);
    }
}
