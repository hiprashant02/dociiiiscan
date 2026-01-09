package com.bytedance.sdk.component.KN.Ry;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.FtF;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class LbE {
    public static final LbE Ry = new LbE();

    private boolean zJ() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return true;
        }
        return false;
    }

    private void tU(Ry ry, Context context) {
        zJ.Ry(context, "context == null");
        zJ.Ry(ry, "AdLogConfig == null");
        zJ.Ry(ry.LbE(), "AdLogDepend ==null");
    }

    public void Ry(Ry ry, Context context) {
        tU(ry, context);
        jC.ISU().Ry(context);
        jC.ISU().Ry(ry.BOt());
        jC.ISU().tU(ry.ISU());
        jC.ISU().zJ(ry.jC());
        jC.ISU().Ry(ry.tU());
        jC.ISU().LbE(ry.QM());
        jC.ISU().QlQ(ry.KN());
        jC.ISU().Ry(ry.Ry() == null ? com.bytedance.sdk.component.KN.Ry.Ry.Ry.QlQ.Ry : ry.Ry());
        jC.ISU().tU(ry.jOT());
        jC.ISU().Ry(ry.LbE());
        jC.ISU().Ry(ry.zJ());
        jC.ISU().Ry(ry.QlQ());
        com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ.Ry(ry.yN());
        com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ.tU(ry.AC());
        Ry(ry);
    }

    public void tU() {
        final QlQ pjf = jC.ISU().pjf();
        if (pjf == null || jC.ISU().KN() == null || pjf.LbE() == null) {
            return;
        }
        if (jC.ISU().tU()) {
            if (Ry(jC.ISU().KN(), pjf)) {
                jC.ISU().jOT();
                return;
            } else if (zJ()) {
                pjf.LbE().execute(new com.bytedance.sdk.component.KN.Ry.QlQ.QlQ("stop") { // from class: com.bytedance.sdk.component.KN.Ry.LbE.3
                    @Override // java.lang.Runnable
                    public void run() {
                        LbE.this.tU(pjf.KN());
                    }
                });
                return;
            } else {
                tU(pjf.KN());
                return;
            }
        }
        jC.ISU().jOT();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(int i10) {
        if (i10 == 0) {
            com.bytedance.sdk.component.KN.Ry.tU.tU.Ry.tU();
        } else if (i10 == 1) {
            com.bytedance.sdk.component.KN.Ry.tU.tU.tU.tU();
        }
    }

    private void tU(final com.bytedance.sdk.component.KN.Ry.LbE.Ry ry) {
        final QlQ pjf = jC.ISU().pjf();
        if (ry == null || pjf == null || jC.ISU().KN() == null || pjf.LbE() == null) {
            return;
        }
        if (jC.ISU().tU()) {
            if (Ry(jC.ISU().KN(), pjf)) {
                jC.ISU().Ry(ry);
                return;
            }
            zJ();
            if (zJ()) {
                pjf.LbE().execute(new com.bytedance.sdk.component.KN.Ry.QlQ.QlQ("dispatchEvent") { // from class: com.bytedance.sdk.component.KN.Ry.LbE.4
                    @Override // java.lang.Runnable
                    public void run() {
                        LbE.this.Ry(ry, pjf.KN());
                    }
                });
                return;
            } else {
                Ry(ry, pjf.KN());
                return;
            }
        }
        jC.ISU().Ry(ry);
    }

    private void Ry(Ry ry) {
        Executor QlQ;
        if (Looper.myLooper() != Looper.getMainLooper() && com.bytedance.sdk.component.KN.Ry.zJ.Ry.tU()) {
            com.bytedance.sdk.component.KN.Ry.zJ.Ry.Ry();
            return;
        }
        QlQ LbE = ry.LbE();
        if (LbE == null || !com.bytedance.sdk.component.KN.Ry.zJ.Ry.tU() || (QlQ = LbE.QlQ()) == null) {
            return;
        }
        QlQ.execute(new Runnable() { // from class: com.bytedance.sdk.component.KN.Ry.LbE.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.KN.Ry.zJ.Ry.Ry();
            }
        });
    }

    public void Ry(boolean z10) {
        jC.ISU().Ry(z10);
    }

    private boolean Ry(Context context, QlQ qlQ) {
        if (context == null || qlQ == null) {
            return false;
        }
        if (qlQ.KN() == 2) {
            return true;
        }
        if (qlQ.KN() == 1) {
            return qlQ.fzd();
        }
        try {
            return FtF.Ry(context);
        } catch (Throwable th2) {
            th2.getMessage();
            return true;
        }
    }

    public void Ry() {
        final QlQ pjf = jC.ISU().pjf();
        if (pjf == null || jC.ISU().KN() == null || pjf.LbE() == null) {
            return;
        }
        if (jC.ISU().tU()) {
            if (Ry(jC.ISU().KN(), pjf)) {
                jC.ISU().QM();
                return;
            } else if (zJ()) {
                pjf.LbE().execute(new com.bytedance.sdk.component.KN.Ry.QlQ.QlQ("start") { // from class: com.bytedance.sdk.component.KN.Ry.LbE.2
                    @Override // java.lang.Runnable
                    public void run() {
                        LbE.this.Ry(pjf.KN());
                    }
                });
                return;
            } else {
                Ry(pjf.KN());
                return;
            }
        }
        jC.ISU().QM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(int i10) {
        if (i10 == 0) {
            com.bytedance.sdk.component.KN.Ry.tU.tU.Ry.Ry();
        } else if (i10 == 1) {
            com.bytedance.sdk.component.KN.Ry.tU.tU.tU.Ry();
        }
    }

    public void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry) {
        tU(ry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry, int i10) {
        if (i10 == 0) {
            com.bytedance.sdk.component.KN.Ry.tU.tU.Ry.Ry(ry);
        } else if (i10 == 1) {
            com.bytedance.sdk.component.KN.Ry.tU.tU.tU.Ry(ry);
        }
    }

    public void Ry(final String str, final List<String> list, final boolean z10, Map<String, String> map, final int i10, final String str2) {
        final QlQ pjf = jC.ISU().pjf();
        if (pjf == null || jC.ISU().KN() == null || pjf.LbE() == null) {
            return;
        }
        if (pjf.jC()) {
            if (pjf.KN() == 1) {
                if (list == null || list.isEmpty()) {
                    return;
                }
            } else if (pjf.KN() == 0 && (TextUtils.isEmpty(str) || list == null || list.isEmpty())) {
                return;
            }
            if (jC.ISU().tU() && !Ry(jC.ISU().KN(), pjf)) {
                if (zJ()) {
                    pjf.LbE().execute(new com.bytedance.sdk.component.KN.Ry.QlQ.QlQ("trackFailed") { // from class: com.bytedance.sdk.component.KN.Ry.LbE.5
                        @Override // java.lang.Runnable
                        public void run() {
                            LbE.this.Ry(str, list, z10, pjf.KN(), i10, str2);
                        }
                    });
                    return;
                } else {
                    Ry(str, list, z10, pjf.KN(), i10, str2);
                    return;
                }
            }
            jC.ISU().Ry(str, list, z10, map, i10, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(String str, List<String> list, boolean z10, int i10, int i11, String str2) {
        if (i10 == 0) {
            com.bytedance.sdk.component.KN.Ry.tU.tU.Ry.Ry(str, list, z10);
        } else if (i10 == 1) {
            com.bytedance.sdk.component.KN.Ry.tU.tU.tU.Ry(str, list, z10, i11, str2);
        }
    }

    public void Ry(final String str, final boolean z10) {
        final QlQ pjf = jC.ISU().pjf();
        if (pjf == null || jC.ISU().KN() == null || pjf.LbE() == null || !pjf.jC()) {
            return;
        }
        if (pjf.KN() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        if (jC.ISU().tU() && !Ry(jC.ISU().KN(), pjf)) {
            if (zJ()) {
                pjf.LbE().execute(new com.bytedance.sdk.component.KN.Ry.QlQ.QlQ("trackFailed") { // from class: com.bytedance.sdk.component.KN.Ry.LbE.6
                    @Override // java.lang.Runnable
                    public void run() {
                        LbE.this.Ry(str, pjf.KN(), z10);
                    }
                });
                return;
            } else {
                Ry(str, pjf.KN(), z10);
                return;
            }
        }
        jC.ISU().Ry(str, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(String str, int i10, boolean z10) {
        if (i10 == 0) {
            com.bytedance.sdk.component.KN.Ry.tU.tU.Ry.Ry(str);
        } else if (i10 == 1) {
            com.bytedance.sdk.component.KN.Ry.tU.tU.tU.Ry(str, z10);
        }
    }
}
