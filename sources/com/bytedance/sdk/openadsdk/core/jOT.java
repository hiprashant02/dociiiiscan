package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.kp;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import zendesk.core.Constants;
/* loaded from: classes.dex */
public class jOT {
    private static final AtomicInteger Ry = new AtomicInteger(0);
    private static final AtomicBoolean tU = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public static void LbE() {
        if (Ry.getAndIncrement() <= 0) {
            com.bytedance.sdk.openadsdk.utils.qi.Ry().schedule(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jOT.2
                @Override // java.lang.Runnable
                public void run() {
                    jOT.zJ(AC.Ry(FtF.Ry()));
                }
            }, 10000L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zJ(final String str) {
        com.bytedance.sdk.openadsdk.utils.qi.zJ(new com.bytedance.sdk.component.jC.jC("ipv6") { // from class: com.bytedance.sdk.openadsdk.core.jOT.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject Ry2;
                final String fS = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().fS();
                com.bytedance.sdk.openadsdk.fzd.zJ.Ry(0, fS);
                if (TextUtils.isEmpty(fS)) {
                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry(-1, fS, -1, "url is null");
                    return;
                }
                com.bytedance.sdk.component.ISU.tU.LbE tU2 = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().tU();
                try {
                    tU2.tU(fS);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("connect_type", com.bytedance.sdk.component.utils.kp.Ry(FtF.Ry(), 0L));
                    jSONObject.put("device_id", Long.parseLong(str));
                    jSONObject.put("header", com.bytedance.sdk.openadsdk.LbE.Ry.zJ.Ry().tU());
                    if (com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry(PangleEncryptConstant.CryptDataScene.APP_LOG)) {
                        Ry2 = PangleEncryptManager.encryptType4(jSONObject, new eJ(PangleEncryptConstant.CryptDataScene.DUAL_EVENT));
                        if (Ry2 != null && Ry2.optInt("cypher") == 4) {
                            kp.tU(true);
                            tU2.tU("x-pgli18n", "4");
                            tU2.tU("Content-Type", "application/json; charset=utf-8");
                        } else {
                            kp.tU(false);
                        }
                    } else {
                        Ry2 = com.bytedance.sdk.component.utils.Ry.Ry(jSONObject);
                        if (jOT.tU(Ry2)) {
                            tU2.tU("Content-Encoding", "union_sdk_encode");
                        }
                    }
                    if (jOT.tU(Ry2)) {
                        jSONObject = Ry2;
                    }
                    tU2.tU("Content-Type", "application/json; charset=utf-8");
                    tU2.tU(Constants.USER_AGENT_HEADER_KEY, xD.zJ());
                    tU2.Ry(jSONObject);
                    tU2.Ry(6);
                    tU2.Ry("send_i_p_v6");
                    tU2.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.jOT.1.1
                        @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                        public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                            if (tUVar.KN()) {
                                com.bytedance.sdk.openadsdk.fzd.zJ.Ry(1, fS);
                                return;
                            }
                            com.bytedance.sdk.openadsdk.fzd.zJ.Ry(-1, fS, tUVar.Ry(), tUVar.tU());
                            jOT.LbE();
                        }

                        @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                        public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                            if (iOException != null) {
                                com.bytedance.sdk.openadsdk.fzd.zJ.Ry(-1, fS, 1, iOException.getMessage());
                            }
                            jOT.LbE();
                        }
                    });
                } catch (Exception e10) {
                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry(-1, fS, -2, e10.getMessage());
                    com.bytedance.sdk.component.utils.AC.tU("build ipv6 request failed:" + e10.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zJ() {
        Ry.set(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry implements kp.Ry {
        private static final AtomicBoolean Ry = new AtomicBoolean(false);
        private static volatile long tU = -1;

        private Ry() {
        }

        public static void Ry() {
            if (Ry.compareAndSet(false, true)) {
                tU = System.currentTimeMillis();
                com.bytedance.sdk.component.utils.kp.Ry(new Ry(), FtF.Ry());
            }
        }

        public void tU() {
            com.bytedance.sdk.component.utils.kp.Ry(this);
        }

        @Override // com.bytedance.sdk.component.utils.kp.Ry
        public void Ry(Context context, Intent intent, boolean z10, int i10) {
            if (System.currentTimeMillis() - tU >= 2000 && i10 != 0) {
                jOT.zJ();
                jOT.zJ(AC.Ry(FtF.Ry()));
                tU();
            }
        }
    }

    public static void Ry(String str) {
        AtomicBoolean atomicBoolean = tU;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!com.bytedance.sdk.component.utils.kj.jC(FtF.Ry())) {
                atomicBoolean.set(false);
                return;
            }
            Ry.Ry();
            zJ(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean tU(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }
}
