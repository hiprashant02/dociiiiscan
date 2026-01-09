package com.bytedance.sdk.openadsdk.fzd.tU;

import com.bytedance.sdk.component.jC.zJ;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.fzd.Ry.LbE;
import com.bytedance.sdk.openadsdk.fzd.tU;
/* loaded from: classes.dex */
public class Ry implements zJ {
    @Override // com.bytedance.sdk.component.jC.zJ
    public void Ry(final com.bytedance.sdk.component.jC.tU.Ry ry) {
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry();
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("stats_sdk_thread_num", false, new tU() { // from class: com.bytedance.sdk.openadsdk.fzd.tU.Ry.1
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                com.bytedance.sdk.component.jC.tU.Ry ry2;
                if (!FtF.LbE().qH() || (ry2 = ry) == null || ry2.Ry() == null) {
                    return null;
                }
                return LbE.tU().Ry("stats_sdk_thread_num").tU(ry.Ry().toString());
            }
        });
    }
}
