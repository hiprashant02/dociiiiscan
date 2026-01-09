package androidx.work.impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: StartStopToken.kt */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f7043a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Map<i2.m, a0> f7044b = new LinkedHashMap();

    public final boolean a(i2.m id2) {
        boolean containsKey;
        kotlin.jvm.internal.r.g(id2, "id");
        synchronized (this.f7043a) {
            containsKey = this.f7044b.containsKey(id2);
        }
        return containsKey;
    }

    public final a0 b(i2.m id2) {
        a0 remove;
        kotlin.jvm.internal.r.g(id2, "id");
        synchronized (this.f7043a) {
            remove = this.f7044b.remove(id2);
        }
        return remove;
    }

    public final List<a0> c(String workSpecId) {
        List<a0> i02;
        kotlin.jvm.internal.r.g(workSpecId, "workSpecId");
        synchronized (this.f7043a) {
            Map<i2.m, a0> map = this.f7044b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<i2.m, a0> entry : map.entrySet()) {
                if (kotlin.jvm.internal.r.b(entry.getKey().b(), workSpecId)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (i2.m mVar : linkedHashMap.keySet()) {
                this.f7044b.remove(mVar);
            }
            i02 = yj.z.i0(linkedHashMap.values());
        }
        return i02;
    }

    public final a0 d(i2.m id2) {
        a0 a0Var;
        kotlin.jvm.internal.r.g(id2, "id");
        synchronized (this.f7043a) {
            Map<i2.m, a0> map = this.f7044b;
            a0 a0Var2 = map.get(id2);
            if (a0Var2 == null) {
                a0Var2 = new a0(id2);
                map.put(id2, a0Var2);
            }
            a0Var = a0Var2;
        }
        return a0Var;
    }

    public final a0 e(i2.u spec) {
        kotlin.jvm.internal.r.g(spec, "spec");
        return d(i2.x.a(spec));
    }
}
