package com.ironsource;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* loaded from: classes4.dex */
public final class qc {

    /* renamed from: a  reason: collision with root package name */
    public static final qc f26831a = new qc();

    /* renamed from: b  reason: collision with root package name */
    public static final String f26832b = "ext_";

    private qc() {
    }

    public final Map<String, String> a(Bundle bundle) {
        Set<String> set;
        int t10;
        int d10;
        int b10;
        String obj;
        Map<String, String> g10;
        if (bundle != null) {
            set = bundle.keySet();
        } else {
            set = null;
        }
        if (set == null) {
            g10 = yj.m0.g();
            return g10;
        }
        t10 = yj.s.t(set, 10);
        d10 = yj.l0.d(t10);
        b10 = ok.g.b(d10, 16);
        LinkedHashMap linkedHashMap = new LinkedHashMap(b10);
        for (String str : set) {
            String str2 = f26832b + str;
            Object obj2 = bundle.get(str);
            if (obj2 instanceof Iterable) {
                obj = yj.z.S((Iterable) obj2, ", ", null, null, 0, null, null, 62, null);
            } else if (obj2 == null) {
                obj = null;
            } else {
                obj = obj2.toString();
            }
            xj.o a10 = xj.u.a(str2, obj);
            linkedHashMap.put(a10.c(), a10.d());
        }
        return linkedHashMap;
    }
}
