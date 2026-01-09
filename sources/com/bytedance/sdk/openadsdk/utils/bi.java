package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ironsource.m5;
import com.ironsource.mediationsdk.d;
import java.util.Map;
/* loaded from: classes.dex */
public class bi {
    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, Double d10) {
        if (vvVar == null || vvVar.Cps() == null) {
            return;
        }
        Map<String, Object> Cps = vvVar.Cps();
        try {
            Object obj = vvVar.Cps().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String str = (String) Cps.get(m5.A);
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (d10 != null) {
                    str = str.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d10));
                }
                com.bytedance.sdk.openadsdk.core.FtF.zJ().Ry(str);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.AC.tU("report Win error");
        }
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, Double d10, String str, String str2) {
        if (vvVar == null || vvVar.Cps() == null) {
            return;
        }
        Map<String, Object> Cps = vvVar.Cps();
        try {
            Object obj = vvVar.Cps().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String str3 = (String) Cps.get(m5.f25292z);
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                if (d10 != null) {
                    str3 = str3.replace(d.f25436n, String.valueOf(d10));
                }
                if (str != null) {
                    str3 = str3.replace(d.f25434l, str);
                }
                if (str2 != null) {
                    str3 = str3.replace("${AUCTION_WINNER}", str2);
                }
                com.bytedance.sdk.openadsdk.core.FtF.zJ().Ry(str3);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.AC.tU("report Loss error");
        }
    }
}
