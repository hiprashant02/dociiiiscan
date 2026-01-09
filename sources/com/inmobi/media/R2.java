package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
/* loaded from: classes4.dex */
public final class R2 {
    public static final xj.o a(TreeMap treeMap) {
        List j10;
        List j11;
        if (treeMap.isEmpty()) {
            j10 = yj.r.j();
            j11 = yj.r.j();
            return xj.u.a(j10, j11);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        M2 m22 = new M2();
        for (Map.Entry entry : treeMap.entrySet()) {
            String str = (String) entry.getKey();
            long a10 = m22.a(str, ((Config) entry.getValue()).getAccountId$media_release());
            arrayList.add(str);
            arrayList2.add(Long.valueOf(a10));
        }
        return xj.u.a(arrayList, arrayList2);
    }
}
