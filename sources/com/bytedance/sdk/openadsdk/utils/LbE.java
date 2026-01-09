package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.microsoft.identity.client.internal.MsalUtils;
/* loaded from: classes.dex */
public class LbE {
    public static String Ry(String str) {
        if (!com.bytedance.sdk.component.utils.AC.LbE()) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        com.bytedance.sdk.openadsdk.core.model.ISU isu = new com.bytedance.sdk.openadsdk.core.model.ISU(com.bytedance.sdk.openadsdk.core.QM.tU().yN());
        StringBuilder sb2 = new StringBuilder(str);
        for (String str2 : isu.tU()) {
            if (sb2.toString().contains(str2)) {
                if (sb2.toString().contains(MsalUtils.QUERY_STRING_SYMBOL)) {
                    sb2.append("&");
                    sb2.append(isu.Ry());
                } else {
                    sb2.append(MsalUtils.QUERY_STRING_SYMBOL);
                    sb2.append(isu.Ry());
                }
            }
        }
        return sb2.toString();
    }
}
