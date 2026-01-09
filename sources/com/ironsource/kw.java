package com.ironsource;

import com.ironsource.q7;
import java.util.List;
/* loaded from: classes4.dex */
public final class kw<Smash extends q7<?>> {

    /* renamed from: a  reason: collision with root package name */
    private final lw<Smash> f25080a;

    public kw(lw<Smash> smashPicker) {
        kotlin.jvm.internal.r.g(smashPicker, "smashPicker");
        this.f25080a = smashPicker;
    }

    public final List<Smash> a() {
        return this.f25080a.c();
    }

    public final boolean b() {
        if (this.f25080a.c().isEmpty() && this.f25080a.a().isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        if (this.f25080a.d() == 0) {
            return true;
        }
        return false;
    }
}
