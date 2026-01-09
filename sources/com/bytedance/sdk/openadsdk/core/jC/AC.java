package com.bytedance.sdk.openadsdk.core.jC;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class AC {
    private static String Ry;
    private static String tU;

    public static void Ry() {
        com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().Ry(new com.bytedance.sdk.component.adexpress.Ry.Ry.tU() { // from class: com.bytedance.sdk.openadsdk.core.jC.AC.1
            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.tU
            public int Ry(String str, ContentValues contentValues, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), str, contentValues, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.tU
            public Cursor Ry(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return new com.bytedance.sdk.openadsdk.multipro.aidl.zJ(com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), str, strArr, str2, strArr2, str3, str4, str5));
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.tU
            public int Ry(String str, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), str, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.tU
            public void Ry(String str, ContentValues contentValues) {
                com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), str, contentValues);
            }
        });
        com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().Ry(new com.bytedance.sdk.component.adexpress.Ry.Ry.zJ() { // from class: com.bytedance.sdk.openadsdk.core.jC.AC.2

            /* renamed from: com.bytedance.sdk.openadsdk.core.jC.AC$2$1  reason: invalid class name */
            /* loaded from: classes.dex */
            class AnonymousClass1 implements Runnable {
                final /* synthetic */ MessageQueue[] Ry;
                final /* synthetic */ int tU;
                final /* synthetic */ int zJ;

                AnonymousClass1(MessageQueue[] messageQueueArr, int i10, int i11) {
                    this.Ry = messageQueueArr;
                    this.tU = i10;
                    this.zJ = i11;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.Ry[0] = Looper.myQueue();
                    Ry(this.Ry[0], this.tU, this.zJ);
                }
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public int AC() {
                return 0;
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public int BOt() {
                return com.bytedance.sdk.openadsdk.core.FtF.LbE().pNK();
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public boolean FtF() {
                return com.bytedance.sdk.openadsdk.ri.Ry.Ry("destroy_render_script", false);
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public com.bytedance.sdk.component.ISU.tU.tU ISU() {
                com.bytedance.sdk.component.ISU.tU.tU zJ = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().zJ();
                zJ.Ry(8);
                zJ.Ry("express_get");
                return zJ;
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public com.bytedance.sdk.component.ISU.tU.Ry KN() {
                com.bytedance.sdk.component.ISU.tU.Ry LbE = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().LbE();
                LbE.Ry(8);
                LbE.Ry("express_down");
                return LbE;
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public void LbE() {
                int pNK = com.bytedance.sdk.openadsdk.core.FtF.LbE().pNK();
                int rn2 = com.bytedance.sdk.openadsdk.core.FtF.LbE().rn();
                if (pNK == 0 && rn2 == 0) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().Ry(pNK);
                com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().tU(rn2);
                int KN = com.bytedance.sdk.openadsdk.ri.Ry.KN();
                int QlQ = com.bytedance.sdk.openadsdk.ri.Ry.QlQ();
                if (KN == 0 && QlQ == 0) {
                    return;
                }
                Ry(com.bytedance.sdk.openadsdk.core.fzd.zJ().getLooper().getQueue(), QlQ, KN);
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public int QM() {
                return 1;
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public com.bytedance.sdk.component.adexpress.Ry.zJ.Ry QlQ() {
                return com.bytedance.sdk.openadsdk.core.FtF.zJ().Ry();
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public ExecutorService fzd() {
                if (qi.jOT()) {
                    return qi.QM();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public String jC() {
                return com.bytedance.sdk.openadsdk.core.QM.tU().LbE();
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public int jOT() {
                return com.bytedance.sdk.openadsdk.core.FtF.LbE().rn();
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public int kj() {
                return uV.zJ(com.bytedance.sdk.openadsdk.core.FtF.Ry());
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public int pjf() {
                return uV.LbE(com.bytedance.sdk.openadsdk.core.FtF.Ry());
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public ExecutorService yN() {
                if (qi.jOT()) {
                    return qi.LbE();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public Handler zJ() {
                return com.bytedance.sdk.openadsdk.core.fzd.zJ();
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public Context tU() {
                return com.bytedance.sdk.openadsdk.core.FtF.Ry();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void tU(final MessageQueue messageQueue, final int i10) {
                if (messageQueue == null || i10 <= 0) {
                    return;
                }
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.jC.AC.2.4
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.Ry.tU(i10, false, messageQueue).tU();
                        return false;
                    }
                });
            }

            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.zJ
            public int Ry() {
                if (com.bytedance.sdk.openadsdk.core.FtF.LbE() == null) {
                    return 0;
                }
                return com.bytedance.sdk.openadsdk.core.FtF.LbE().LbE();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Ry(final MessageQueue messageQueue, final int i10, final int i11) {
                if (messageQueue != null) {
                    final int Ry2 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("ad_load_and_render_opt", "w_p_delay", 500);
                    Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.AC.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            tU(messageQueue, i10);
                            Ry(messageQueue, i11);
                        }
                    };
                    if (Ry2 > 0) {
                        com.bytedance.sdk.openadsdk.core.fzd.zJ().postDelayed(runnable, Ry2);
                    } else {
                        runnable.run();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Ry(final MessageQueue messageQueue, final int i10) {
                if (messageQueue == null || i10 <= 0) {
                    return;
                }
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.jC.AC.2.3
                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.Ry.tU(i10, true, messageQueue).tU();
                        return false;
                    }
                });
            }
        });
        com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().Ry(new com.bytedance.sdk.component.adexpress.Ry.Ry.LbE() { // from class: com.bytedance.sdk.openadsdk.core.jC.AC.3
            @Override // com.bytedance.sdk.component.adexpress.Ry.Ry.LbE
            public void Ry(int i10) {
                com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry(com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().tU(i10).KN(com.bytedance.sdk.openadsdk.core.jC.Ry(i10)));
            }
        });
        com.bytedance.sdk.component.QM.Ry.Ry.Ry().Ry(new com.bytedance.sdk.component.QM.Ry.tU() { // from class: com.bytedance.sdk.openadsdk.core.jC.AC.4
            @Override // com.bytedance.sdk.component.QM.Ry.tU
            public void Ry(String str, String str2, JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.LbE.zJ.zJ(com.bytedance.sdk.openadsdk.utils.tU.Ry(), str, str2, jSONObject);
            }

            @Override // com.bytedance.sdk.component.QM.Ry.tU
            public void Ry(com.bytedance.sdk.component.QM.tU.Ry ry, String str, String str2, JSONObject jSONObject, long j10) {
                com.bytedance.sdk.openadsdk.core.model.vv LbE = com.bytedance.sdk.openadsdk.core.model.vv.LbE();
                LbE.FtF(ry.Ry());
                LbE.ri(ry.tU());
                LbE.ACI(ry.zJ());
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(LbE, str, str2, jSONObject, j10);
            }
        });
    }

    public static String tU() {
        String zJ;
        if (Ry == null) {
            Ry = com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("tt_sp", "js_render_ver", "");
        }
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry tU2 = com.bytedance.sdk.component.adexpress.Ry.tU.jC.tU();
        if (tU2 != null && (zJ = tU2.zJ()) != null && !zJ.equals(Ry)) {
            Ry = zJ;
            com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_sp", "js_render_ver", zJ);
        }
        return Ry;
    }

    public static String zJ() {
        Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> Ry2;
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry;
        String zJ;
        if (tU == null) {
            tU = com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("tt_sp", "js_render_v3_ver", "");
        }
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry tU2 = com.bytedance.sdk.component.adexpress.Ry.tU.jC.tU();
        if (tU2 != null && (Ry2 = tU2.Ry()) != null && (ry = Ry2.get("v3")) != null && (zJ = ry.zJ()) != null && !zJ.equals(tU)) {
            tU = zJ;
            com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tt_sp", "js_render_v3_ver", zJ);
        }
        return tU;
    }
}
