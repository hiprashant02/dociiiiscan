package com.bytedance.sdk.openadsdk.core.BOt;

import android.content.Context;
import com.bytedance.sdk.component.ISU.zJ.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.FtF.tU;
import com.bytedance.sdk.openadsdk.FtF.zJ;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.settings.KN;
/* loaded from: classes.dex */
public class Ry {
    public static boolean Ry = false;
    private static final int tU = Integer.parseInt("1371");
    private static long zJ = System.currentTimeMillis();

    public static void Ry() {
        Context Ry2;
        if (!FtF.LbE().QM() || Ry || (Ry2 = FtF.Ry()) == null) {
            return;
        }
        try {
            zJ.Ry().tU().Ry(Ry2, true, new tU(Ry2));
            zJ.Ry().tU().Ry(Ry2, com.bytedance.sdk.openadsdk.multipro.tU.zJ());
            zJ = System.currentTimeMillis();
            Ry = true;
        } catch (Exception e10) {
            AC.Ry("TncHelper", "initTTAdNet: ", e10.getMessage());
        }
    }

    public static void tU() {
        if (!Ry) {
            return;
        }
        KN LbE = FtF.LbE();
        if (LbE.QM()) {
            long Cn = LbE.Cn();
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - zJ >= Cn) {
                zJ = currentTimeMillis;
                Context Ry2 = FtF.Ry();
                if (Ry2 == null) {
                    return;
                }
                jC.Ry().Ry(tU, Ry2).zJ();
            }
        }
    }
}
