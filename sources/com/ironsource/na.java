package com.ironsource;

import xj.p;
/* loaded from: classes4.dex */
public final class na implements ff {

    /* renamed from: a  reason: collision with root package name */
    private final Boolean f26321a;

    public na(Boolean bool) {
        this.f26321a = bool;
    }

    @Override // com.ironsource.ff
    public Object a() {
        Boolean bool = this.f26321a;
        if (bool == null) {
            p.a aVar = xj.p.f54856b;
            return xj.p.b(xj.q.a(new Exception("enabled flag is not provided or invalid")));
        }
        return xj.p.b(bool);
    }
}
