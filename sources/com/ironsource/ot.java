package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public final class ot extends ha {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot(w1 adUnitData, dw waterfallInstances) {
        super(adUnitData, waterfallInstances);
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
    }

    private final int a(dw dwVar) {
        Integer num;
        List<a0> b10 = dwVar.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : b10) {
            if (((a0) obj).v()) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Integer valueOf = Integer.valueOf(b((a0) it2.next()));
            while (it2.hasNext()) {
                Integer valueOf2 = Integer.valueOf(b((a0) it2.next()));
                if (valueOf.compareTo(valueOf2) > 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }

    private final int b(a0 a0Var) {
        return a0Var.h().l();
    }

    @Override // com.ironsource.g0
    protected boolean a(a0 instance, dw waterfallInstances) {
        kotlin.jvm.internal.r.g(instance, "instance");
        kotlin.jvm.internal.r.g(waterfallInstances, "waterfallInstances");
        return a(waterfallInstances) < b(instance);
    }
}
