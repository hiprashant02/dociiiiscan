package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Map;
/* loaded from: classes4.dex */
public final class om {
    public final void a(Map<String, String> map, boolean z10) {
        boolean z11;
        if (!z10 || !TextUtils.isEmpty(com.ironsource.mediationsdk.p.m().q())) {
            return;
        }
        if (map != null && !map.isEmpty()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            return;
        }
        for (String str : map.keySet()) {
            if (IronSourceUtils.doesClassExist(str)) {
                String str2 = map.get(str);
                if (!TextUtils.isEmpty(str2)) {
                    str = str2;
                }
                com.ironsource.mediationsdk.p.m().h(str);
                return;
            }
        }
    }
}
