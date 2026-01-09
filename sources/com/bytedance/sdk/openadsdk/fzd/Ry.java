package com.bytedance.sdk.openadsdk.fzd;

import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.openadsdk.core.kp;
import com.bytedance.sdk.openadsdk.fzd.Ry.KN;
import com.bytedance.sdk.openadsdk.utils.qi;
/* loaded from: classes.dex */
public class Ry {
    public static void Ry() {
        if (qi.QlQ()) {
            qi.Ry(new jC("DailyTaskHelper") { // from class: com.bytedance.sdk.openadsdk.fzd.Ry.1
                @Override // java.lang.Runnable
                public void run() {
                    Ry.zJ();
                }
            });
        } else {
            zJ();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zJ() {
        com.bytedance.sdk.openadsdk.LbE.Ry.Ry.tU();
        KN.zJ();
        com.bytedance.sdk.openadsdk.LbE.Ry.KN.Ry();
        kp.Ry();
    }
}
