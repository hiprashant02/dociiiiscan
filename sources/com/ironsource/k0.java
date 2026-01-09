package com.ironsource;

import com.ironsource.q1;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes4.dex */
public final class k0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f24984a;

    /* renamed from: b  reason: collision with root package name */
    private final List<i0> f24985b = new CopyOnWriteArrayList();

    public k0(int i10) {
        this.f24984a = i10;
    }

    private final boolean b() {
        if (this.f24984a == 0) {
            return true;
        }
        return false;
    }

    private final boolean c() {
        if (this.f24984a != -1) {
            return true;
        }
        return false;
    }

    public final void a(i0 i0Var) {
        if (b()) {
            return;
        }
        if (a()) {
            yj.w.B(this.f24985b);
        }
        if (i0Var == null) {
            i0Var = new i0(q1.a.NotPartOfWaterfall);
        }
        this.f24985b.add(i0Var);
    }

    public final String d() {
        int t10;
        String S;
        List<i0> list = this.f24985b;
        t10 = yj.s.t(list, 10);
        ArrayList arrayList = new ArrayList(t10);
        for (i0 i0Var : list) {
            arrayList.add(Integer.valueOf(i0Var.b().ordinal()));
        }
        S = yj.z.S(arrayList, SchemaConstants.SEPARATOR_COMMA, null, null, 0, null, null, 62, null);
        return S;
    }

    private final boolean a() {
        return c() && this.f24985b.size() >= this.f24984a;
    }
}
