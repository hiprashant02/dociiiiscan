package com.ironsource;
/* loaded from: classes4.dex */
public abstract class ws {

    /* renamed from: a  reason: collision with root package name */
    private final o0 f28297a;

    public ws(o0 o0Var) {
        this.f28297a = o0Var;
    }

    public final o0 a() {
        return this.f28297a;
    }

    public abstract dt b();

    public final v a(mm<ws, v> mapper) {
        kotlin.jvm.internal.r.g(mapper, "mapper");
        return mapper.a(this);
    }
}
