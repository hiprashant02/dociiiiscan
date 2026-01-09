package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.HashMap;
/* loaded from: classes.dex */
public class vv {
    public static void Ry(com.bytedance.sdk.component.QM.LbE lbE, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
        lbE.Ry(str, hashMap);
    }
}
