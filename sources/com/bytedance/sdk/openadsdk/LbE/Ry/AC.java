package com.bytedance.sdk.openadsdk.LbE.Ry;

import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.utils.pIU;
import com.bytedance.sdk.openadsdk.utils.qi;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class AC implements com.bytedance.sdk.openadsdk.fzd.zJ.tU {
    public static final AC Ry = new AC();

    private AC() {
    }

    @Override // com.bytedance.sdk.openadsdk.fzd.zJ.tU
    public void Ry(com.bytedance.sdk.openadsdk.fzd.tU tUVar) {
        Ry(tUVar, false);
    }

    @Override // com.bytedance.sdk.openadsdk.fzd.zJ.tU
    public void Ry(final com.bytedance.sdk.openadsdk.fzd.tU tUVar, final boolean z10) {
        Ry(new com.bytedance.sdk.component.jC.jC("uploadLogEvent") { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.AC.1
            @Override // java.lang.Runnable
            public void run() {
                byte b10;
                try {
                    com.bytedance.sdk.openadsdk.fzd.Ry.zJ logStats = tUVar.getLogStats();
                    if (logStats == null) {
                        return;
                    }
                    com.bytedance.sdk.component.KN.Ry.LbE.Ry.Ry ry = new com.bytedance.sdk.component.KN.Ry.LbE.Ry.Ry(pIU.Ry(), logStats.Ry());
                    ry.zJ((byte) 0);
                    if (z10) {
                        b10 = 2;
                    } else {
                        b10 = 3;
                    }
                    ry.tU(b10);
                    ry.Ry((byte) 1);
                    if (com.bytedance.sdk.component.KN.Ry.tU.tU()) {
                        LbE.Ry(FtF.Ry(), com.bytedance.sdk.openadsdk.multipro.tU.zJ());
                    }
                    com.bytedance.sdk.component.KN.Ry.tU.Ry(ry);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void Ry(com.bytedance.sdk.component.jC.jC jCVar) {
        if (jCVar == null) {
            return;
        }
        if (!qi.KN()) {
            qi.tU(jCVar, 5);
        } else {
            jCVar.run();
        }
    }
}
