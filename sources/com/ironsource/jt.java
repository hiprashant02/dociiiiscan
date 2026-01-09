package com.ironsource;
/* loaded from: classes4.dex */
public final class jt {

    /* renamed from: a  reason: collision with root package name */
    private final String f24971a;

    /* renamed from: b  reason: collision with root package name */
    private final String f24972b;

    public jt(String identifier, String baseConst) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        kotlin.jvm.internal.r.g(baseConst, "baseConst");
        this.f24971a = identifier;
        this.f24972b = baseConst;
    }

    public final String a() {
        return this.f24971a + '_' + this.f24972b;
    }
}
