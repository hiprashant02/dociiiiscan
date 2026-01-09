package com.ironsource;

import com.ironsource.ai;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public final class rs implements ai, ai.a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Integer> f26950a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Integer> f26951b = new HashMap();

    @Override // com.ironsource.ai.a
    public void a(ai.b smash) {
        kotlin.jvm.internal.r.g(smash, "smash");
        synchronized (this) {
            String c10 = smash.c();
            if (this.f26950a.containsKey(c10)) {
                Map<String, Integer> map = this.f26950a;
                Integer num = map.get(c10);
                kotlin.jvm.internal.r.d(num);
                map.put(c10, Integer.valueOf(num.intValue() + 1));
            }
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    @Override // com.ironsource.ai
    public boolean b(ai.b smash) {
        boolean z10;
        kotlin.jvm.internal.r.g(smash, "smash");
        synchronized (this) {
            String c10 = smash.c();
            if (this.f26950a.containsKey(c10)) {
                Integer num = this.f26950a.get(c10);
                kotlin.jvm.internal.r.d(num);
                if (num.intValue() >= smash.b()) {
                    z10 = true;
                }
            }
            z10 = false;
        }
        return z10;
    }

    @Override // com.ironsource.ai.a
    public void a(List<? extends ai.b> smashes) {
        kotlin.jvm.internal.r.g(smashes, "smashes");
        for (ai.b bVar : smashes) {
            this.f26950a.put(bVar.c(), 0);
            this.f26951b.put(bVar.c(), Integer.valueOf(bVar.b()));
        }
    }

    @Override // com.ironsource.ai
    public boolean a() {
        for (String str : this.f26951b.keySet()) {
            Integer num = this.f26950a.get(str);
            kotlin.jvm.internal.r.d(num);
            int intValue = num.intValue();
            Integer num2 = this.f26951b.get(str);
            kotlin.jvm.internal.r.d(num2);
            if (intValue < num2.intValue()) {
                return false;
            }
        }
        return true;
    }
}
