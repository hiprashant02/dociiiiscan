package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
/* loaded from: classes.dex */
public class Ry {
    public static void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry, int i10, boolean z10) {
        if (ry == null || ry.LbE() == null || ry.LbE().size() <= 0) {
            return;
        }
        if (i10 >= ry.LbE().size()) {
            i10 = 0;
        }
        vv vvVar = ry.LbE().get(i10);
        Context Ry = FtF.Ry();
        Ry(vvVar, !TextUtils.isEmpty(z10 ? jOT.Ry(Ry).Ry(vvVar) : LbE.Ry(Ry).Ry(vvVar)), z10);
    }

    public static void Ry(final vv vvVar, final boolean z10, final boolean z11) {
        com.bytedance.sdk.openadsdk.core.fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.1
            @Override // java.lang.Runnable
            public void run() {
                if (vv.this == null) {
                    return;
                }
                try {
                    Context Ry = FtF.Ry();
                    AdSlot MSB = vv.this.MSB();
                    if (MSB != null) {
                        int tU = QlQ.tU();
                        if (tU == 0 || tU == 2) {
                            if (z11) {
                                AC.Ry(Ry).Ry(MSB.getCodeId(), vv.this);
                            } else {
                                QlQ.Ry(Ry).Ry(MSB.getCodeId(), vv.this);
                            }
                        }
                        if (z10) {
                            if (z11) {
                                AC.Ry(Ry).Ry(MSB);
                            } else {
                                QlQ.Ry(Ry).Ry(MSB);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
