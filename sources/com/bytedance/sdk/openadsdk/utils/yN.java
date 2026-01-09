package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.BOt;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class yN implements com.bytedance.sdk.openadsdk.oem.Ry {
    private static final yN Ry = new yN();
    private static com.bytedance.sdk.openadsdk.component.reward.Ry.Ry tU;
    private static boolean zJ;

    public static void Ry(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        com.bytedance.sdk.openadsdk.core.model.kp JEU = ry.tU.JEU();
        if (JEU == null || !JEU.Ry()) {
            return;
        }
        tU = ry;
        IPMiBroadcastReceiver Ry2 = IPMiBroadcastReceiver.Ry(ry.cD);
        if (Ry2 != null) {
            Ry2.Ry(Ry);
        }
    }

    public static void tU() {
        zJ = true;
    }

    public static void Ry() {
        if (tU == null) {
            return;
        }
        tU = null;
        IPMiBroadcastReceiver Ry2 = IPMiBroadcastReceiver.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry());
        if (Ry2 != null) {
            Ry2.Ry();
        }
        zJ = false;
    }

    @Override // com.bytedance.sdk.openadsdk.oem.Ry
    public void Ry(String str, final int i10) {
        com.bytedance.sdk.openadsdk.core.model.zJ XXD;
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = tU;
        if (ry == null || (XXD = ry.tU.XXD()) == null) {
            return;
        }
        String zJ2 = XXD.zJ();
        if (TextUtils.isEmpty(zJ2) || !zJ2.equals(str)) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.yN.1
            @Override // java.lang.Runnable
            public void run() {
                int i11;
                boolean z10;
                if (yN.tU != null && (i11 = i10) > 0 && i11 <= 5) {
                    boolean z11 = true;
                    if (i11 == 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (yN.zJ) {
                        yN.tU.f10830wb.LbE();
                        HashMap hashMap = new HashMap();
                        hashMap.put("click_scence", 4);
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry("click", yN.tU.tU, new BOt.Ry().Ry(), yN.tU.QlQ, true, (Map<String, Object>) hashMap, 1);
                    } else {
                        z11 = z10;
                    }
                    if (z11) {
                        yN.Ry();
                    }
                }
            }
        });
    }
}
