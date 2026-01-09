package com.bytedance.sdk.openadsdk.LbE.Ry;

import android.content.Context;
import com.bytedance.sdk.component.KN.Ry.Ry;
import com.bytedance.sdk.openadsdk.core.FtF;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class LbE {
    public static AtomicInteger Ry = new AtomicInteger(0);
    public static final AtomicBoolean tU = new AtomicBoolean(false);

    public static void Ry(Context context, boolean z10) {
        if (tU.compareAndSet(false, true)) {
            com.bytedance.sdk.component.KN.Ry.tU.Ry(new Ry.C0192Ry().Ry(new BOt()).tU(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry.zJ()).zJ(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry.QlQ()).Ry(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry.LbE()).Ry(z10).Ry(new jOT()).Ry(jC.Ry).tU(FtF.LbE().fzd()).Ry(FtF.LbE().kj()).Ry(FtF.LbE().jM()).Ry(), context);
            tU();
        }
    }

    public static void tU() {
        com.bytedance.sdk.component.KN.Ry.tU.zJ();
    }

    public static void zJ() {
        try {
            com.bytedance.sdk.component.KN.Ry.tU.LbE();
            com.bytedance.sdk.component.KN.Ry.tU.QlQ();
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("AdLogSwitchUtils", th2.getMessage());
        }
    }

    public static void Ry(com.bytedance.sdk.openadsdk.LbE.Ry ry) {
        com.bytedance.sdk.component.KN.Ry.LbE.Ry.Ry ry2 = new com.bytedance.sdk.component.KN.Ry.LbE.Ry.Ry(ry.LbE(), ry);
        ry2.tU(ry.QlQ() ? (byte) 1 : (byte) 2);
        ry2.Ry((byte) 0);
        if (com.bytedance.sdk.component.KN.Ry.tU.tU()) {
            Ry(FtF.Ry(), com.bytedance.sdk.openadsdk.multipro.tU.zJ());
        }
        com.bytedance.sdk.component.KN.Ry.tU.Ry(ry2);
    }

    public static com.bytedance.sdk.openadsdk.fzd.zJ.tU Ry() {
        return AC.Ry;
    }

    public static void Ry(final List<String> list, final int i10, final String str) {
        if (list == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(new com.bytedance.sdk.component.jC.jC("track") { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.LbE.1
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.KN.Ry.tU.tU()) {
                    LbE.Ry(FtF.Ry(), com.bytedance.sdk.openadsdk.multipro.tU.zJ());
                }
                com.bytedance.sdk.component.KN.Ry.tU.Ry(com.bytedance.sdk.openadsdk.core.AC.Ry(FtF.Ry()), list, true, i10, str);
            }
        });
    }

    public static void Ry(String str) {
        Ry(str, false);
    }

    public static void Ry(String str, boolean z10) {
        if (com.bytedance.sdk.component.KN.Ry.tU.tU()) {
            Ry(FtF.Ry(), com.bytedance.sdk.openadsdk.multipro.tU.zJ());
        }
        com.bytedance.sdk.component.KN.Ry.tU.Ry(str, z10);
    }
}
