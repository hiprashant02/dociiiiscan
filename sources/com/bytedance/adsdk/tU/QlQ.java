package com.bytedance.adsdk.tU;

import android.content.Context;
import android.os.Trace;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.io.File;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class QlQ {
    private static volatile com.bytedance.adsdk.tU.LbE.ISU AC = null;
    private static com.bytedance.adsdk.tU.LbE.QlQ BOt = null;
    private static int ISU = 0;
    private static long[] KN = null;
    private static boolean LbE = true;
    private static com.bytedance.adsdk.tU.LbE.KN QM = null;
    private static String[] QlQ = null;
    public static boolean Ry = false;
    private static int jC = 0;
    private static volatile com.bytedance.adsdk.tU.LbE.jC jOT = null;
    private static boolean tU = false;
    private static boolean zJ = true;

    public static void Ry(String str) {
        if (tU) {
            int i10 = ISU;
            if (i10 == 20) {
                jC++;
                return;
            }
            QlQ[i10] = str;
            KN[i10] = System.nanoTime();
            Trace.beginSection(str);
            ISU++;
        }
    }

    public static float tU(String str) {
        int i10 = jC;
        if (i10 > 0) {
            jC = i10 - 1;
            return 0.0f;
        } else if (tU) {
            int i11 = ISU - 1;
            ISU = i11;
            if (i11 != -1) {
                if (str.equals(QlQ[i11])) {
                    Trace.endSection();
                    return ((float) (System.nanoTime() - KN[ISU])) / 1000000.0f;
                }
                throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + QlQ[ISU] + ".");
            }
            throw new IllegalStateException("Can't end trace section. There are none.");
        } else {
            return 0.0f;
        }
    }

    public static com.bytedance.adsdk.tU.LbE.jC Ry(Context context) {
        com.bytedance.adsdk.tU.LbE.jC jCVar;
        com.bytedance.adsdk.tU.LbE.jC jCVar2 = jOT;
        if (jCVar2 == null) {
            synchronized (com.bytedance.adsdk.tU.LbE.jC.class) {
                jCVar = jOT;
                if (jCVar == null) {
                    com.bytedance.adsdk.tU.LbE.ISU tU2 = tU(context);
                    com.bytedance.adsdk.tU.LbE.KN kn2 = QM;
                    if (kn2 == null) {
                        kn2 = new com.bytedance.adsdk.tU.LbE.tU();
                    }
                    jCVar = new com.bytedance.adsdk.tU.LbE.jC(tU2, kn2);
                    jOT = jCVar;
                }
            }
            return jCVar;
        }
        return jCVar2;
    }

    public static com.bytedance.adsdk.tU.LbE.ISU tU(Context context) {
        com.bytedance.adsdk.tU.LbE.ISU isu;
        if (zJ) {
            final Context applicationContext = context.getApplicationContext();
            com.bytedance.adsdk.tU.LbE.ISU isu2 = AC;
            if (isu2 == null) {
                synchronized (com.bytedance.adsdk.tU.LbE.ISU.class) {
                    isu = AC;
                    if (isu == null) {
                        com.bytedance.adsdk.tU.LbE.QlQ qlQ = BOt;
                        if (qlQ == null) {
                            qlQ = new com.bytedance.adsdk.tU.LbE.QlQ() { // from class: com.bytedance.adsdk.tU.QlQ.1
                                @Override // com.bytedance.adsdk.tU.LbE.QlQ
                                public File Ry() {
                                    return new File(applicationContext.getCacheDir(), "lottie_network_cache");
                                }
                            };
                        }
                        isu = new com.bytedance.adsdk.tU.LbE.ISU(qlQ);
                        AC = isu;
                    }
                }
                return isu;
            }
            return isu2;
        }
        return null;
    }

    public static boolean Ry() {
        return LbE;
    }
}
