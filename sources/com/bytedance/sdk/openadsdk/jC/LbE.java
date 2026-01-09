package com.bytedance.sdk.openadsdk.jC;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.kV;
import java.util.Map;
/* loaded from: classes.dex */
public final class LbE extends Ry {
    public static zJ Ry;

    public static String Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, String str) {
        if (!kV.zJ()) {
            return str;
        }
        zJ Ry2 = tU.Ry("net");
        if (Ry2 == null) {
            return str;
        }
        Map map = (Map) Ry2.Ry(1, str);
        if (map == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get("header");
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                zJVar.tU(str3, (String) map2.get(str3));
            }
        }
        return str;
    }
}
