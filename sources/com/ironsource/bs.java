package com.ironsource;

import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public final class bs {

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f23762b;

    /* renamed from: a  reason: collision with root package name */
    public static final bs f23761a = new bs();

    /* renamed from: c  reason: collision with root package name */
    private static as f23763c = as.NOT_INIT;

    private bs() {
    }

    public final synchronized as a() {
        return f23763c;
    }

    public final as b() {
        boolean b10;
        Boolean bool = f23762b;
        if (bool == null) {
            b10 = true;
        } else {
            b10 = kotlin.jvm.internal.r.b(bool, Boolean.FALSE);
        }
        if (b10) {
            return as.NOT_INIT;
        }
        if (kotlin.jvm.internal.r.b(bool, Boolean.TRUE)) {
            return f23763c;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final synchronized void a(as asVar) {
        kotlin.jvm.internal.r.g(asVar, "<set-?>");
        f23763c = asVar;
    }

    public final void a(boolean z10) {
        f23762b = Boolean.valueOf(z10);
    }
}
